package com.mmdev.codetrace.library;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Original, read-only practice references packaged inside CodeTrace.
 * No network operations or generated teaching text. References are materialized
 * into a versioned, private application folder solely because the existing
 * reference engine expects real file paths.
  * <p><strong>Engineering rationale.</strong> Practice packs are bundled, offline teaching content distinct from the user's selected reference folder. Extraction must use controlled destinations and paths, and loading a lesson should still enter the usual read-only reference and transcription workflow instead of creating a second editor.</p>
*/
public final class BuiltInLibrary {
    /** v16 preserves older cached references while adding study guides and revised sources. */
    public static final String CATALOG_VERSION = "v16";

    public record Pack(String id, String name, String extension) {
        public Pack {
            if (!id.matches("[a-z][a-z0-9-]*") || name.isBlank()
                    || extension.isBlank()) throw new IllegalArgumentException("Invalid pack");
        }
    }

    private static final List<Pack> PACKS = List.of(
            new Pack("java21", "Java 21", ".java"),
            new Pack("kotlin", "Kotlin 2.2", ".kt"),
            new Pack("typescript", "TypeScript", ".ts"),
            new Pack("javascript", "JavaScript", ".js"),
            new Pack("python", "Python", ".py"),
            new Pack("c", "C", ".c"),
            new Pack("cpp", "C++", ".cpp"),
            new Pack("csharp", "C#", ".cs"),
            new Pack("go", "Go", ".go"),
            new Pack("ruby", "Ruby", ".rb"),
            new Pack("powershell", "PowerShell", ".ps1"),
            new Pack("shell", "Shell (Linux)", ".sh"),
            new Pack("cmd", "Windows CMD", ".cmd"),
            new Pack("nasm-x64", "Ensamblador NASM x86-64 (Intel)", ".asm")
    );

    /** Independent content collection; the original language catalog stays stable. */
    public static final Pack LEARNING_LABS =
            new Pack("learning-labs", "Laboratorios · JavaFX / PostgreSQL / Spring Boot", ".md");
    private final List<String> labEntries;
    private final Map<String, List<String>> guides;

    private final Path cacheRoot;
    private final Map<String, List<String>> catalog;

    public BuiltInLibrary() throws IOException {
        this(Path.of(System.getProperty("user.home"), ".codetrace",
                "practice-library", CATALOG_VERSION));
    }

    /** A configurable cache path keeps test runs isolated from user data. */
    public BuiltInLibrary(Path cacheRoot) throws IOException {
        this.cacheRoot = Objects.requireNonNull(cacheRoot);
        this.catalog = readCatalog();
        this.labEntries = readLabCatalog();
        this.guides = Map.of(
                "java21", readGuides("java21"),
                "typescript", readGuides("typescript"));
    }

    public List<Pack> packs() { return PACKS; }

    public List<Pack> allPacks() {
        var result = new ArrayList<>(PACKS);
        result.add(LEARNING_LABS);
        return List.copyOf(result);
    }

    public int size(Pack pack) {
        return entries(pack).size();
    }

    public List<String> entries(Pack pack) {
        validate(pack);
        return LEARNING_LABS.equals(pack) ? labEntries : catalog.get(pack.id());
    }

    /** Supplemental assets are deliberately counted separately from source files. */
    public List<String> guideEntries(Pack pack) {
        validate(pack);
        return guides.getOrDefault(pack.id(), List.of());
    }

    public int guideCount(Pack pack) {
        return (int) guideEntries(pack).stream().filter(p -> p.endsWith(".md")).count();
    }

    /**
     * Prepares a complete reference pack offline. Files are intentionally
     * restored if changed; typed progress is kept separately in the session.
     */
    public Path open(Pack pack) throws IOException {
        validate(pack);
        Path folder = cacheRoot.resolve(LEARNING_LABS.equals(pack)
                ? "learning-labs-v2" : pack.id()).toAbsolutePath().normalize();
        Files.createDirectories(folder.getParent());
        ensureDirectory(folder);
        String prefix = LEARNING_LABS.equals(pack) ? "/learning-labs/"
                : "/practice/" + pack.id() + "/";
        for (String name : entries(pack)) materialize(folder, prefix, name);
        for (String name : guideEntries(pack))
            materialize(folder, "/practice-guides/" + pack.id() + "/", name);
        return folder;
    }

