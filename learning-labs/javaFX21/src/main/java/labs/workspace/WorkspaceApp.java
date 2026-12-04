package labs.workspace;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import labs.support.PreviewCapture;

public final class WorkspaceApp extends Application {
    private final WorkspaceModel model = new WorkspaceModel();
    private final TabPane tabs = new TabPane();
    private final Label status = new Label("Ready");

    @Override
    public void start(Stage stage) {
        ListView<Document> sidebar = new ListView<>();
        sidebar.getItems().addAll(model.examples());
        sidebar.setCellFactory(view -> new ListCell<>() {
            @Override
            protected void updateItem(Document document, boolean empty) {
                super.updateItem(document, empty);
                setText(empty || document == null ? null : document.title());
            }
        });

        Button open = new Button("Open");
        open.setOnAction(event -> {
            Document selected = sidebar.getSelectionModel().getSelectedItem();
            if (selected != null) open(selected);
        });
        sidebar.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) open.fire();
        });

        MenuItem closeAll = new MenuItem("Close all");
        closeAll.setOnAction(event -> tabs.getTabs().clear());
        Menu file = new Menu("File", null, closeAll);
        var toolbar = new ToolBar(open);
        var side = new VBox(new Label("Documents"), sidebar);
        VBox.setVgrow(sidebar, Priority.ALWAYS);
        var split = new SplitPane(side, tabs);
        split.setDividerPositions(0.25);
        status.getStyleClass().add("status");
        tabs.getSelectionModel().selectedItemProperty().addListener((obs, old, tab) ->
                status.setText(tab == null ? "Ready" : tab.getText()));

        var root = new BorderPane(split, new VBox(new MenuBar(file), toolbar), null, status, null);
        var scene = new Scene(root, 900, 530);
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Technical Workspace");
        stage.setScene(scene);
        sidebar.getSelectionModel().selectFirst();
        open.fire();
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
        TextArea editor = new TextArea(document.content());
        editor.setEditable(false);
        Tab tab = new Tab(document.title(), editor);
        tabs.getTabs().add(tab);
        tabs.getSelectionModel().select(tab);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
