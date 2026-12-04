package labs.inspector;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
/** Read only; never follows symbolic links. */
public final class FileRepository {
    public List<FileInfo> list(Path folder) throws IOException {
        try(var paths=Files.list(folder)) {
            var result=new ArrayList<FileInfo>();
            for(Path p:paths.sorted().limit(500).toList()) {
                if(Files.isSymbolicLink(p))continue;
                boolean dir=Files.isDirectory(p);
                result.add(new FileInfo(p,dir?0:Files.size(p),dir));
            }
            return List.copyOf(result);
        }
    }
}
