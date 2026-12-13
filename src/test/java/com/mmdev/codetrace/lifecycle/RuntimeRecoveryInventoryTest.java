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

    @Test void unlockedJournalWithPresentOwnerIsNotAnOrphan() throws Exception {
        Path folder = Files.createDirectory(temp.resolve("codetrace-runtime-present"));
        Path journal = Files.writeString(folder.resolve(RuntimeTempFiles.JOURNAL_NAME), header());
        var report = RuntimeRecoveryInventory.inspect(temp);
        assertEquals(RuntimeRecoveryInventory.Status.OWNER_PROCESS_PRESENT,
                report.scopes().getFirst().status());
        assertTrue(Files.exists(journal));
    }
}
