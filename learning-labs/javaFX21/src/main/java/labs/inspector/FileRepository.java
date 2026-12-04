package labs.inspector;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Lists a single directory without changing its contents. */
public final class FileRepository {
    public List<FileInfo> list(Path folder) throws IOException {
        List<FileInfo> result = new ArrayList<>();

        try (var paths = Files.list(folder)) {
            for (Path path : paths.sorted().limit(500).toList()) {
                if (Files.isSymbolicLink(path)) continue;
                boolean directory = Files.isDirectory(path);
                long size = directory ? 0 : Files.size(path);
                result.add(new FileInfo(path, size, directory));
            }
        }

        return result;
    }
}
