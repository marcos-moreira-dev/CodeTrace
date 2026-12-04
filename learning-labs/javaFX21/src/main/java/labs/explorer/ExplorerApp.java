package labs.explorer;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import labs.support.PreviewCapture;
import java.nio.file.*;

public final class ExplorerApp extends Application {
    private final ListView<FileEntry> entries = new ListView<>();
    private final TextField address = new TextField();
    private final Label status = new Label("Ready");
    private Path current;

    @Override
    public void start(Stage stage) {
        Button up = new Button("Up");
        up.setOnAction(event -> {
            if (current != null && current.getParent() != null) showFolder(current.getParent());
        });
        Button browse = new Button("Browse...");
        browse.setOnAction(event -> {
            var folder = new DirectoryChooser().showDialog(stage);
            if (folder != null) showFolder(folder.toPath());
        });
        address.setEditable(false);
        entries.setOnMouseClicked(event -> {
            FileEntry selected = entries.getSelectionModel().getSelectedItem();
            if (event.getClickCount() == 2 && selected != null && selected.folder()) {
                showFolder(selected.path());
            }
        });
        status.getStyleClass().add("status");
        var root = new BorderPane(entries, new VBox(new ToolBar(up, browse), address), null, status, null);
        var scene = new Scene(root, 850, 500);
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("File Explorer");
        stage.setScene(scene);
        showFolder(Path.of("demo-files"));
        stage.show();
        PreviewCapture.afterShow(stage, "03-explorer");
    }

    // Small local-folder demonstration: no recursive scan and no file modification.
    private void showFolder(Path folder) {
        try (var stream = Files.list(folder)) {
            var result = stream.sorted().limit(100)
                    .map(path -> new FileEntry(path, Files.isDirectory(path)))
                    .toList();
            entries.getItems().setAll(result);
            current = folder.normalize();
            address.setText(current.toString());
            status.setText(result.size() + " entries (maximum 100)");
        } catch (Exception ex) {
            status.setText("Cannot open this folder");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
