package labs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import labs.inspector.FileRepository;
import labs.workspace.WorkspaceModel;
import labs.monitor.SampleGenerator;
import labs.records.Product;
import labs.settings.AppSettings;

import static org.junit.jupiter.api.Assertions.*;

class ArchetypeTest {
    @TempDir Path folder;

    @Test
    void repositoryReadsFile() throws Exception {
        Files.writeString(folder.resolve("a.txt"), "abc");
        var rows = new FileRepository().list(folder);
        assertEquals(1, rows.size());
        assertEquals(3, rows.getFirst().bytes());
    }

    @Test
    void documents() {
        assertEquals(3, new WorkspaceModel().examples().size());
    }

    @Test
    void boundedSignal() {
        for (int i = 0; i < 100; i++) {
            double value = new SampleGenerator().at(i).utilization();
            assertTrue(value >= 0 && value <= 100);
        }
    }

    @Test
    void invalidStockIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Product("Keyboard", -1));
        assertThrows(IllegalArgumentException.class, () -> new Product("", 1));
        assertEquals(8, new Product("Keyboard", 8).stock());
    }

    @Test
    void settingsAreAValue() {
        var settings = new AppSettings("Classic", true, 12);
        assertEquals("Classic", settings.theme());
        assertEquals(12, settings.fontSize());
        assertTrue(settings.showStatus());
    }
}
