package com.mmdev.codetrace.lifecycle;

import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

/**
 * Exact allowlist of global preferences. No node removal, wildcard cleanup,
 * project exclusions, command files or session data. Backup before mutation.
 * Caller must ensure other CodeTrace instances (including old versions) are
 * closed; Java Preferences is not a transactional cross-process database.
 */
public final class ProfilePreferencesMaintenance {
    private static final String FORMAT = "codetrace.preferences.v1";
    private static final long MAX_BACKUP = 128 * 1024;
    private static final Map<String, List<String>> KEYS = Map.of(
            "app", List.of("editor.font", "editor.size", "explorer.visible",
                    "keyboard.layout", "practice.typingSounds", "practice.correctTypingSound",
                    "practice.errorTypingSound", "editor.opacity", "practice.turbo",
                    "practice.completionSound", "practice.completionDialog",
                    "notice.readOnlyConsultation.v2", "graph.layout.v2", "editor.theme",
                    "editor.delimiters", "editor.delimiterMode", "editor.delimiterAccent",
                    "editor.commentOpacity", "practice.includeComments", "practice.omitDependencies"),
            "commands", List.of("confirmRealFileExecution"),
            "reference", List.of("include.source", "include.configuration",
                    "include.documentation", "include.other"));
    private final Preferences root;

    public ProfilePreferencesMaintenance(Preferences root) {
        this.root = java.util.Objects.requireNonNull(root);
    }

    public static ProfilePreferencesMaintenance current() {
        return new ProfilePreferencesMaintenance(Preferences.userRoot().node("com/mmdev/codetrace"));
    }

    public Path backupAndReset(Path destination) throws IOException, BackingStoreException {
        Path folder = destination.toAbsolutePath().normalize();
        Path managed = Path.of(System.getProperty("user.home"), ".codetrace")
                .toAbsolutePath().normalize();
        if (folder.startsWith(managed) || !Files.isDirectory(folder, LinkOption.NOFOLLOW_LINKS)
                || !folder.equals(folder.toRealPath()))
            throw new IOException("Elige una carpeta personal verificable fuera de .codetrace.");
        Map<String, String> previous = snapshot();
        Properties data = new Properties();
        data.setProperty("format", FORMAT);
        previous.forEach(data::setProperty);
        Path backup = Files.createTempFile(folder, "CodeTrace-preferencias-", ".properties");
        // No replacement of any user file. A partial backup is preserved on error.
        try (var channel = FileChannel.open(backup, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS)) {
            data.store(Channels.newOutputStream(channel), "CodeTrace: preferencias globales");
            channel.force(true);
        }
        if (!read(backup).equals(previous))
            throw new IOException("No se pudo verificar el respaldo: " + backup);
        if (!snapshot().equals(previous))
            throw new IOException("Las preferencias cambiaron durante el respaldo: " + backup);
        try {
            for (String key : previous.keySet()) remove(key);
            root.flush();
            if (!snapshot().isEmpty()) throw new BackingStoreException("Quedaron preferencias sin restablecer");
        } catch (BackingStoreException | RuntimeException failure) {
            // Best effort rollback, never claim success when flush failed.
            try { restoreMissing(previous); }
            catch (BackingStoreException | RuntimeException rollback) { failure.addSuppressed(rollback); }
            throw new IOException("No se completó el restablecimiento. Respaldo: " + backup, failure);
        }
        return backup;
    }

    public void restore(Path backup) throws IOException, BackingStoreException {
        Map<String, String> desired = read(backup.toAbsolutePath().normalize());
        Map<String, String> before = snapshot();
        for (var entry : desired.entrySet()) {
            String existing = before.get(entry.getKey());
            if (existing != null && !existing.equals(entry.getValue()))
                throw new IOException("Existen preferencias distintas; no se sobrescribieron.");
        }
        var added = new java.util.ArrayList<String>();
        try {
            for (var entry : desired.entrySet()) {
                if (!before.containsKey(entry.getKey())) {
                    put(entry.getKey(), entry.getValue());
                    added.add(entry.getKey());
                }
            }
            root.flush();
            if (!snapshot().entrySet().containsAll(desired.entrySet()))
                throw new BackingStoreException("Respaldo no restaurado completamente");
        } catch (BackingStoreException | RuntimeException failure) {
            try {
                for (String key : added) {
                    if (java.util.Objects.equals(value(key), desired.get(key))) remove(key);
                }
                root.flush();
            } catch (BackingStoreException | RuntimeException rollback) { failure.addSuppressed(rollback); }
            throw new IOException("Restauración incompleta. Se conserva el respaldo.", failure);
        }
    }

    private Map<String, String> snapshot() throws BackingStoreException {
        root.sync();
        Map<String, String> result = new LinkedHashMap<>();
        for (var section : KEYS.entrySet()) {
            if (!root.nodeExists(section.getKey())) continue;
            Preferences node = root.node(section.getKey());
            for (String key : section.getValue()) {
                String value = node.get(key, null);
                if (value != null) result.put(section.getKey() + "/" + key, value);
            }
        }
        return result;
    }

    private static Map<String, String> read(Path file) throws IOException {
        if (!Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)
                || !file.equals(file.toRealPath()) || Files.size(file) > MAX_BACKUP)
            throw new IOException("Respaldo inválido o inaccesible");
        Properties data = new Properties();
        try (var in = Files.newInputStream(file, LinkOption.NOFOLLOW_LINKS)) {
            byte[] bytes = in.readNBytes((int) MAX_BACKUP + 1);
            if (bytes.length > MAX_BACKUP) throw new IOException("Respaldo demasiado grande");
            data.load(new java.io.ByteArrayInputStream(bytes));
        } catch (IllegalArgumentException invalid) { throw new IOException("Respaldo inválido", invalid); }
        if (!FORMAT.equals(data.remove("format"))) throw new IOException("Formato de respaldo desconocido");
        var result = new LinkedHashMap<String, String>();
        for (String key : data.stringPropertyNames()) {
            int slash = key.indexOf('/');
            if (slash <= 0 || !KEYS.getOrDefault(key.substring(0, slash), List.of())
                    .contains(key.substring(slash + 1))
                    || data.getProperty(key).length() > Preferences.MAX_VALUE_LENGTH)
                throw new IOException("El respaldo contiene preferencias no autorizadas");
            result.put(key, data.getProperty(key));
        }
        return result;
    }

    private String value(String key) {
        int slash = key.indexOf('/');
        return root.node(key.substring(0, slash)).get(key.substring(slash + 1), null);
    }
    private void put(String key, String value) {
        int slash = key.indexOf('/');
        root.node(key.substring(0, slash)).put(key.substring(slash + 1), value);
    }
    private void remove(String key) {
        int slash = key.indexOf('/');
        root.node(key.substring(0, slash)).remove(key.substring(slash + 1));
    }
    private void restoreMissing(Map<String, String> previous) throws BackingStoreException {
        previous.forEach((key, value) -> { if (value(key) == null) put(key, value); });
        root.flush();
    }
}
