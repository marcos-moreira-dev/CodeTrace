package com.mmdev.codetrace.lifecycle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/** Diagnostic only. A journal and an absent JVM do not prove that native
 * decoders or child processes are gone. No deletion or adoption of old files.
 */
public final class RuntimeRecoveryInventory {
    private RuntimeRecoveryInventory() {}
    static final int MAX_JOURNAL = 1024 * 1024;
    static final int MAX_FILES = 4096;
    static final int MAX_SCOPES = 256;
    public enum Status {
        ACTIVE_OR_LOCKED, OWNER_PROCESS_PRESENT, OWNER_NOT_OBSERVED,
        CLOSED_EMPTY, EXTERNAL_CONSUMER_UNRESOLVED, INCONSISTENT, UNVERIFIED
    }
    public record Scope(String name, Status status, long observedBytes) {}
    public record Report(List<Scope> scopes, boolean complete) {
        public Report { scopes = List.copyOf(scopes); }
        public String describe() {
            var out = new StringBuilder("Diagnóstico de solo lectura. No se eliminarán archivos.\n");
            if (!complete) out.append("Consulta parcial; se conservarán los recursos no comprobados.\n");
            if (scopes.isEmpty()) out.append("No se encontraron ámbitos temporales registrados.\n");
            for (Scope scope : scopes) {
                out.append(scope.name()).append(" · ")
                        .append(switch (scope.status()) {
                            case ACTIVE_OR_LOCKED -> "En uso o bloqueado";
                            case OWNER_PROCESS_PRESENT -> "Proceso propietario presente";
                            case OWNER_NOT_OBSERVED -> "Posible huérfano; conservar";
                            case CLOSED_EMPTY -> "Cierre registrado; sin archivos pendientes";
                            case EXTERNAL_CONSUMER_UNRESOLVED -> "Consumidor externo no resuelto; conservar";
                            case INCONSISTENT -> "Registro o contenido inconsistente";
                            case UNVERIFIED -> "No verificable";
                        }).append(" · ")
                        .append(String.format(java.util.Locale.ROOT, "%.2f MiB",
                                scope.observedBytes() / 1048576.0)).append('\n');
            }
            return out.append("\nLos tamaños son lógicos y solo incluyen archivos registrados y comprobados. "
                    + "Un proceso auxiliar puede seguir utilizando un temporal aunque la JVM haya terminado. "
                    + "No se autoriza recuperación automática todavía.").toString();
        }
    }

    public static Report inspect(Path tempBase) throws IOException {
        Path base = tempBase.toRealPath();
        if (!ordinary(base, true)) throw new IOException("Unsafe temporary base");
        var scopes = new ArrayList<Scope>();
        boolean complete = true;
        // A prefix only selects entries for read-only diagnosis, never ownership.
        try (var children = Files.newDirectoryStream(base, "codetrace-runtime-*")) {
            for (Path path : children) {
                if (Thread.currentThread().isInterrupted()) throw new IOException("Consulta cancelada");
                if (scopes.size() >= MAX_SCOPES) { complete = false; break; }
                scopes.add(inspectScope(path));
            }
        }
        scopes.sort(java.util.Comparator.comparing(Scope::name));
        return new Report(scopes, complete);
    }

    private static Scope inspectScope(Path directory) {
        String name = directory.getFileName().toString();
        Path journal = directory.resolve(RuntimeTempFiles.JOURNAL_NAME);
        try {
            if (!ordinary(directory, true) || !ordinary(journal, false)
                    || !Files.getOwner(directory, LinkOption.NOFOLLOW_LINKS)
                            .equals(Files.getOwner(journal, LinkOption.NOFOLLOW_LINKS)))
                return new Scope(name, Status.UNVERIFIED, 0);
            // Open without CREATE/TRUNCATE. The exclusive lease is a probe,
            // released immediately; the bytes are never changed.
            try (var channel = FileChannel.open(journal, StandardOpenOption.READ,
                    StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS)) {
                try (var lock = channel.tryLock()) {
                    if (lock == null) return new Scope(name, Status.ACTIVE_OR_LOCKED, 0);
                    if (channel.size() > MAX_JOURNAL)
                        return new Scope(name, Status.UNVERIFIED, 0);
                    var buffer = ByteBuffer.allocate(MAX_JOURNAL + 1);
                    while (buffer.hasRemaining() && channel.read(buffer) > 0) {}
                    if (buffer.position() > MAX_JOURNAL)
                        return new Scope(name, Status.UNVERIFIED, 0);
                    buffer.flip();
                    var parsed = parse(StandardCharsets.UTF_8.newDecoder().decode(buffer).toString());
                    if (ProcessHandle.of(parsed.pid()).filter(ProcessHandle::isAlive).isPresent())
                        return new Scope(name, Status.OWNER_PROCESS_PRESENT, 0);
                    if (!parsed.external().isEmpty())
                        return new Scope(name, Status.EXTERNAL_CONSUMER_UNRESOLVED, 0);
                    return inspectContents(directory, parsed, name);
                } catch (OverlappingFileLockException live) {
                    return new Scope(name, Status.ACTIVE_OR_LOCKED, 0);
                }
            }
        } catch (IllegalArgumentException malformed) {
            return new Scope(name, Status.INCONSISTENT, 0);
        } catch (IOException | RuntimeException unknown) {
            return new Scope(name, Status.UNVERIFIED, 0);
        }
    }

