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
    // TreeView muestra una jerarquía de objetos TreeItem.
    private final TreeView<FileInfo> tree = new TreeView<>();
    private final Label details = new Label("Select an item");
    private final Label status = new Label("Ready");
    private long revision;

    // JavaFX invoca start en el hilo de aplicación; Stage representa la ventana.
    @Override
    public void start(Stage stage) {
        Button open = new Button("Open folder");
        // setOnAction registra un manejador del evento de acción del botón.
        open.setOnAction(event -> {
            // DirectoryChooser abre un diálogo modal de selección de carpeta.
            var folder = new DirectoryChooser().showDialog(stage);
            if (folder != null) load(folder.toPath());
        });
        // CellFactory personaliza las celdas reutilizables del control.
        tree.setCellFactory(view -> new TreeCell<>() {
            @Override
            protected void updateItem(FileInfo file, boolean empty) {
                // updateItem sincroniza la celda con su elemento actual; empty indica ausencia.
                super.updateItem(file, empty);
                setText(empty || file == null ? null : (file.path().getFileName() == null ? file.path().toString() : file.path().getFileName().toString()));
            }
        });
        // La propiedad observable notifica cambios de selección mediante un listener.
        tree.getSelectionModel().selectedItemProperty().addListener((obs, before, selected) -> {
            if (selected == null) return;
            FileInfo file = selected.getValue();
            details.setText("Name: " + file.path().getFileName()
                    + "\nType: " + (file.directory() ? "Folder" : "File")
                    + "\nSize: " + file.bytes() + " bytes");
        });
        var properties = new VBox(12, new Label("Properties"), details);
        properties.setStyle("-fx-padding: 16;");
        // SplitPane permite ajustar el espacio de sus paneles con un divisor.
        var split = new SplitPane(tree, properties);
        split.setDividerPositions(0.40);
        status.getStyleClass().add("status");
        // La barra inferior ocupa el ancho disponible del BorderPane.
        status.setMaxWidth(Double.MAX_VALUE);
        // BorderPane distribuye sus nodos entre centro, arriba, derecha, abajo e izquierda.
        var root = new BorderPane(split, new ToolBar(open), null, status, null);
        // Scene contiene el grafo de nodos y establece el tamaño inicial.
        var scene = new Scene(root, 850, 500);
        // Carga una hoja CSS de JavaFX desde los recursos del proyecto.
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("File Inspector");
        // Asocia la escena con la ventana.
        stage.setScene(scene);
        // show hace visible el Stage.
        stage.show();
        load(Path.of("demo-files"));
        PreviewCapture.afterShow(stage, "01-inspector");
    }

    private void load(Path folder) {
        long request = ++revision;
        status.setText("Reading...");
        // Directory I/O can be slow: do it away from the UI thread.
        // Task ejecuta call en un hilo de trabajo, fuera del hilo de interfaz.
        Task<List<FileInfo>> task = new Task<>() {
            @Override
            protected List<FileInfo> call() throws Exception {
                return repository.list(folder);
            }
        };
        // Los manejadores de estado de Task se ejecutan en el hilo JavaFX.
        task.setOnSucceeded(event -> {
            if (request != revision) return;
            // TreeItem contiene el valor y los hijos de un nodo del árbol.
            var parent = new TreeItem<>(new FileInfo(folder, 0, true));
            for (FileInfo file : task.getValue()) {
                parent.getChildren().add(new TreeItem<>(file));
            }
            parent.setExpanded(true);
            // setRoot cambia la raíz que representa el TreeView.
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
        // launch inicia el runtime JavaFX y su ciclo de vida.
        launch(args);
    }
}
