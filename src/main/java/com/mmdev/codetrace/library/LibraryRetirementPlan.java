package com.mmdev.codetrace.library;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Predicate;

/**
 * A bounded, read-only inventory. Every version is protected until an explicit
 * retirement protocol establishes ownership, reference preservation and consent.
 * Logical file lengths are not physical allocation or guaranteed free space.
 */
public final class LibraryRetirementPlan {
    private LibraryRetirementPlan() {}
    private static final int MAX_ENTRIES = 100_000;
    private static final int MAX_DEPTH = 64;
    public enum Reason {
        CURRENT_CATALOG, HISTORICAL_DEPENDENCIES_UNKNOWN, UNKNOWN_ENTRY,
        UNSAFE_OR_INCOMPLETE_SCAN, KNOWN_REFERENCE, STORED_CONFIGURATION,
        PERSONAL_SESSION_PRESENT, CONTENT_NOT_VERIFIED
    }
    public record Row(String version, long observedBytes, boolean sizeComplete,
                      Set<Reason> reasons) {
        public Row { reasons = Set.copyOf(reasons); }
        public long automaticallyReclaimableBytes() { return 0; }
    }
    public record Report(List<Row> rows) {
        public Report { rows = List.copyOf(rows); }
        public long observedBytes() {
            return rows.stream().mapToLong(Row::observedBytes)
                    .reduce(0, LibraryRetirementPlan::addBounded);
        }
        public long automaticallyReclaimableBytes() { return 0; }
        public boolean sizeComplete() { return rows.stream().allMatch(Row::sizeComplete); }
        public String describe() {
            var text = new StringBuilder("Consulta de solo lectura. No se eliminarán archivos.\n")
                    .append("Espacio lógico observado: ").append(format(observedBytes()))
                    .append(sizeComplete() ? "\n" : " (medición parcial)\n")
                    .append("Liberación automática autorizada: 0 MiB.\n\n");
            if (rows.isEmpty()) text.append("No hay bibliotecas almacenadas.\n");
            for (Row row : rows) {
                text.append(row.version()).append(" · ").append(format(row.observedBytes()));
                if (!row.sizeComplete()) text.append(" (parcial)");
                text.append(" · Conservar\n");
                for (Reason reason : Reason.values()) {
                    if (row.reasons().contains(reason))
                        text.append("  - ").append(label(reason)).append('\n');
                }
            }
            return text.append("\nUna sesión guardada fuera de estas carpetas puede "
                    + "depender de una versión histórica. La ausencia de indicios no demuestra "
                    + "que una biblioteca sea prescindible. No se inspeccionan proyectos externos.").toString();
        }
    }

    public static Report inspect(Path libraryRoot, Collection<Path> knownReferences,
                                 Predicate<Path> storedConfiguration) throws IOException {
        Path root = libraryRoot.toAbsolutePath().normalize();
        var references = knownReferences.stream().map(p -> p.toAbsolutePath().normalize()).toList();
        var rows = new ArrayList<Row>();
        for (var version : LibraryVersionInventory.inspect(root)) {
            if (Thread.currentThread().isInterrupted()) throw new IOException("Consulta cancelada");
            Path folder = root.resolve(version.name());
            var reasons = EnumSet.of(Reason.CONTENT_NOT_VERIFIED);
            switch (version.classification()) {
                case CURRENT -> reasons.add(Reason.CURRENT_CATALOG);
                case HISTORICAL_UNVERIFIED -> reasons.add(Reason.HISTORICAL_DEPENDENCIES_UNKNOWN);
                case UNKNOWN -> reasons.add(Reason.UNKNOWN_ENTRY);
                case UNSAFE -> reasons.add(Reason.UNSAFE_OR_INCOMPLETE_SCAN);
            }
            if (references.stream().anyMatch(p -> p.startsWith(folder) || folder.startsWith(p)))
                reasons.add(Reason.KNOWN_REFERENCE);
            // Do not enter unknown or unsafe top-level entries.
            if (version.classification() == LibraryVersionInventory.Classification.UNKNOWN
                    || version.classification() == LibraryVersionInventory.Classification.UNSAFE) {
                rows.add(new Row(version.name(), 0, false, reasons));
                continue;
            }
            var scan = new Scan(folder, reasons, storedConfiguration);
            try {
                Files.walkFileTree(folder, Set.of(), MAX_DEPTH, scan);
            } catch (IOException | RuntimeException incomplete) {
                if (Thread.currentThread().isInterrupted())
                    throw new IOException("Consulta cancelada", incomplete);
                scan.incomplete();
            }
            rows.add(new Row(version.name(), scan.bytes, scan.complete, reasons));
        }
        return new Report(rows);
    }

