package labs.workspace;

import java.util.List;

public final class WorkspaceModel {
    public List<Document> examples() {
        return List.of(
                new Document("Welcome.txt", "Technical workspace\nSelect a document."),
                new Document("Notes.txt", "A sidebar selects documents.\nTabs represent open views."),
                new Document("Settings.txt", "Theme = Classic")
        );
    }
}
