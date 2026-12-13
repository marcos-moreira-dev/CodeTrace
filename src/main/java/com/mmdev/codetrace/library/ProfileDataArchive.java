package com.mmdev.codetrace.library;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Map;
import java.util.TreeMap;

/**
 * Explicit user-selected backup and missing-only restore. Not a deletion plan.
 * Snapshot does not confer ownership on any historical content. Other
 * instances must be closed; external modifications cannot be fully excluded.
 */
public final class ProfileDataArchive {
    private static final String HEADER = "CODETRACE_PROFILE_ARCHIVE_V1";
    private static final int MAX_ENTRIES = 100_000;
    private static final int MAX_DEPTH = 64;
    private static final long MAX_MANIFEST = 32L * 1024 * 1024;
    private final Path profile;
    public ProfileDataArchive(Path profile) {
        this.profile = profile.toAbsolutePath().normalize();
    }
    public static ProfileDataArchive current() {
        return new ProfileDataArchive(Path.of(System.getProperty("user.home"), ".codetrace"));
    }

    private record Item(boolean directory, long bytes, String digest) {}
    private record Snapshot(String scope, Map<String, Item> entries) {}

    public Path backup(Path selected, Path destination) throws IOException {
        Path source = selected.toAbsolutePath().normalize();
        String scope = validateScope(source);
        Path parent = destination.toAbsolutePath().normalize();
        if (parent.startsWith(profile) || !safe(parent, true))
            throw new IOException("Elige una carpeta verificable fuera de .codetrace.");
        Snapshot original = new Snapshot(scope, scan(source));
        Path archive = Files.createTempDirectory(parent, "CodeTrace-respaldo-");
        try {
            Path payload = Files.createDirectory(archive.resolve("payload"));
            copyMissing(source, payload, original.entries());
            if (!scan(payload).equals(original.entries()) || !scan(source).equals(original.entries()))
                throw new IOException("El contenido cambió durante el respaldo.");
            LibraryMaterialization.publishNew(archive.resolve("manifest.tsv"), encode(original));
            if (!read(archive).equals(original)) throw new IOException("Manifiesto no verificable.");
            return archive;
        } catch (IOException | RuntimeException failure) {
            throw new IOException("Respaldo incompleto; original conservado. Carpeta: " + archive, failure);
        }
    }