    private static final class Scan extends SimpleFileVisitor<Path> {
        final Path root;
        final EnumSet<Reason> reasons;
        final Predicate<Path> configuration;
        int entries;
        long bytes;
        boolean complete = true;
        Scan(Path root, EnumSet<Reason> reasons, Predicate<Path> configuration) {
            this.root = root;
            this.reasons = reasons;
            this.configuration = configuration;
        }
        void incomplete() {
            complete = false;
            reasons.add(Reason.UNSAFE_OR_INCOMPLETE_SCAN);
        }
        boolean allowed() {
            if (Thread.currentThread().isInterrupted() || ++entries > MAX_ENTRIES) {
                incomplete();
                return false;
            }
            return true;
        }
        @Override public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes a) {
            if (!allowed()) return FileVisitResult.TERMINATE;
            if (LibraryContentManifest.pathStatus(path, true) != LibraryContentManifest.Status.MATCH) {
                incomplete();
                return FileVisitResult.SKIP_SUBTREE;
            }
            // Test common project roots, not all possible nested references.
            if (path.equals(root) || path.getParent().equals(root)) {
                try {
                    if (configuration.test(path)) reasons.add(Reason.STORED_CONFIGURATION);
                } catch (RuntimeException inaccessible) { incomplete(); }
            }
            return FileVisitResult.CONTINUE;
        }
        @Override public FileVisitResult visitFile(Path path, BasicFileAttributes a) {
            if (!allowed()) return FileVisitResult.TERMINATE;
            if (!a.isRegularFile() || a.isSymbolicLink() || a.isOther()
                    || LibraryContentManifest.pathStatus(path, false) != LibraryContentManifest.Status.MATCH) {
                incomplete();
                return FileVisitResult.CONTINUE;
            }
            bytes = addBounded(bytes, a.size());
            if (path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".ctrace"))
                reasons.add(Reason.PERSONAL_SESSION_PRESENT);
            return FileVisitResult.CONTINUE;
        }
        @Override public FileVisitResult visitFileFailed(Path path, IOException failure) {
            incomplete();
            return allowed() ? FileVisitResult.CONTINUE : FileVisitResult.TERMINATE;
        }
        @Override public FileVisitResult postVisitDirectory(Path dir, IOException failure) {
            if (failure != null) incomplete();
            return FileVisitResult.CONTINUE;
        }
    }

    private static long addBounded(long a, long b) {
        return Long.MAX_VALUE - a < b ? Long.MAX_VALUE : a + b;
    }
    private static String format(long bytes) {
        return String.format(Locale.ROOT, "%.2f MiB", bytes / 1048576.0);
    }
    private static String label(Reason reason) {
        return switch (reason) {
            case CURRENT_CATALOG -> "Catálogo vigente";
            case HISTORICAL_DEPENDENCIES_UNKNOWN -> "Dependencias históricas no comprobadas";
            case UNKNOWN_ENTRY -> "Contenido de propiedad desconocida";
            case UNSAFE_OR_INCOMPLETE_SCAN -> "Ruta insegura o medición incompleta";
            case KNOWN_REFERENCE -> "Referencia conocida";
            case STORED_CONFIGURATION -> "Configuración de proyecto asociada";
            case PERSONAL_SESSION_PRESENT -> "Contiene un archivo de sesión personal";
            case CONTENT_NOT_VERIFIED -> "Integridad y propiedad no certificadas para retirada";
        };
    }
}
