package labs.inspector;
import java.nio.file.Path;
/** Immutable snapshot: identity, size and kind. */
public record FileInfo(Path path, long bytes, boolean directory) {
}
