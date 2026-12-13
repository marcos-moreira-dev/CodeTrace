package com.mmdev.codetrace.library;

import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class LibraryContentManifestTest {
    @TempDir Path temp;

    @Test void expectedBytesIncludeAdaptationsAndGuides() throws Exception {
        Path cache = temp.toRealPath().resolve("v26");
        var library = new BuiltInLibrary(cache);
        for (var pack : java.util.List.of(library.packs().getFirst(),
                BuiltInLibrary.ANGULAR, BuiltInLibrary.FACTURADOR, BuiltInLibrary.JAVAFX)) {
            var manifest = library.expectedManifest(pack);
            assertEquals(library.entries(pack).size() + library.guideEntries(pack).size(),
                    manifest.entries().size());
            assertFalse(Files.exists(cache.resolve(pack.id())));
            Path folder = library.open(pack);
            assertTrue(manifest.inspect(folder).matchesExpected(), pack.id());
        }
    }

    @Test void inspectionDoesNotRepairModifyOrDeleteAnything() throws Exception {
        var library = new BuiltInLibrary(temp.toRealPath().resolve("v26"));
        var pack = library.packs().getFirst();
        Path folder = library.open(pack);
        var names = library.entries(pack);
        Path changed = folder.resolve(names.getFirst());
        Path missing = folder.resolve(names.get(1));
        Path extra = folder.resolve("personal.ctrace");
        Files.writeString(changed, "personal");
        Files.delete(missing);
        Files.writeString(extra, "keep");
        var result = library.inspect(pack);
        assertEquals(LibraryContentManifest.Status.MODIFIED, result.files().get(names.getFirst()));
        assertEquals(LibraryContentManifest.Status.MISSING, result.files().get(names.get(1)));
        assertTrue(result.unexpected().contains("personal.ctrace"));
        assertFalse(result.matchesExpected());
        assertEquals("personal", Files.readString(changed));
        assertEquals("keep", Files.readString(extra));
        assertFalse(Files.exists(missing));
    }

    @Test void manifestIsPersistedOutsideReferenceAndRepeatedOpenIsStable() throws Exception {
        Path cache = temp.toRealPath().resolve("v26");
        var library = new BuiltInLibrary(cache);
        var pack = library.packs().getFirst();
        Path folder = library.open(pack);
        var expected = library.expectedManifest(pack);
        byte[] snapshot = expected.encode();
        Path metadata = cache.resolve(".codetrace-metadata");
        try (var files = Files.list(metadata)) {
            Path stored = files.filter(p -> p.getFileName().toString().endsWith(".manifest"))
                    .findFirst().orElseThrow();
            assertArrayEquals(snapshot, Files.readAllBytes(stored));
        }
        Path personal = Files.writeString(folder.resolve("personal.ctrace"), "keep");
        assertEquals(folder, library.open(pack));
        assertEquals("keep", Files.readString(personal));
        assertTrue(library.inspect(pack).unexpected().contains("personal.ctrace"));
        assertFalse(Files.exists(folder.resolve(".codetrace-metadata")));
    }

    @Test void concurrentMaterializationSharesOneReferenceWithoutReplacement() throws Exception {
        Path cache = temp.toRealPath().resolve("v26");
        var first = new BuiltInLibrary(cache);
        var second = new BuiltInLibrary(cache);
        var pack = first.packs().getFirst();
        try (var executor = java.util.concurrent.Executors.newFixedThreadPool(2)) {
            var a = executor.submit(() -> first.open(pack));
            var b = executor.submit(() -> second.open(pack));
            assertEquals(a.get(60, java.util.concurrent.TimeUnit.SECONDS),
                    b.get(60, java.util.concurrent.TimeUnit.SECONDS));
        }
        assertTrue(first.inspect(pack).matchesExpected());
    }

    @Test void cleanCopyKeepsModifiedOriginalAndExistingPersonalFiles() throws Exception {
        Path cache = temp.toRealPath().resolve("v26");
        Path destination = Files.createDirectory(temp.resolve("personal"));
        var library = new BuiltInLibrary(cache);
        var pack = library.packs().getFirst();
        Path original = library.open(pack);
        Path modified = original.resolve(library.entries(pack).getFirst());
        Files.writeString(modified, "modified personal content");
        Path existing = Files.writeString(destination.resolve("personal.ctrace"), "keep");
        assertThrows(BuiltInLibrary.LibraryConflictException.class, () -> library.open(pack));
        Path copy = library.exportCleanCopy(pack, destination);
        assertEquals(destination, copy.getParent());
        assertTrue(library.expectedManifest(pack).inspect(copy).matchesExpected());
        assertEquals("modified personal content", Files.readString(modified));
        assertEquals("keep", Files.readString(existing));
        assertFalse(Files.exists(copy.resolve(".codetrace-metadata")));
        assertNotEquals(copy, library.exportCleanCopy(pack, destination));
        assertThrows(java.io.IOException.class,
                () -> library.exportCleanCopy(pack, original));
    }

    @Test void versionNamesNeverGrantDeletionAuthority() throws Exception {
        Path root = temp.toRealPath();
        Files.createDirectory(root.resolve("v26"));
        Files.createDirectory(root.resolve("v40"));
        Files.createDirectory(root.resolve("custom"));
        var versions = LibraryVersionInventory.inspect(root).stream().collect(
                java.util.stream.Collectors.toMap(LibraryVersionInventory.Version::name,
                        LibraryVersionInventory.Version::classification));
        assertEquals(LibraryVersionInventory.Classification.CURRENT, versions.get("v26"));
        assertEquals(LibraryVersionInventory.Classification.HISTORICAL_UNVERIFIED, versions.get("v40"));
        assertEquals(LibraryVersionInventory.Classification.UNKNOWN, versions.get("custom"));
        assertTrue(Files.isDirectory(root.resolve("v40")));
    }
}
