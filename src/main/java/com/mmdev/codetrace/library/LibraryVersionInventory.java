package com.mmdev.codetrace.library;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Read-only version discovery. Unknown historical references are always protected. */
public final class LibraryVersionInventory {
    private LibraryVersionInventory() {}

    public enum Classification { CURRENT, HISTORICAL_UNVERIFIED, UNKNOWN, UNSAFE }
    public record Version(String name, Classification classification) {}

    public static List<Version> inspect(Path libraryRoot) throws IOException {
        Path root = libraryRoot.toAbsolutePath().normalize();
        var status = LibraryContentManifest.pathStatus(root, true);
        if (status == LibraryContentManifest.Status.MISSING) return List.of();
        if (status != LibraryContentManifest.Status.MATCH)
            throw new IOException("Library root cannot be inspected safely");
        try (var entries = Files.list(root)) {
            return entries.sorted().map(path -> {
                String name = path.getFileName().toString();
                if (LibraryContentManifest.pathStatus(path, true)
                        != LibraryContentManifest.Status.MATCH)
                    return new Version(name, Classification.UNSAFE);
                if (name.equals(BuiltInLibrary.CATALOG_VERSION))
                    return new Version(name, Classification.CURRENT);
                return new Version(name, name.matches("v[0-9]+")
                        ? Classification.HISTORICAL_UNVERIFIED : Classification.UNKNOWN);
            }).toList();
        }
    }
}
