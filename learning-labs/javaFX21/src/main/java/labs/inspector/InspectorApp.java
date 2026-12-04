package labs.inspector;
import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import java.nio.file.*;
import java.util.*;
/** Thin presentation; filesystem operations run outside JavaFX thread. */
public final class InspectorApp extends Application {
    private final FileRepository repository=new FileRepository();
    private final TreeView<FileInfo> tree=new TreeView<>();
    private final Label details=new Label("Select an item");
    private final Label status=new Label("Ready");
    private long revision;
    @Override public void start(Stage stage) {
        var open=new Button("Open folder");
        open.setOnAction(e-> {
            var chooser=new DirectoryChooser();
            var folder=chooser.showDialog(stage);
            if(folder!=null)load(folder.toPath());
        });
        var menu=new Menu("File");
        var choose=new MenuItem("Open folder");
        choose.setOnAction(e->open.fire());
        menu.getItems().add(choose);
        tree.setCellFactory(v->new TreeCell<>() {
            @Override protected void updateItem(FileInfo f,boolean empty) {
                super.updateItem(f,empty);
                setText(empty||f==null?null:f.path().getFileName()==null?f.path().toString():f.path().getFileName().toString());
            }
        });
        tree.getSelectionModel().selectedItemProperty().addListener((o,a,b)-> {
            if(b!=null) {
                var f=b.getValue();
                details.setText("Path: "+f.path()+"\nKind: "+(f.directory()?"Folder":"File")+"\nBytes: "+f.bytes());
            }
        });
        tree.setOnMouseClicked(e-> {
            var s=tree.getSelectionModel().getSelectedItem();
            if(e.getClickCount()==2&&s!=null&&s.getValue().directory())load(s.getValue().path());
        });
        var info=new VBox(new Label("Properties"),details);
        info.setSpacing(12);
        info.setStyle("-fx-padding:12");
        var split=new SplitPane(tree,info);
        split.setDividerPositions(.42);
        status.getStyleClass().add("status");
        var root=new BorderPane(split,new VBox(new MenuBar(menu),new ToolBar(open)),null,status,null);
        var scene=new Scene(root,850,500);
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("File Inspector");
        stage.setScene(scene);
        stage.show();
    }
    private void load(Path path) {
        long id=++revision;
        status.setText("Reading...");
        var task=new Task<List<FileInfo>>() {
            protected List<FileInfo> call() throws Exception {
                return repository.list(path);
            }
        };
        task.setOnSucceeded(e-> {
            if(id!=revision)return;
            var root=new TreeItem<>(new FileInfo(path,0,true));
            for(var f:task.getValue())root.getChildren().add(new TreeItem<>(f));
            root.setExpanded(true);
            tree.setRoot(root);
            status.setText(task.getValue().size()+" entries (maximum 500)");
        });
        task.setOnFailed(e-> {
            if(id==revision)status.setText("Cannot read: "+task.getException().getMessage());
        });
        Thread.ofVirtual().start(task);
    }
    public static void main(String[] args) {
        launch(args);
    }
}
