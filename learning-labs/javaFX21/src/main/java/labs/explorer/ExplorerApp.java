package labs.explorer;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import labs.support.PreviewCapture;
import java.nio.file.*;

public final class ExplorerApp extends Application {
    // ListView presenta elementos de una lista observable.
    private final ListView<FileEntry> entries = new ListView<>();
    private final TextField address = new TextField();
    private final Label status = new Label("Ready");
    private Path current;

    // JavaFX invoca start en el hilo de aplicación; Stage representa la ventana.
    @Override
    public void start(Stage stage) {
        Button up = new Button("Up");
        // setOnAction conecta un control con su manejador de acción.
        up.setOnAction(event -> {
            if (current != null && current.getParent() != null) showFolder(current.getParent());
        });
        Button browse = new Button("Browse...");
        browse.setOnAction(event -> {
            // DirectoryChooser permite seleccionar una carpeta mediante un diálogo nativo.
            var folder = new DirectoryChooser().showDialog(stage);
            if (folder != null) showFolder(folder.toPath());
        });
        address.setEditable(false);
        // MouseEvent informa el número de clics y el origen del evento.
        entries.setOnMouseClicked(event -> {
            // SelectionModel administra la selección actual del control.
            FileEntry selected = entries.getSelectionModel().getSelectedItem();
            if (event.getClickCount() == 2 && selected != null && selected.folder()) {
                showFolder(selected.path());
            }
        });
        status.getStyleClass().add("status");
        // La barra inferior ocupa el ancho disponible del BorderPane.
        status.setMaxWidth(Double.MAX_VALUE);
        // BorderPane distribuye sus nodos entre centro, arriba, derecha, abajo e izquierda.
        var root = new BorderPane(entries, new VBox(new ToolBar(up, browse), address), null, status, null);
        // Scene contiene el grafo de nodos y establece el tamaño inicial.
        var scene = new Scene(root, 850, 500);
        // Carga una hoja CSS de JavaFX desde los recursos del proyecto.
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("File Explorer");
        // Asocia la escena con la ventana.
        stage.setScene(scene);
        showFolder(Path.of("demo-files"));
        // show hace visible el Stage.
        stage.show();
        PreviewCapture.afterShow(stage, "03-explorer");
    }

    // Small local-folder demonstration: no recursive scan and no file modification.
    private void showFolder(Path folder) {
        try (var stream = Files.list(folder)) {
            var result = stream.sorted().limit(100)
                    .map(path -> new FileEntry(path, Files.isDirectory(path)))
                    .toList();
            // setAll reemplaza el contenido de la lista observable y notifica al control.
            entries.getItems().setAll(result);
            current = folder.normalize();
            address.setText(current.toString());
            status.setText(result.size() + " entries (maximum 100)");
        } catch (Exception ex) {
            status.setText("Cannot open this folder");
        }
    }

    public static void main(String[] args) {
        // launch inicia el runtime JavaFX y su ciclo de vida.
        launch(args);
    }
}
