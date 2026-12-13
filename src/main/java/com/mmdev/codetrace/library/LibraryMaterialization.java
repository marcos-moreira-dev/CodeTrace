package com.mmdev.codetrace.library;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;

/** Cooperative materialization lock and no-replacement publication.
 * Metadata is outside the exercise tree, and never grants deletion authority.
 */
final class LibraryMaterialization {
    private LibraryMaterialization() {}
    @FunctionalInterface interface Work<T> { T run(Path metadata) throws IOException; }

    // Avoid OverlappingFileLockException for multiple instances in one JVM.
    static synchronized <T> T withLock(Path versionRoot, Work<T> work) throws IOException {
        ensureDirectories(versionRoot);
        Path metadata = versionRoot.resolve(".codetrace-metadata");
        ensureDirectories(metadata);
        Path lockPath = metadata.resolve("materialize.lock");
        try {
            Files.createFile(lockPath);
        } catch (FileAlreadyExistsException existing) {
            // Persistent coordination file; never truncate or delete it.
        }
        if (LibraryContentManifest.pathStatus(lockPath, false)
                != LibraryContentManifest.Status.MATCH)
            throw new IOException("Unsafe library lock: " + lockPath);
        try (var channel = FileChannel.open(lockPath, StandardOpenOption.WRITE,
                LinkOption.NOFOLLOW_LINKS);
             var lock = channel.lock()) {
            return work.run(metadata);
        }
    }

    static void ensureDirectories(Path path) throws IOException {
        Path absolute = path.toAbsolutePath().normalize();
        Path current = absolute.getRoot();
        for (Path part : absolute) {
            current = current.resolve(part);
            var status = LibraryContentManifest.pathStatus(current, true);
            if (status == LibraryContentManifest.Status.MISSING) {
                try { Files.createDirectory(current); }
                catch (FileAlreadyExistsException concurrent) { /* revalidate */ }
            }
            if (LibraryContentManifest.pathStatus(current, true)
                    != LibraryContentManifest.Status.MATCH)
                throw new IOException("Unsafe library directory: " + current);
        }
    }

    static void persistExpected(Path metadata, LibraryContentManifest manifest) throws IOException {
        byte[] bytes = manifest.encode();
        String digest = LibraryContentManifest.Entry.of(bytes).sha256();
        Path destination = metadata.resolve(manifest.pack() + "-" + digest + ".manifest");
        var status = LibraryContentManifest.pathStatus(destination, false);
        if (status == LibraryContentManifest.Status.MISSING) publishNew(destination, bytes);
        else if (status != LibraryContentManifest.Status.MATCH
                || !Arrays.equals(bytes, Files.readAllBytes(destination)))
            throw new IOException("Expected manifest conflict; existing metadata preserved");
    }

    static void publishNew(Path destination, byte[] bytes) throws IOException {
        if (LibraryContentManifest.pathStatus(destination.getParent(), true)
                != LibraryContentManifest.Status.MATCH
                || LibraryContentManifest.pathStatus(destination, false)
                != LibraryContentManifest.Status.MISSING)
            throw new IOException("Destination unavailable; no replacement: " + destination);
        Path stage = Files.createTempFile(destination.getParent(), ".codetrace-stage-", ".tmp");
        BasicFileAttributes identity = Files.readAttributes(stage, BasicFileAttributes.class,
                LinkOption.NOFOLLOW_LINKS);
        try {
            try (var channel = FileChannel.open(stage, StandardOpenOption.WRITE,
                    LinkOption.NOFOLLOW_LINKS)) {
                ByteBuffer data = ByteBuffer.wrap(bytes);
                while (data.hasRemaining()) channel.write(data);
                channel.force(true);
            }
            if (LibraryContentManifest.pathStatus(destination.getParent(), true)
                    != LibraryContentManifest.Status.MATCH
                    || LibraryContentManifest.pathStatus(destination, false)
                    != LibraryContentManifest.Status.MISSING)
                throw new IOException("Destination changed; no replacement");
            // No REPLACE_EXISTING or ATOMIC_MOVE: ATOMIC_MOVE has provider-
            // dependent behavior when the target exists. Same-directory move
            // is normally a rename, but full crash atomicity is not claimed.
            Files.move(stage, destination);
        } finally {
            if (LibraryContentManifest.pathStatus(stage, false)
                    == LibraryContentManifest.Status.MATCH) {
                BasicFileAttributes now = Files.readAttributes(stage, BasicFileAttributes.class,
                        LinkOption.NOFOLLOW_LINKS);
                boolean same = identity.fileKey() != null && now.fileKey() != null
                        ? identity.fileKey().equals(now.fileKey())
                        : identity.creationTime().equals(now.creationTime());
                if (same) Files.delete(stage);
            }
        }
    }
}
