package labs.records;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import labs.support.PreviewCapture;

public final class RecordsApp extends Application {
    // TableView organiza objetos en filas y columnas.
    private final TableView<Product> table = new TableView<>();
    private final TextField name = new TextField();
    private final TextField stock = new TextField();
    private final Label status = new Label("Ready");

    // JavaFX invoca start en el hilo de aplicación; Stage representa la ventana.
    @Override
    public void start(Stage stage) {
        // TableColumn define una columna y su tipo de valor.
        var names = new TableColumn<Product, String>("Name");
        // CellValueFactory transforma una fila en un valor observable para la celda.
        names.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().name()));
        var quantities = new TableColumn<Product, Integer>("Stock");
        quantities.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().stock()));
        table.getColumns().add(names);
        table.getColumns().add(quantities);
        names.setPrefWidth(450);
        quantities.setPrefWidth(180);
        table.getItems().addAll(new Product("Keyboard", 8), new Product("Monitor", 3),
                new Product("Mouse", 16));
        // El listener recibe el nuevo valor de la selección.
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
            if (selected != null) {
                name.setText(selected.name());
                stock.setText(Integer.toString(selected.stock()));
            }
        });
        name.setPromptText("Product");
        stock.setPromptText("Stock");
        Button add = new Button("Add");
        // El manejador de acción responde a la interacción con un control.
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
        // La barra inferior ocupa el ancho disponible del BorderPane.
        status.setMaxWidth(Double.MAX_VALUE);
        // BorderPane distribuye sus nodos entre centro, arriba, derecha, abajo e izquierda.
        var root = new BorderPane(table, new ToolBar(name, stock, add, edit, delete), null, status, null);
        // Scene contiene el grafo de nodos y establece el tamaño inicial.
        var scene = new Scene(root, 850, 500);
        // Carga una hoja CSS de JavaFX desde los recursos del proyecto.
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Record Manager — in memory");
        // Asocia la escena con la ventana.
        stage.setScene(scene);
        table.getSelectionModel().selectFirst();
        // show hace visible el Stage.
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
        // launch inicia el runtime JavaFX y su ciclo de vida.
        launch(args);
    }
}
