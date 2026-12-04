package labs;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.*;
import labs.inspector.*;
import labs.workspace.*;
import labs.monitor.*;
import static org.junit.jupiter.api.Assertions.*;
class ArchetypeTest {
    @TempDir Path dir;
    @Test void repositoryReadsFile()throws Exception {
        Files.writeString(dir.resolve("a.txt"),"abc");
        var rows=new FileRepository().list(dir);
        assertEquals(1,rows.size());
        assertEquals(3,rows.getFirst().bytes());
    }
    @Test void documents() {
        assertEquals(3,new WorkspaceModel().examples().size());
    }
    @Test void boundedSignal() {
        for(int i=0; i<100; i++) {
            double v=new SampleGenerator().at(i).utilization();
            assertTrue(v>=0&&v<=100);
        }
    }
}