    private static Scope inspectContents(Path directory, Journal journal, String name)
            throws IOException {
        Set<String> seen = new HashSet<>();
        long bytes = 0;
        int count = 0;
        var owner = Files.getOwner(directory, LinkOption.NOFOLLOW_LINKS);
        try (var children = Files.newDirectoryStream(directory)) {
            for (Path file : children) {
                if (++count > MAX_FILES || Thread.currentThread().isInterrupted())
                    return new Scope(name, Status.UNVERIFIED, bytes);
                String entry = file.getFileName().toString();
                if (entry.equals(RuntimeTempFiles.JOURNAL_NAME)) continue;
                Identity expected = journal.active().get(entry);
                if (expected == null || !ordinary(file, false)
                        || !owner.equals(Files.getOwner(file, LinkOption.NOFOLLOW_LINKS)))
                    return new Scope(name, Status.INCONSISTENT, bytes);
                var a = Files.readAttributes(file, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                if (!expected.creation().equals(a.creationTime().toString())
                        || a.fileKey() == null || !expected.key().equals(a.fileKey().toString()))
                    return new Scope(name, Status.UNVERIFIED, bytes);
                if (!seen.add(entry)) return new Scope(name, Status.INCONSISTENT, bytes);
                bytes = Long.MAX_VALUE - bytes < a.size() ? Long.MAX_VALUE : bytes + a.size();
            }
        }
        if (!seen.equals(journal.active().keySet()))
            return new Scope(name, Status.INCONSISTENT, bytes);
        return new Scope(name, journal.closed() ? Status.CLOSED_EMPTY : Status.OWNER_NOT_OBSERVED, bytes);
    }

    record Identity(String creation, String key) {}
    record Journal(long pid, Map<String, Identity> active, boolean closed,
                   Map<UUID, Long> external) {}

    static Journal parse(String text) {
        if (!text.endsWith("\n")) throw new IllegalArgumentException("Partial journal");
        String[] lines = text.split("\n", -1);
        String[] header = lines[0].split(" ", -1);
        if (header.length != 4 || !header[0].equals("CODETRACE_RUNTIME_V1"))
            throw new IllegalArgumentException("Unknown journal header");
        UUID.fromString(header[1]);
        long pid = Long.parseLong(header[2]);
        if (pid <= 0) throw new IllegalArgumentException("Invalid pid");
        String start = decode(header[3]);
        if (!start.equals("unknown")) {
            try { Instant.parse(start); }
            catch (java.time.DateTimeException bad) { throw new IllegalArgumentException(bad); }
        }
        var active = new HashMap<String, Identity>();
        boolean closed = false;
        var external = new HashMap<UUID, Long>();
        for (int i = 1; i < lines.length - 1; i++) {
            if (closed) throw new IllegalArgumentException("Record after close");
            String[] record = lines[i].split(" ", -1);
            switch (record[0]) {
                case "CREATE" -> {
                    if (record.length != 4 || active.size() >= MAX_FILES)
                        throw new IllegalArgumentException("Invalid creation");
                    String filename = filename(record[1]);
                    String created = decode(record[2]);
                    String key = decode(record[3]);
                    if (created.isBlank() || key.isBlank()
                            || active.putIfAbsent(filename, new Identity(created, key)) != null)
                        throw new IllegalArgumentException("Invalid identity");
                }
                case "RELEASE" -> {
                    if (record.length != 2 || active.remove(filename(record[1])) == null)
                        throw new IllegalArgumentException("Unregistered release");
                }
                case "EXTERNAL_BEGIN" -> {
                    if (record.length != 2 || external.size() >= MAX_FILES
                            || external.putIfAbsent(UUID.fromString(record[1]), 0L) != null)
                        throw new IllegalArgumentException("Invalid external intent");
                }
                case "EXTERNAL_PID" -> {
                    if (record.length != 4) throw new IllegalArgumentException("Invalid external PID");
                    UUID id = UUID.fromString(record[1]);
                    long child = Long.parseLong(record[2]);
                    if (child <= 0 || !Long.valueOf(0).equals(external.get(id)))
                        throw new IllegalArgumentException("Invalid external PID");
                    String startTime = decode(record[3]);
                    if (!startTime.equals("unknown")) {
                        try { Instant.parse(startTime); }
                        catch (java.time.DateTimeException bad) { throw new IllegalArgumentException(bad); }
                    }
                    external.put(id, child);
                }
                case "EXTERNAL_END" -> {
                    if (record.length != 2 || external.remove(UUID.fromString(record[1])) == null)
                        throw new IllegalArgumentException("Unknown external consumer");
                }
                case "CLOSE" -> {
                    if (record.length != 1 || !active.isEmpty() || !external.isEmpty())
                        throw new IllegalArgumentException("Invalid close");
                    closed = true;
                }
                default -> throw new IllegalArgumentException("Unknown record");
            }
        }
        return new Journal(pid, Map.copyOf(active), closed, Map.copyOf(external));
    }

    private static String filename(String token) {
        String value = decode(token);
        if (value.isBlank() || value.equals(".") || value.equals("..")
                || value.equals(RuntimeTempFiles.JOURNAL_NAME)
                || value.contains("/") || value.contains("\\") || value.contains(":")
                || value.chars().anyMatch(Character::isISOControl))
            throw new IllegalArgumentException("Invalid relative filename");
        return value;
    }

    private static String decode(String token) {
        try {
            byte[] bytes = Base64.getUrlDecoder().decode(token);
            if (!Base64.getUrlEncoder().withoutPadding().encodeToString(bytes).equals(token))
                throw new IllegalArgumentException("Noncanonical token");
            return StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(bytes)).toString();
        } catch (java.nio.charset.CharacterCodingException bad) {
            throw new IllegalArgumentException(bad);
        }
    }

    private static boolean ordinary(Path path, boolean directory) throws IOException {
        var a = Files.readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
        return !a.isOther() && !a.isSymbolicLink()
                && (directory ? a.isDirectory() : a.isRegularFile())
                && path.equals(path.toRealPath());
    }
}
