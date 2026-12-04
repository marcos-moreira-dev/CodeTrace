package labs.workspace;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
public final class WorkspaceApp extends Application {
    private final WorkspaceModel model=new WorkspaceModel();
    private final TabPane tabs=new TabPane();
    private final Label status=new Label("Ready");
    @Override public void start(Stage stage) {
        var list=new ListView<Document>();
        list.getItems().addAll(model.examples());
        list.setCellFactory(v->new ListCell<>() {
            @Override protected void updateItem(Document d,boolean empty) {
                super.updateItem(d,empty);
                setText(empty||d==null?null:d.title());
            }
        });
        list.setOnMouseClicked(e-> {
            var d=list.getSelectionModel().getSelectedItem();
            if(d!=null&&e.getClickCount()==2)open(d);
        });
        var open=new Button("Open");
        open.setOnAction(e-> {
            var d=list.getSelectionModel().getSelectedItem();
            if(d!=null)open(d);
        });
        var close=new Button("Close all");
        close.setOnAction(e->tabs.getTabs().clear());
        var file=new Menu("File");
        var closeItem=new MenuItem("Close all");
        closeItem.setOnAction(e->close.fire());
        file.getItems().add(closeItem);
        var side=new VBox(new Label("Documents"),list);
        VBox.setVgrow(list,Priority.ALWAYS);
        var split=new SplitPane(side,tabs);
        split.setDividerPositions(.25);
        status.getStyleClass().add("status");
        tabs.getSelectionModel().selectedItemProperty().addListener((o,a,b)->status.setText(b==null?"Ready":b.getText()));
        var root=new BorderPane(split,new VBox(new MenuBar(file),new ToolBar(open,close)),null,status,null);
        var scene=new Scene(root,900,530);
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Technical Workspace");
        stage.setScene(scene);
        stage.show();
    }
    private void open(Document d) {
        for(var t:tabs.getTabs())if(t.getText().equals(d.title())) {
            tabs.getSelectionModel().select(t);
            return;
        }
        var editor=new TextArea(d.content());
        editor.setEditable(false);
        var tab=new Tab(d.title(),editor);
        tabs.getTabs().add(tab);
        tabs.getSelectionModel().select(tab);
    }
    public static void main(String[] args) {
        launch(args);
    }
}
