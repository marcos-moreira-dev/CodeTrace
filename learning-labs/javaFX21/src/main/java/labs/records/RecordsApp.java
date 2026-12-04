package labs.records;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import labs.support.PreviewCapture;

public final class RecordsApp extends Application {
    private final TableView<Product> table = new TableView<>();
    private final TextField name = new TextField();
    private final TextField stock = new TextField();
    private final Label status = new Label("Ready");

    @Override
    public void start(Stage stage) {
        var names = new TableColumn<Product, String>("Name");
        names.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().name()));
        var quantities = new TableColumn<Product, Integer>("Stock");
        quantities.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().stock()));
        table.getColumns().add(names);
        table.getColumns().add(quantities);
        names.setPrefWidth(450);
        quantities.setPrefWidth(180);
        table.getItems().addAll(new Product("Keyboard", 8), new Product("Monitor", 3),
                new Product("Mouse", 16));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
            if (selected != null) {
                name.setText(selected.name());
                stock.setText(Integer.toString(selected.stock()));
            }
        });
        name.setPromptText("Product");
        stock.setPromptText("Stock");
        Button add = new Button("Add");
        add.setOnAction(event -> save(false));
        Button edit = new Button("Update");
        edit.setOnAction(event -> save(true));
        Button delete = new Button("Delete");
        delete.setOnAction(event -> {
            Product selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                table.getItems().remove(selected);
                status.setText("Record deleted");
            }
        });
        status.getStyleClass().add("status");
        var root = new BorderPane(table, new ToolBar(name, stock, add, edit, delete), null, status, null);
        var scene = new Scene(root, 850, 500);
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Record Manager — in memory");
        stage.setScene(scene);
        table.getSelectionModel().selectFirst();
        stage.show();
        PreviewCapture.afterShow(stage, "05-records");
    }

    private void save(boolean update) {
        try {
            Product product = new Product(name.getText(), Integer.parseInt(stock.getText()));
            if (update) {
                int index = table.getSelectionModel().getSelectedIndex();
                if (index < 0) return;
                table.getItems().set(index, product);
            } else {
                table.getItems().add(product);
            }
            status.setText("Record saved in memory");
        } catch (IllegalArgumentException ex) {
            status.setText("Enter a name and a non-negative integer");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
