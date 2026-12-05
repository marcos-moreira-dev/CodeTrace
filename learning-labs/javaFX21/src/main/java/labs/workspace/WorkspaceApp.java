package labs.workspace;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import labs.support.PreviewCapture;

public final class WorkspaceApp extends Application {
    private final WorkspaceModel model = new WorkspaceModel();
    // TabPane mantiene una colección observable de pestañas.
    private final TabPane tabs = new TabPane();
    private final Label status = new Label("Ready");

    // JavaFX invoca start en el hilo de aplicación; Stage representa la ventana.
    @Override
    public void start(Stage stage) {
        ListView<Document> sidebar = new ListView<>();
        // ListView utiliza una lista observable para actualizar su contenido.
        sidebar.getItems().addAll(model.examples());
        // ListCell define cómo se presenta cada elemento de la lista.
        sidebar.setCellFactory(view -> new ListCell<>() {
            @Override
            protected void updateItem(Document document, boolean empty) {
                // updateItem debe actualizar también las celdas vacías porque se reutilizan.
                super.updateItem(document, empty);
                setText(empty || document == null ? null : document.title());
            }
        });

        Button open = new Button("Open");
        // El evento ActionEvent se recibe en el hilo JavaFX.
        open.setOnAction(event -> {
            Document selected = sidebar.getSelectionModel().getSelectedItem();
            if (selected != null) open(selected);
        });
        // Un manejador de MouseEvent permite distinguir clics simples y dobles.
        sidebar.setOnMouseClicked(event -> {
            // fire dispara programáticamente la acción del botón.
            if (event.getClickCount() == 2) open.fire();
        });

        MenuItem closeAll = new MenuItem("Close all");
        closeAll.setOnAction(event -> tabs.getTabs().clear());
        Menu file = new Menu("File", null, closeAll);
        var toolbar = new ToolBar(open);
        var side = new VBox(new Label("Documents"), sidebar);
        // La restricción Vgrow permite que el hijo ocupe el espacio vertical sobrante.
        VBox.setVgrow(sidebar, Priority.ALWAYS);
        // SplitPane ofrece paneles redimensionables.
        var split = new SplitPane(side, tabs);
        split.setDividerPositions(0.25);
        status.getStyleClass().add("status");
        // La barra inferior ocupa el ancho disponible del BorderPane.
        status.setMaxWidth(Double.MAX_VALUE);
        // selectedItemProperty notifica cuándo cambia la pestaña activa.
        tabs.getSelectionModel().selectedItemProperty().addListener((obs, old, tab) ->
                status.setText(tab == null ? "Ready" : tab.getText()));

        // BorderPane distribuye sus nodos entre centro, arriba, derecha, abajo e izquierda.
        var root = new BorderPane(split, new VBox(new MenuBar(file), toolbar), null, status, null);
        // Scene contiene el grafo de nodos y establece el tamaño inicial.
        var scene = new Scene(root, 900, 530);
        // Carga una hoja CSS de JavaFX desde los recursos del proyecto.
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Technical Workspace");
        // Asocia la escena con la ventana.
        stage.setScene(scene);
        sidebar.getSelectionModel().selectFirst();
        open.fire();
        // show hace visible el Stage.
        stage.show();
        PreviewCapture.afterShow(stage, "02-workspace");
    }

    private void open(Document document) {
        for (Tab tab : tabs.getTabs()) {
            if (tab.getText().equals(document.title())) {
                tabs.getSelectionModel().select(tab);
                return;
            }
        }
        // TextArea presenta texto multilínea; editable controla si puede modificarse.
        TextArea editor = new TextArea(document.content());
        editor.setEditable(false);
        // Tab asocia un título con un nodo de contenido.
        Tab tab = new Tab(document.title(), editor);
        // Modificar la lista observable de pestañas actualiza el TabPane.
        tabs.getTabs().add(tab);
        tabs.getSelectionModel().select(tab);
    }

    public static void main(String[] args) {
        // launch inicia el runtime JavaFX y su ciclo de vida.
        launch(args);
    }
}
