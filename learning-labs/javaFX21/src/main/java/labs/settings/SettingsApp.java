package labs.settings;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import labs.support.PreviewCapture;
import java.nio.file.Files;
import java.util.Properties;

public final class SettingsApp extends Application {
    // ComboBox permite elegir un elemento de una lista observable.
    private final ComboBox<String> theme = new ComboBox<>();
    // CheckBox expone selectedProperty como estado booleano observable.
    private final CheckBox showStatus = new CheckBox("Show status bar");
    // Spinner permite seleccionar valores mediante una fábrica de valores.
    private final Spinner<Integer> size = new Spinner<>(10, 24, 12);
    private final Label status = new Label("Ready");

    // JavaFX invoca start en el hilo de aplicación; Stage representa la ventana.
    @Override
    public void start(Stage stage) {
        theme.getItems().addAll("Classic", "Light", "Dark");
        theme.setValue("Classic");
        showStatus.setSelected(true);
        var form = new GridPane();
        form.setHgap(16);
        form.setVgap(18);
        form.setStyle("-fx-padding: 24;");
        form.addRow(0, new Label("Theme"), theme);
        form.addRow(1, new Label("Font size"), size);
        form.add(showStatus, 1, 2);

        Button save = new Button("Save as...");
        // Los eventos de acción permiten aplicar cambios desde los controles.
        save.setOnAction(event -> save(stage));
        Button reset = new Button("Restore defaults");
        reset.setOnAction(event -> {
            theme.setValue("Classic");
            // ValueFactory controla el valor y los incrementos permitidos por Spinner.
            size.getValueFactory().setValue(12);
            showStatus.setSelected(true);
        });
        var tabs = new TabPane(new Tab("Appearance", form),
                new Tab("About", new StackPane(new Label("Technical Settings — JavaFX"))));
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        status.getStyleClass().add("status");
        // La barra inferior ocupa el ancho disponible del BorderPane.
        status.setMaxWidth(Double.MAX_VALUE);
        // BorderPane distribuye sus nodos entre centro, arriba, derecha, abajo e izquierda.
        var root = new BorderPane(tabs, new ToolBar(save, reset), null, status, null);
        // Scene contiene el grafo de nodos y establece el tamaño inicial.
        var scene = new Scene(root, 850, 500);
        // Carga una hoja CSS de JavaFX desde los recursos del proyecto.
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Application Settings");
        // Asocia la escena con la ventana.
        stage.setScene(scene);
        // show hace visible el Stage.
        stage.show();
        PreviewCapture.afterShow(stage, "08-settings");
    }

    private void save(Stage stage) {
        var chooser = new FileChooser();
        chooser.setInitialFileName("settings.properties");
        var file = chooser.showSaveDialog(stage);
        if (file == null) return;
        var settings = new AppSettings(theme.getValue(), showStatus.isSelected(), size.getValue());
        var properties = new Properties();
        properties.setProperty("theme", settings.theme());
        properties.setProperty("showStatus", Boolean.toString(settings.showStatus()));
        properties.setProperty("fontSize", Integer.toString(settings.fontSize()));
        try (var output = Files.newOutputStream(file.toPath())) {
            properties.store(output, "CodeTrace learning example");
            status.setText("Settings saved");
        } catch (Exception ex) {
            status.setText("Cannot save settings");
        }
    }

    public static void main(String[] args) {
        // launch inicia el runtime JavaFX y su ciclo de vida.
        launch(args);
    }
}
