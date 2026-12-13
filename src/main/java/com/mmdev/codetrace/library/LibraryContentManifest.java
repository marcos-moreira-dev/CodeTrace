package com.mmdev.codetrace.library;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HexFormat;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/** Expected contents of a bundled pack, after all layout/content adaptations.
 * Read-only comparison, not proof of ownership or authority to remove files.
 */
public record LibraryContentManifest(String catalogVersion, String pack,
                                     Map<String, Entry> entries) {
    public record Entry(long bytes, String sha256) {
        public Entry {
            if (bytes < 0 || sha256 == null || !sha256.matches("[0-9a-f]{64}"))
                throw new IllegalArgumentException("Invalid content identity");
        }
        public static Entry of(byte[] bytes) {
            return new Entry(bytes.length, HexFormat.of().formatHex(digest().digest(bytes)));
        }
    }

    public enum Status { MATCH, MISSING, MODIFIED, UNSAFE, UNREADABLE }
    public record Inspection(Map<String, Status> files, Set<String> unexpected,
                             boolean complete) {
        public Inspection {
            files = Collections.unmodifiableMap(new TreeMap<>(files));
            unexpected = Collections.unmodifiableSet(new TreeSet<>(unexpected));
        }
        public boolean matchesExpected() {
            return complete && unexpected.isEmpty()
                    && files.values().stream().allMatch(s -> s == Status.MATCH);
        }
    }

    public LibraryContentManifest {
        if (catalogVersion == null || !catalogVersion.matches("v[0-9]+")
                || pack == null || !pack.matches("[a-z][a-z0-9-]*"))
            throw new IllegalArgumentException("Invalid catalogue identity");
        var sorted = new TreeMap<String, Entry>();
        entries.forEach((path, entry) -> {
            if (path == null || path.isBlank() || path.startsWith("/")
                    || path.contains("\\") || path.contains(":")
                    || java.util.Arrays.stream(path.split("/", -1))
                            .anyMatch(p -> p.isEmpty() || p.equals(".") || p.equals("..")))
                throw new IllegalArgumentException("Unsafe manifest path");
            sorted.put(path, java.util.Objects.requireNonNull(entry));
        });
        entries = Collections.unmodifiableMap(sorted);
    }

    /** Deterministic expected-content snapshot, not a provenance certificate. */
    public byte[] encode() {
        var out = new StringBuilder("CODETRACE_EXPECTED_V1\t")
                .append(catalogVersion).append('\t').append(pack).append('\n');
        entries.forEach((name, entry) -> out.append(entry.sha256()).append('\t')
                .append(entry.bytes()).append('\t')
                .append(java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(
                        name.getBytes(java.nio.charset.StandardCharsets.UTF_8))).append('\n'));
        return out.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public Inspection inspect(Path packRoot) {
        Path root = packRoot.toAbsolutePath().normalize();
        var states = new TreeMap<String, Status>();
        var unexpected = new TreeSet<String>();
        var directories = new TreeSet<String>();
        directories.add("");
        for (String name : entries.keySet()) {
            int slash = name.lastIndexOf('/');
            while (slash >= 0) {
                String parent = name.substring(0, slash);
                directories.add(parent);
                slash = parent.lastIndexOf('/');
            }
            states.put(name, compare(root, name, entries.get(name)));
        }
        boolean complete = true;
        // Enumerate only expected directories, not arbitrary unknown trees.
        for (String relative : directories) {
            Path dir = relative.isEmpty() ? root : root.resolve(relative);
            Status safety = pathStatus(dir, true);
            if (safety == Status.MISSING) continue;
            if (safety != Status.MATCH) {
                complete = false;
                continue;
            }
            try (var children = Files.list(dir)) {
                for (Path child : children.toList()) {
                    String name = root.relativize(child).toString().replace('\\', '/');
                    if (!entries.containsKey(name) && !directories.contains(name))
                        unexpected.add(name);
                }
            } catch (IOException | RuntimeException error) {
                complete = false;
            }
        }
        return new Inspection(states, unexpected, complete
                && states.values().stream().noneMatch(s -> s == Status.UNSAFE || s == Status.UNREADABLE));
    }

    private static Status compare(Path root, String relative, Entry expected) {
        Path file = root.resolve(relative);
        Status state = pathStatus(file, false);
        if (state != Status.MATCH) return state;
        try {
            if (Files.size(file) != expected.bytes()) return Status.MODIFIED;
            MessageDigest sha = digest();
            try (var stream = Files.newInputStream(file, LinkOption.NOFOLLOW_LINKS)) {
                byte[] buffer = new byte[8192];
                long remaining = expected.bytes();
                while (remaining > 0) {
                    int count = stream.read(buffer, 0, (int)Math.min(buffer.length, remaining));
                    if (count < 0) return Status.MODIFIED;
                    sha.update(buffer, 0, count);
                    remaining -= count;
                }
                if (stream.read() != -1) return Status.MODIFIED;
            }
            return HexFormat.of().formatHex(sha.digest()).equals(expected.sha256())
                    ? Status.MATCH : Status.MODIFIED;
        } catch (IOException | RuntimeException error) {
            return Status.UNREADABLE;
        }
    }

    static Status pathStatus(Path path, boolean directory) {
        try {
            // Inspect each ancestor before continuing: never walk a known
            // link or redirected path. Java cannot certify every Windows
            // reparse type or prevent concurrent external path substitution.
            Path current = path.getRoot();
            for (Path part : path) {
                current = current.resolve(part);
                BasicFileAttributes a = Files.readAttributes(current,
                        BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                boolean requireDirectory = !current.equals(path) || directory;
                if (a.isSymbolicLink() || a.isOther()
                        || (requireDirectory ? !a.isDirectory() : !a.isRegularFile())
                        || !current.equals(current.toRealPath()))
                    return Status.UNSAFE;
            }
            return Status.MATCH;
        } catch (java.nio.file.NoSuchFileException missing) {
            return Status.MISSING;
        } catch (IOException | RuntimeException error) {
            return Status.UNREADABLE;
        }
    }

    private static MessageDigest digest() {
        try { return MessageDigest.getInstance("SHA-256"); }
        catch (NoSuchAlgorithmException impossible) { throw new AssertionError(impossible); }
    }
}