    /**
     * Explicit reversible retirement by same-volume atomic directory rename.
     * No copy-and-delete fallback. Moves the original filesystem object.
     * This does not free disk space; it removes a tree from the managed profile.
     * Not wired to the UI until Windows acceptance and explicit consent design.
     */
    public Path retireHistorical(Path selected, Path destination) throws IOException {
        Path source = selected.toAbsolutePath().normalize();
        String scope = validateScope(source);
        if (!scope.startsWith("practice-library/") || scope.equals(
                "practice-library/" + BuiltInLibrary.CATALOG_VERSION))
            throw new IOException("Solo se pueden trasladar versiones históricas, no el catálogo vigente.");
        Path parent = destination.toAbsolutePath().normalize();
        if (parent.startsWith(profile) || !safe(parent, true) || !safe(source, true)
                || !Files.getFileStore(source).equals(Files.getFileStore(parent)))
            throw new IOException("Elige una carpeta verificable del mismo volumen, fuera de .codetrace.");
        Snapshot original = new Snapshot(scope, scan(source));
        if (original.entries().keySet().stream().anyMatch(name ->
                name.toLowerCase(java.util.Locale.ROOT).endsWith(".ctrace")))
            throw new IOException("La versión contiene sesiones personales; se conserva en su lugar.");
        Path archive = Files.createTempDirectory(parent, "CodeTrace-retirada-");
        Path payload = archive.resolve("payload");
        try {
            LibraryMaterialization.publishNew(archive.resolve("manifest.tsv"), encode(original));
            LibraryMaterialization.publishNew(archive.resolve("retirement.marker"),
                    "CODETRACE_ATOMIC_RETIREMENT_V1\n".getBytes(StandardCharsets.UTF_8));
            if (!read(archive).equals(original) || !scan(source).equals(original.entries())
                    || !safe(archive, true) || !safe(source, true)
                    || LibraryContentManifest.pathStatus(payload, true) != LibraryContentManifest.Status.MISSING)
                throw new IOException("El origen o el destino cambiaron.");
            Files.move(source, payload, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
            if (!scan(payload).equals(original.entries())
                    || !Files.notExists(source, LinkOption.NOFOLLOW_LINKS))
                throw new IOException("El traslado requiere revisión.");
            return archive;
        } catch (IOException | RuntimeException failure) {
            throw new IOException("No se certificó la retirada. Revisa el origen y la carpeta "
                    + archive + "; no se ejecutó borrado recursivo.", failure);
        }
    }

    public Path restore(Path selectedArchive) throws IOException {
        Path archive = selectedArchive.toAbsolutePath().normalize();
        if (archive.startsWith(profile) || !safe(archive, true))
            throw new IOException("Respaldo fuera del ámbito permitido.");
        Snapshot snapshot = read(archive);
        Path payload = archive.resolve("payload");
        if (!scan(payload).equals(snapshot.entries()))
            throw new IOException("El contenido del respaldo no coincide con el manifiesto.");
        Path target = profile.resolve(snapshot.scope()).normalize();
        if (!validateScope(target).equals(snapshot.scope()))
            throw new IOException("Destino no autorizado.");
        // Preflight all conflicts before any write; existing extra files
        // are not touched. Reject unsafe trees rather than following links.
        var state = LibraryContentManifest.pathStatus(target, true);
        if (state != LibraryContentManifest.Status.MISSING && state != LibraryContentManifest.Status.MATCH)
            throw new IOException("Destino inseguro.");
        Map<String, Item> existing = state == LibraryContentManifest.Status.MISSING
                ? Map.of() : scan(target);
        for (var entry : snapshot.entries().entrySet()) {
            Item prior = existing.get(entry.getKey());
            if (prior != null && !prior.equals(entry.getValue()))
                throw new IOException("Conflicto; se conserva el archivo: " + entry.getKey());
        }
        LibraryMaterialization.ensureDirectories(target);
        copyMissing(payload, target, snapshot.entries());
        if (!scan(target).entrySet().containsAll(snapshot.entries().entrySet()))
            throw new IOException("Restauración incompleta; respaldo conservado.");
        return target;
    }

    private String validateScope(Path path) throws IOException {
        if (!path.startsWith(profile)) throw new IOException("Origen fuera de .codetrace.");
        String scope = profile.relativize(path).toString().replace('\\', '/');
        if (!scope.equals("commands") && !scope.matches("practice-library/v[0-9]+"))
            throw new IOException("Selecciona commands o una versión concreta de practice-library.");
        return scope;
    }

    private static Map<String, Item> scan(Path root) throws IOException {
        if (!safe(root, true)) throw new IOException("Directorio inseguro: " + root);
        var entries = new TreeMap<String, Item>();
        visit(root, root, 0, entries);
        return Map.copyOf(entries);
    }

    private static void visit(Path root, Path folder, int depth, Map<String, Item> entries)
            throws IOException {
        if (depth >= MAX_DEPTH || !safe(folder, true)) throw new IOException("Árbol inseguro o demasiado profundo.");
        try (var children = Files.newDirectoryStream(folder)) {
            for (Path child : children) {
                if (Thread.currentThread().isInterrupted() || entries.size() >= MAX_ENTRIES)
                    throw new IOException("Consulta interrumpida o demasiado grande.");
                String name = root.relativize(child).toString().replace('\\', '/');
                validateName(name);
                if (safe(child, true)) {
                    entries.put(name, new Item(true, 0, "-"));
                    visit(root, child, depth + 1, entries);
                } else if (safe(child, false)) {
                    entries.put(name, fingerprint(child));
                } else throw new IOException("Entrada insegura: " + child);
            }
        }
    }

    private static Item fingerprint(Path file) throws IOException {
        if (!safe(file, false)) throw new IOException("Archivo inseguro: " + file);
        var sha = digest();
        long total = 0;
        try (InputStream in = Files.newInputStream(file, LinkOption.NOFOLLOW_LINKS)) {
            byte[] buffer = new byte[65536];
            for (int n; (n = in.read(buffer)) != -1;) {
                if (Thread.currentThread().isInterrupted()) throw new IOException("Operación cancelada.");
                sha.update(buffer, 0, n);
                total = Math.addExact(total, n);
            }
        }
        return new Item(false, total, HexFormat.of().formatHex(sha.digest()));
    }

    private static void copyMissing(Path source, Path destination, Map<String, Item> entries)
            throws IOException {
        for (var entry : new TreeMap<>(entries).entrySet()) {
            if (Thread.currentThread().isInterrupted()) throw new IOException("Operación cancelada.");
            Path from = source.resolve(entry.getKey()), to = destination.resolve(entry.getKey());
            Item expected = entry.getValue();
            if (expected.directory()) {
                if (!safe(from, true)) throw new IOException("Origen cambió.");
                LibraryMaterialization.ensureDirectories(to);
                continue;
            }
            LibraryMaterialization.ensureDirectories(to.getParent());
            var status = LibraryContentManifest.pathStatus(to, false);
            if (status == LibraryContentManifest.Status.MATCH) {
                if (!fingerprint(to).equals(expected)) throw new IOException("Conflicto: " + to);
                continue;
            }
            if (status != LibraryContentManifest.Status.MISSING || !safe(from, false))
                throw new IOException("Ruta no verificable.");
            // Stage on the destination volume; never publish incomplete bytes
            // to the restored reference. No REPLACE_EXISTING/ATOMIC_MOVE.
            Path stage = Files.createTempFile(to.getParent(), ".codetrace-restore-", ".tmp");
            BasicFileAttributes identity = Files.readAttributes(stage, BasicFileAttributes.class,
                    LinkOption.NOFOLLOW_LINKS);
            try {
                try (var in = Files.newInputStream(from, LinkOption.NOFOLLOW_LINKS);
                     var out = java.nio.channels.FileChannel.open(stage,
                             StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS)) {
                    byte[] buffer = new byte[65536];
                    for (int n; (n = in.read(buffer)) != -1;) {
                        if (Thread.currentThread().isInterrupted())
                            throw new IOException("Operación cancelada.");
                        var bytes = java.nio.ByteBuffer.wrap(buffer, 0, n);
                        while (bytes.hasRemaining()) out.write(bytes);
                    }
                    out.force(true);
                }
                if (!fingerprint(stage).equals(expected)
                        || !safe(to.getParent(), true)
                        || LibraryContentManifest.pathStatus(to, false)
                                != LibraryContentManifest.Status.MISSING)
                    throw new IOException("Copia incompleta o destino ocupado: " + to);
                Files.move(stage, to);
                if (!fingerprint(to).equals(expected))
                    throw new IOException("No se pudo verificar el archivo publicado: " + to);
            } finally {
                if (safe(stage, false)) {
                    var now = Files.readAttributes(stage, BasicFileAttributes.class,
                            LinkOption.NOFOLLOW_LINKS);
                    if (identity.fileKey() != null && identity.fileKey().equals(now.fileKey())
                            && identity.creationTime().equals(now.creationTime()))
                        Files.delete(stage);
                }
            }
        }
    }

    private static byte[] encode(Snapshot snapshot) {
        var text = new StringBuilder(HEADER).append('\t').append(snapshot.scope()).append('\n');
        new TreeMap<>(snapshot.entries()).forEach((name, item) -> text
                .append(item.directory() ? "D" : "F").append('\t').append(item.bytes())
                .append('\t').append(item.digest()).append('\t')
                .append(Base64.getUrlEncoder().withoutPadding().encodeToString(name.getBytes(StandardCharsets.UTF_8)))
                .append('\n'));
        return text.toString().getBytes(StandardCharsets.UTF_8);
    }

    private static Snapshot read(Path archive) throws IOException {
        Path manifest = archive.resolve("manifest.tsv");
        if (!safe(manifest, false) || Files.size(manifest) > MAX_MANIFEST)
            throw new IOException("Manifiesto inválido.");
        try {
            String text;
            try (var in = Files.newInputStream(manifest, LinkOption.NOFOLLOW_LINKS)) {
                byte[] bytes = in.readNBytes((int) MAX_MANIFEST + 1);
                if (bytes.length > MAX_MANIFEST) throw new IOException("Manifiesto demasiado grande.");
                text = StandardCharsets.UTF_8.newDecoder().decode(java.nio.ByteBuffer.wrap(bytes)).toString();
            }
            if (!text.endsWith("\n")) throw new IOException("Manifiesto incompleto.");
            String[] lines = text.split("\n", -1);
            String[] header = lines[0].split("\t", -1);
            if (header.length != 2 || !HEADER.equals(header[0])
                    || !(header[1].equals("commands") || header[1].matches("practice-library/v[0-9]+"))
                    || lines.length > MAX_ENTRIES + 2)
                throw new IOException("Ámbito de respaldo inválido.");
            var entries = new TreeMap<String, Item>();
            for (int i = 1; i < lines.length - 1; i++) {
                String[] f = lines[i].split("\t", -1);
                if (f.length != 4) throw new IOException("Registro inválido.");
                byte[] raw = Base64.getUrlDecoder().decode(f[3]);
                String name = new String(raw, StandardCharsets.UTF_8);
                if (!Base64.getUrlEncoder().withoutPadding().encodeToString(name.getBytes(StandardCharsets.UTF_8)).equals(f[3]))
                    throw new IOException("Nombre no canónico.");
                validateName(name);
                long size = Long.parseLong(f[1]);
                boolean directory = f[0].equals("D");
                if (!(directory ? size == 0 && f[2].equals("-")
                        : f[0].equals("F") && size >= 0 && f[2].matches("[0-9a-f]{64}"))
                        || entries.putIfAbsent(name, new Item(directory, size, f[2])) != null)
                    throw new IOException("Registro inválido.");
            }
            return new Snapshot(header[1], Map.copyOf(entries));
        } catch (IllegalArgumentException invalid) {
            throw new IOException("Manifiesto inválido.", invalid);
        }
    }

    private static void validateName(String name) throws IOException {
        if (name.isBlank() || name.contains("\\") || name.contains(":")
                || name.chars().anyMatch(Character::isISOControl))
            throw new IOException("Ruta inválida.");
        for (String part : name.split("/", -1))
            if (part.isEmpty() || part.equals(".") || part.equals("..")
                    || part.endsWith(".") || part.endsWith(" "))
                throw new IOException("Ruta inválida.");
    }

    private static boolean safe(Path path, boolean directory) {
        return LibraryContentManifest.pathStatus(path, directory) == LibraryContentManifest.Status.MATCH;
    }
    private static MessageDigest digest() {
        try { return MessageDigest.getInstance("SHA-256"); }
        catch (java.security.NoSuchAlgorithmException impossible) { throw new AssertionError(impossible); }
    }
}
