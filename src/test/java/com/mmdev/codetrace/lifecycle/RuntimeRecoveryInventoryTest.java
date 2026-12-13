package com.mmdev.codetrace.lifecycle;

import static org.junit.jupiter.api.Assertions.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class RuntimeRecoveryInventoryTest {
    @TempDir Path temp;

    private static String token(String text) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(text.getBytes(StandardCharsets.UTF_8));
    }
    private static String header() {
        return "CODETRACE_RUNTIME_V1 " + UUID.randomUUID() + " "
                + ProcessHandle.current().pid() + " " + token("unknown") + "\n";
    }

    @Test void journalRejectsTruncationEscapeAndUnregisteredRelease() {
        String name = token("cue.wav");
        String create = "CREATE " + name + " " + token("time") + " " + token("key") + "\n";
        var parsed = RuntimeRecoveryInventory.parse(header() + create);
        assertTrue(parsed.active().containsKey("cue.wav"));
        assertThrows(IllegalArgumentException.class,
                () -> RuntimeRecoveryInventory.parse(header() + create.stripTrailing()));
        assertThrows(IllegalArgumentException.class,
                () -> RuntimeRecoveryInventory.parse(header() + "RELEASE " + name + "\n"));
        assertThrows(IllegalArgumentException.class,
                () -> RuntimeRecoveryInventory.parse(header() + create + "CLOSE\n"));
        assertThrows(IllegalArgumentException.class,
                () -> RuntimeRecoveryInventory.parse(header() + "CREATE " + token("../personal")
                        + " " + token("time") + " " + token("key") + "\n"));
        assertTrue(RuntimeRecoveryInventory.parse(header() + create
                + "RELEASE " + name + "\nCLOSE\n").closed());
    }

    @Test void liveScopeAndUnknownHistoricalDirectoryArePreserved() throws Exception {
        var scope = new RuntimeTempFiles(temp);
        Path file = scope.create("cue-", ".wav");
        Path unknown = Files.createDirectory(temp.resolve("codetrace-runtime-unknown"));
        Path sentinel = Files.writeString(unknown.resolve("personal.ctrace"), "keep");
        try {
            var report = RuntimeRecoveryInventory.inspect(temp);
            assertEquals(2, report.scopes().size());
            var rows = report.scopes().stream().collect(java.util.stream.Collectors.toMap(
                    RuntimeRecoveryInventory.Scope::name, RuntimeRecoveryInventory.Scope::status));
            var live = rows.get(file.getParent().getFileName().toString());
            assertTrue(live == RuntimeRecoveryInventory.Status.ACTIVE_OR_LOCKED
                    || live == RuntimeRecoveryInventory.Status.UNVERIFIED);
            assertEquals(RuntimeRecoveryInventory.Status.UNVERIFIED,
                    rows.get("codetrace-runtime-unknown"));
            assertTrue(Files.exists(file));
            assertEquals("keep", Files.readString(sentinel));
        } finally {
            scope.release(file);
            assertTrue(scope.closeIfEmpty());
        }
    }

    @Test void externalIntentSurvivesBeforePidAndPreventsClose() throws Exception {
        var scope = new RuntimeTempFiles(temp);
        Path file = scope.create("cue-", ".wav");
        UUID consumer = scope.beginExternalConsumer();
        scope.release(file);
        assertFalse(scope.closeIfEmpty());
        scope.endExternalConsumer(consumer);
        assertTrue(scope.closeIfEmpty());

        String pending = header() + "EXTERNAL_BEGIN " + consumer + "\n";
        assertEquals(0L, RuntimeRecoveryInventory.parse(pending).external().get(consumer));
        assertThrows(IllegalArgumentException.class,
                () -> RuntimeRecoveryInventory.parse(pending + "CLOSE\n"));
        assertTrue(RuntimeRecoveryInventory.parse(pending + "EXTERNAL_END "
                + consumer + "\nCLOSE\n").closed());
    }

    @Test void actualAbruptJvmExitReleasesLockButDoesNotAuthorizeDeletion() throws Exception {
        Path base = temp.toRealPath();
        Path marker = base.resolve("ready.txt");
        String executable = Path.of(System.getProperty("java.home"), "bin",
                System.getProperty("os.name").toLowerCase(java.util.Locale.ROOT).contains("win")
                        ? "java.exe" : "java").toString();
        String cp = Path.of(CrashFixture.class.getProtectionDomain().getCodeSource().getLocation().toURI())
                + java.io.File.pathSeparator
                + Path.of(RuntimeTempFiles.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        Process child = new ProcessBuilder(executable, "-cp", cp,
                CrashFixture.class.getName(), base.toString(), marker.toString())
                .redirectOutput(ProcessBuilder.Redirect.DISCARD)
                .redirectError(ProcessBuilder.Redirect.DISCARD).start();
        try {
            long deadline = System.nanoTime() + java.util.concurrent.TimeUnit.SECONDS.toNanos(20);
            while (!Files.exists(marker) && child.isAlive() && System.nanoTime() < deadline)
                Thread.sleep(25);
            assertTrue(Files.exists(marker), "Child JVM must publish its fixture");
            assertTrue(child.waitFor(20, java.util.concurrent.TimeUnit.SECONDS));
            assertEquals(17, child.exitValue());
            // The process-exit notification may precede kernel handle teardown.
            // Require eventual classification; a permanently locked scope fails.
            long unlockDeadline = System.nanoTime()
                    + java.util.concurrent.TimeUnit.SECONDS.toNanos(10);
            RuntimeRecoveryInventory.Status status;
            do {
                var report = RuntimeRecoveryInventory.inspect(base);
                assertEquals(1, report.scopes().size());
                status = report.scopes().getFirst().status();
                if (status != RuntimeRecoveryInventory.Status.ACTIVE_OR_LOCKED
                        && status != RuntimeRecoveryInventory.Status.OWNER_PROCESS_PRESENT) break;
                Thread.sleep(50);
            } while (System.nanoTime() < unlockDeadline);
            assertEquals(RuntimeRecoveryInventory.Status.EXTERNAL_CONSUMER_UNRESOLVED,
                    status, "The crashed JVM must eventually release its journal lease");
            assertEquals("keep", Files.readString(base.resolve("personal.ctrace")));
        } finally {
            if (child.isAlive()) {
                child.destroyForcibly();
                child.waitFor(5, java.util.concurrent.TimeUnit.SECONDS);
            }
        }
    }

    public static final class CrashFixture {
        public static void main(String[] args) throws Exception {
            Path base = Path.of(args[0]);
            var scope = new RuntimeTempFiles(base);
            Files.writeString(scope.create("fullmedia-", ".mp4"), "partial");
            scope.beginExternalConsumer();
            Files.writeString(base.resolve("personal.ctrace"), "keep");
            Files.writeString(Path.of(args[1]), "ready");
            Runtime.getRuntime().halt(17);
        }
    }

    @Test void cleanupOnlyRemovesClosedEmptyScopesWithStrongIdentity() throws Exception {
        Path base = temp.toRealPath();
        String exe = Path.of(System.getProperty("java.home"), "bin",
                System.getProperty("os.name").toLowerCase(java.util.Locale.ROOT).contains("win")
                        ? "java.exe" : "java").toString();
        Process child = new ProcessBuilder(exe, "-version")
                .redirectOutput(ProcessBuilder.Redirect.DISCARD)
                .redirectError(ProcessBuilder.Redirect.DISCARD).start();
        long pid = child.pid();
        try {
            assertTrue(child.waitFor(20, java.util.concurrent.TimeUnit.SECONDS));
        } finally {
            if (child.isAlive()) child.destroyForcibly();
        }
        String closed = "CODETRACE_RUNTIME_V1 " + UUID.randomUUID() + " " + pid
                + " " + token("unknown") + "\nCLOSE\n";
        Path eligible = Files.createDirectory(base.resolve("codetrace-runtime-closed"));
        Path journal = Files.writeString(eligible.resolve(RuntimeTempFiles.JOURNAL_NAME), closed);
        Path extra = Files.createDirectory(base.resolve("codetrace-runtime-extra"));
        Files.writeString(extra.resolve(RuntimeTempFiles.JOURNAL_NAME), closed);
        Path sentinel = Files.writeString(extra.resolve("personal.ctrace"), "keep");
        Path present = Files.createDirectory(base.resolve("codetrace-runtime-present"));
        Files.writeString(present.resolve(RuntimeTempFiles.JOURNAL_NAME), header() + "CLOSE\n");
        boolean strong = Files.readAttributes(eligible, java.nio.file.attribute.BasicFileAttributes.class).fileKey() != null
                && Files.readAttributes(journal, java.nio.file.attribute.BasicFileAttributes.class).fileKey() != null;
        var result = RuntimeRecoveryInventory.cleanClosedScopes(base,
                java.util.List.of(eligible.getFileName().toString(), extra.getFileName().toString(),
                        present.getFileName().toString()));
        assertEquals(strong ? 1 : 0, result.removed());
        assertEquals(!strong, Files.exists(eligible));
        assertTrue(Files.exists(present));
        assertEquals("keep", Files.readString(sentinel));
        assertThrows(java.io.IOException.class, () ->
                RuntimeRecoveryInventory.cleanClosedScopes(base, java.util.List.of("../personal")));
    }

    @Test void unlockedJournalWithPresentOwnerIsNotAnOrphan() throws Exception {
        Path folder = Files.createDirectory(temp.resolve("codetrace-runtime-present"));
        Path journal = Files.writeString(folder.resolve(RuntimeTempFiles.JOURNAL_NAME), header());
        var report = RuntimeRecoveryInventory.inspect(temp);
        assertEquals(RuntimeRecoveryInventory.Status.OWNER_PROCESS_PRESENT,
                report.scopes().getFirst().status());
        assertTrue(Files.exists(journal));
    }
}