    /** Refuse symbolic links in an extracted pack rather than following them. */
    private static void ensureDirectory(Path directory) throws IOException {
        if (!Files.exists(directory, LinkOption.NOFOLLOW_LINKS)) {
            Files.createDirectory(directory);
        }
        if (!Files.isDirectory(directory, LinkOption.NOFOLLOW_LINKS)
                || Files.isSymbolicLink(directory)) {
            throw new IOException("Unsafe library directory: " + directory);
        }
    }

    private static void materialize(Path folder, String prefix, String name) throws IOException {
        Path file = folder.resolve(name).normalize();
        if (!file.startsWith(folder) || file.equals(folder))
            throw new IOException("Invalid bundled path: " + name);
        Path parent = folder;
        for (Path part : folder.relativize(file.getParent())) {
            parent = parent.resolve(part);
            ensureDirectory(parent);
        }
        if (Files.exists(file, LinkOption.NOFOLLOW_LINKS)
                && !Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)) {
            throw new IOException("Unsafe library file: " + file);
        }
        try (InputStream input = BuiltInLibrary.class.getResourceAsStream(prefix + name)) {
            if (input == null) throw new IOException("Bundled resource missing: " + prefix + name);
            byte[] original = input.readAllBytes();
            if (!Files.exists(file) || !Arrays.equals(original, Files.readAllBytes(file)))
                Files.write(file, original);
        }
    }

    private static List<String> readGuides(String packId) throws IOException {
        List<String> paths = readResourcePaths("/practice-guides/" + packId + "/catalog.txt");
        if (paths.isEmpty() || paths.stream().anyMatch(
                p -> !(p.endsWith(".md") || p.endsWith(".svg"))))
            throw new IOException("Invalid guide catalog: " + packId);
        return paths;
    }

    private void validate(Pack pack) {
        if (!PACKS.contains(pack) && !LEARNING_LABS.equals(pack)) throw new IllegalArgumentException("Unknown library pack");
    }

    private static List<String> readLabCatalog() throws IOException {
        List<String> paths = readResourcePaths("/learning-labs/catalog.txt");
        if (paths.isEmpty() || !paths.getFirst().equals("README.md"))
            throw new IOException("Learning labs catalog must begin with README.md");
        return paths;
    }

    private static List<String> readResourcePaths(String resource) throws IOException {
        InputStream input = BuiltInLibrary.class.getResourceAsStream(resource);
        if (input == null) throw new IOException("Catalog missing: " + resource);
        var paths = new ArrayList<String>();
        var unique = new HashSet<String>();
        try (var reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank() || line.startsWith("#")) continue;
                if (line.startsWith("/") || line.contains("..") || line.contains("\\")
                        || line.contains(":") || !unique.add(line)) {
                    throw new IOException("Invalid resource path: " + line);
                }
                paths.add(line);
            }
        }
        return List.copyOf(paths);
    }

    private static Map<String, List<String>> readCatalog() throws IOException {
        InputStream file = BuiltInLibrary.class.getResourceAsStream("/practice/catalog.tsv");
        if (file == null) throw new IOException("Internal practice catalog not bundled");
        Map<String, List<String>> parsed = new HashMap<>();
        Set<String> allowed = new HashSet<>();
        for (Pack p : PACKS) {
            allowed.add(p.id());
            parsed.put(p.id(), new ArrayList<>());
        }
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank() || line.startsWith("#")) continue;
                String[] fields = line.split("\t", -1);
                if (fields.length != 2 || !allowed.contains(fields[0])
                        || fields[1].isBlank() || fields[1].startsWith("/")
                        || fields[1].contains("..") || fields[1].contains("\\")) {
                    throw new IOException("Invalid internal catalog entry");
                }
                List<String> entries = parsed.get(fields[0]);
                if (entries.contains(fields[1])) {
                    throw new IOException("Duplicate internal exercise: " + fields[1]);
                }
                entries.add(fields[1]);
            }
        }
        for (Pack p : PACKS) {
            if (parsed.get(p.id()).isEmpty()) throw new IOException("Empty pack: " + p.id());
        }
        Map<String, List<String>> result = new HashMap<>();
        parsed.forEach((key, paths) -> result.put(key, List.copyOf(paths)));
        return Map.copyOf(result);
    }
}
