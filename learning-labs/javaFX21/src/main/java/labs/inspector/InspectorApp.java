package labs.inspector;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import labs.support.PreviewCapture;
import java.nio.file.Path;
import java.util.List;

public final class InspectorApp extends Application {
    private final FileRepository repository = new FileRepository();
    private final TreeView<FileInfo> tree = new TreeView<>();
    private final Label details = new Label("Select an item");
    private final Label status = new Label("Ready");
    private long revision;

    @Override
    public void start(Stage stage) {
        Button open = new Button("Open folder");
        open.setOnAction(event -> {
            var folder = new DirectoryChooser().showDialog(stage);
            if (folder != null) load(folder.toPath());
        });
        tree.setCellFactory(view -> new TreeCell<>() {
            @Override
            protected void updateItem(FileInfo file, boolean empty) {
                super.updateItem(file, empty);
                setText(empty || file == null ? null : (file.path().getFileName() == null ? file.path().toString() : file.path().getFileName().toString()));
            }
        });
        tree.getSelectionModel().selectedItemProperty().addListener((obs, before, selected) -> {
            if (selected == null) return;
            FileInfo file = selected.getValue();
            details.setText("Name: " + file.path().getFileName()
                    + "\nType: " + (file.directory() ? "Folder" : "File")
                    + "\nSize: " + file.bytes() + " bytes");
        });
        var properties = new VBox(12, new Label("Properties"), details);
        properties.setStyle("-fx-padding: 16;");
        var split = new SplitPane(tree, properties);
        split.setDividerPositions(0.40);
        status.getStyleClass().add("status");
        var root = new BorderPane(split, new ToolBar(open), null, status, null);
        var scene = new Scene(root, 850, 500);
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("File Inspector");
        stage.setScene(scene);
        stage.show();
        load(Path.of("demo-files"));
        PreviewCapture.afterShow(stage, "01-inspector");
    }

    private void load(Path folder) {
        long request = ++revision;
        status.setText("Reading...");
        // Directory I/O can be slow: do it away from the UI thread.
        Task<List<FileInfo>> task = new Task<>() {
            @Override
            protected List<FileInfo> call() throws Exception {
                return repository.list(folder);
            }
        };
        task.setOnSucceeded(event -> {
            if (request != revision) return;
            var parent = new TreeItem<>(new FileInfo(folder, 0, true));
            for (FileInfo file : task.getValue()) {
                parent.getChildren().add(new TreeItem<>(file));
            }
            parent.setExpanded(true);
            tree.setRoot(parent);
            if (!parent.getChildren().isEmpty()) {
                tree.getSelectionModel().select(parent.getChildren().getFirst());
            }
            status.setText(task.getValue().size() + " entries (maximum 500)");
        });
        task.setOnFailed(event -> {
            if (request == revision) status.setText("Cannot read this folder");
        });
        Thread.ofVirtual().start(task);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
