package com.mmdev.codetrace.library;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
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
    /** v26 organizes the integrated invoice learner project without rewriting earlier caches. */
    public static final String CATALOG_VERSION = "v26";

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
    public static final Pack JAVAFX = new Pack("javafx21", "JavaFX 21", ".java");
    public static final Pack POSTGRESQL = new Pack("postgresql18", "PostgreSQL 18", ".sql");
    public static final Pack SPRING_BOOT = new Pack("spring-boot4", "Spring Boot 4", ".java");
    public static final Pack ANGULAR = new Pack("angular22", "Angular 22", ".ts");
    public static final Pack FACTURADOR = new Pack("facturador-ecuador", "Facturador electrónico · Ecuador", ".sql");
    private static final List<Pack> STUDY_PACKS = List.of(JAVAFX, POSTGRESQL, SPRING_BOOT, ANGULAR, FACTURADOR);
    private final List<String> facturadorEntries;
    private final List<String> angularEntries;
    private final Map<String, List<StudyLayout.Resource>> studyLayouts;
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
        this.angularEntries = readResourcePaths("/angular-labs/catalog.txt");
        if (angularEntries.isEmpty() || !angularEntries.getFirst().equals("GUIA.md"))
            throw new IOException("Angular collection must begin with GUIA.md");
        this.facturadorEntries = readResourcePaths("/facturador-ecuador/catalog.txt");
        if (facturadorEntries.isEmpty() || !facturadorEntries.getFirst().equals("GUIA.md"))
            throw new IOException("Facturador collection must begin with GUIA.md");
        this.studyLayouts = Map.of(
                JAVAFX.id(), StudyLayout.read(JAVAFX.id()),
                POSTGRESQL.id(), StudyLayout.read(POSTGRESQL.id()),
                SPRING_BOOT.id(), StudyLayout.read(SPRING_BOOT.id()));
        var availableGuides = new HashMap<String, List<String>>();
        for (Pack pack : PACKS) {
            String id = pack.id();
            String manifest = "/practice-guides/" + id + "/catalog.txt";
            // Existing documented packs remain mandatory; other packs opt in by manifest.
            if (id.equals("java21") || id.equals("typescript")
                    || BuiltInLibrary.class.getResource(manifest) != null) {
                availableGuides.put(id, readGuides(id));
            }
        }
        this.guides = Map.copyOf(availableGuides);
    }

    public List<Pack> packs() { return PACKS; }

    public List<Pack> allPacks() {
        var result = new ArrayList<>(PACKS);
        result.addAll(1, STUDY_PACKS);
        return List.copyOf(result);
    }

    public int size(Pack pack) {
        return entries(pack).size();
    }

    public List<String> entries(Pack pack) {
        validate(pack);
        if (ANGULAR.equals(pack)) return angularEntries.stream().map(AngularStudyLayout::destination).toList();
        if (FACTURADOR.equals(pack)) return facturadorEntries.stream().map(FacturadorStudyLayout::destination).toList();
        if (STUDY_PACKS.contains(pack))
            return studyLayouts.get(pack.id()).stream().map(StudyLayout.Resource::destination).toList();
        return LEARNING_LABS.equals(pack) ? labEntries : catalog.get(pack.id()).stream()
                .map(PracticeProjectLayout::source).toList();
    }

    public boolean studyPack(Pack pack) {
        return STUDY_PACKS.contains(pack);
    }

    public int projectCount(Pack pack) {
        if (!studyPack(pack)) return 0;
        if (FACTURADOR.equals(pack)) return 1;
        return (int) entries(pack).stream().filter(p -> p.endsWith("/BUILD_ORDER.md")).count();
    }

    /** Supplemental assets are deliberately counted separately from source files. */
    public List<String> guideEntries(Pack pack) {
        validate(pack);
        return guides.getOrDefault(pack.id(), List.of()).stream()
                .map(PracticeProjectLayout::guide).toList();
    }

    public int guideCount(Pack pack) {
        return (int) guideEntries(pack).stream().filter(p -> p.endsWith(".md")).count();
    }

    /**
     * Prepares a complete reference pack offline. Missing bundled files can
     * be recreated, but changed files must never be silently overwritten.
     * Typed progress is kept separately in the session.
     */
    public Path open(Pack pack) throws IOException {
        validate(pack);
        Path folder = cacheRoot.resolve(LEARNING_LABS.equals(pack)
                ? "learning-labs-v2" : pack.id()).toAbsolutePath().normalize();
        LibraryContentManifest manifest = expectedManifest(pack);
        return LibraryMaterialization.withLock(folder.getParent(), metadata -> {
            var before = manifest.inspect(folder);
            if (!before.complete() || before.files().values().stream().anyMatch(
                    status -> status != LibraryContentManifest.Status.MATCH
                            && status != LibraryContentManifest.Status.MISSING))
                throw new LibraryConflictException(folder);
            LibraryMaterialization.ensureDirectories(folder);
            visitPack(pack, (resource, name, studyId) ->
                    materialize(folder, resource, name, studyId));
            var after = manifest.inspect(folder);
            if (!after.complete() || after.files().values().stream().anyMatch(
                    status -> status != LibraryContentManifest.Status.MATCH))
                throw new IOException("No se pudo verificar el contenido de la biblioteca: " + folder);
            LibraryMaterialization.persistExpected(metadata, manifest);
            return folder;
        });
    }

    /** A conflict is distinct from a generic I/O failure; the UI may offer
     * an explicitly requested independent copy without changing the original.
     */
    public static final class LibraryConflictException extends IOException {
        public LibraryConflictException(Path folder) {
            super("La biblioteca contiene archivos modificados o inseguros. "
                    + "Se conservaron sin cambios: " + folder);
        }
    }

    /**
     * Export a verified clean reference into a newly allocated user-owned
     * directory. Never overwrite, relocate or delete the original pack;
     * existing sessions keep their exact reference paths. The copy is a
     * personal reference, not another version of the managed cache.
     */
    public Path exportCleanCopy(Pack pack, Path selectedParent) throws IOException {
        validate(pack);
        Path destinationParent = Objects.requireNonNull(selectedParent)
                .toAbsolutePath().normalize();
        Path managed = Path.of(System.getProperty("user.home"), ".codetrace",
                "practice-library").toAbsolutePath().normalize();
        if (destinationParent.startsWith(cacheRoot.toAbsolutePath().normalize())
                || destinationParent.startsWith(managed))
            throw new IOException("Elige una carpeta fuera de la biblioteca administrada.");
        if (LibraryContentManifest.pathStatus(destinationParent, true)
                != LibraryContentManifest.Status.MATCH)
            throw new IOException("La carpeta de destino no se puede verificar.");
        LibraryContentManifest manifest = expectedManifest(pack);
        Path copy = Files.createTempDirectory(destinationParent,
                "CodeTrace-" + CATALOG_VERSION + "-" + pack.id() + "-");
        try {
            visitPack(pack, (resource, name, studyId) -> {
                if (Thread.currentThread().isInterrupted())
                    throw new IOException("Copia cancelada.");
                materialize(copy, resource, name, studyId);
            });
            if (!manifest.inspect(copy).matchesExpected())
                throw new IOException("No se pudo verificar la copia completa.");
            return copy;
        } catch (IOException | RuntimeException failure) {
            // No recursive cleanup of a user-selected location. Keep any
            // partially exported data visible and identify its exact folder.
            throw new IOException("No se completó la copia. La carpeta parcial se conserva: "
                    + copy, failure);
        }
    }

    /** Expected bytes come from the same resource/adaptation path as open(). */
    public LibraryContentManifest expectedManifest(Pack pack) throws IOException {
        validate(pack);
        var entries = new java.util.TreeMap<String, LibraryContentManifest.Entry>();
        visitPack(pack, (resource, name, studyId) -> {
            byte[] bytes = materializedBytes(resource, name, studyId);
            if (entries.putIfAbsent(name, LibraryContentManifest.Entry.of(bytes)) != null)
                throw new IOException("Duplicate destination: " + name);
        });
        return new LibraryContentManifest(CATALOG_VERSION, pack.id(), entries);
    }

    public LibraryContentManifest.Inspection inspect(Pack pack) throws IOException {
        Path folder = cacheRoot.resolve(LEARNING_LABS.equals(pack)
                ? "learning-labs-v2" : pack.id()).toAbsolutePath().normalize();
        return expectedManifest(pack).inspect(folder);
    }

    @FunctionalInterface
    private interface PackVisitor {
        void accept(String resource, String name, String studyId) throws IOException;
    }

    private void visitPack(Pack pack, PackVisitor visitor) throws IOException {
        String prefix = LEARNING_LABS.equals(pack) ? "/learning-labs/"
                : "/practice/" + pack.id() + "/";
        if (ANGULAR.equals(pack)) {
            for (String name : angularEntries) visitor.accept("/angular-labs/" + name,
                    AngularStudyLayout.destination(name), ANGULAR.id());
        } else if (FACTURADOR.equals(pack)) {
            for (String name : facturadorEntries)
                visitor.accept("/facturador-ecuador/" + name,
                        FacturadorStudyLayout.destination(name), FACTURADOR.id());
        } else if (studyPack(pack)) {
            for (var resource : studyLayouts.get(pack.id())) {
                visitor.accept("/learning-labs/" + resource.source(),
                        resource.destination(), pack.id());
            }
        } else if (LEARNING_LABS.equals(pack)) {
            for (String name : labEntries) visitor.accept(prefix + name, name, null);
        } else {
            for (String name : catalog.get(pack.id()))
                visitor.accept(prefix + name, PracticeProjectLayout.source(name), null);
            for (String name : guides.getOrDefault(pack.id(), List.of()))
                visitor.accept("/practice-guides/" + pack.id() + "/" + name,
                        PracticeProjectLayout.guide(name), pack.id());
        }
    }

    private static void materialize(Path folder, String resource, String name, String studyId) throws IOException {
        Path file = folder.resolve(name).normalize();
        if (!file.startsWith(folder) || file.equals(folder))
            throw new IOException("Invalid bundled path: " + name);
        LibraryMaterialization.ensureDirectories(file.getParent());
        byte[] original = materializedBytes(resource, name, studyId);
        var status = LibraryContentManifest.pathStatus(file, false);
        if (status == LibraryContentManifest.Status.MISSING) {
            LibraryMaterialization.publishNew(file, original);
        } else if (status != LibraryContentManifest.Status.MATCH
                || !Arrays.equals(original, Files.readAllBytes(file))) {
            throw new IOException("Archivo modificado o inseguro; se conservó: " + file);
        }
    }

    private static byte[] materializedBytes(String resource, String name, String studyId)
            throws IOException {
        try (InputStream input = BuiltInLibrary.class.getResourceAsStream(resource)) {
            if (input == null) throw new IOException("Bundled resource missing: " + resource);
            byte[] original = input.readAllBytes();
            if (ANGULAR.id().equals(studyId)) {
                String originalName = resource.substring("/angular-labs/".length());
                if (AngularStudyLayout.requiresAdaptation(originalName))
                    original = AngularStudyLayout.adapt(originalName, new String(original, StandardCharsets.UTF_8))
                            .getBytes(StandardCharsets.UTF_8);
            } else if (FACTURADOR.id().equals(studyId)) {
                String originalName = resource.substring("/facturador-ecuador/".length());
                if (FacturadorStudyLayout.requiresAdaptation(originalName))
                    original = FacturadorStudyLayout.adapt(originalName, new String(original, StandardCharsets.UTF_8))
                            .getBytes(StandardCharsets.UTF_8);
            } else if (studyId != null && name.endsWith("/BUILD_ORDER.md")) {
                String guide = StudyLayout.guide(studyId, new String(original, StandardCharsets.UTF_8));
                if (resource.startsWith("/practice-guides/")) {
                    String originalName = resource.substring(("/practice-guides/" + studyId + "/").length());
                    guide = PracticeProjectLayout.adaptGuide(originalName, guide);
                }
                original = guide.getBytes(StandardCharsets.UTF_8);
            }
            return original;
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
        if (!PACKS.contains(pack) && !STUDY_PACKS.contains(pack) && !LEARNING_LABS.equals(pack)) throw new IllegalArgumentException("Unknown library pack");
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
