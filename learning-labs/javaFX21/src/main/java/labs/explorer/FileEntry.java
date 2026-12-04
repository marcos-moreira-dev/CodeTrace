package labs.explorer;

import java.nio.file.Path;

/** The path is the identity of the displayed entry. */
public record FileEntry(Path path, boolean folder) {
    @Override
    public String toString() {
        return (folder ? "[Folder] " : "") + path.getFileName();
    }
}
