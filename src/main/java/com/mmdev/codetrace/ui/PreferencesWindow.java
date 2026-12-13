package com.mmdev.codetrace.ui;

import com.mmdev.codetrace.app.AppSettings;
import com.mmdev.codetrace.app.EditorAppearance;
import com.mmdev.codetrace.app.FontResources;
import com.mmdev.codetrace.reference.GraphLayoutEngine;
import com.mmdev.codetrace.commands.ProjectCommandStore;
import com.mmdev.codetrace.commands.CommandWarningPreferences;
import com.mmdev.codetrace.commands.ProjectCommandStore.Preset;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import org.kordamp.ikonli.javafx.FontIcon;

/**
 * Desktop Preferences: persistent navigation on the left, functional settings
 * on the right, and conventional Apply/Cancel/OK actions.
  * <p><strong>Engineering rationale.</strong> Settings are edited transactionally: Apply persists without closing, Accept applies and closes, and Cancel abandons uncommitted changes. Shared navigation styles and warning policies belong here so users can restore deliberately suppressed notices.</p>
*/
public final class PreferencesWindow {
    private PreferencesWindow() {
    }

    public static void open(Window owner, AppSettings current,
                            Consumer<AppSettings> onApply,
                            Function<Boolean, Boolean> previewSound) {
        create(owner, current, onApply, previewSound).showAndWait();
    }

    public static void open(Window owner, AppSettings current,
                            Consumer<AppSettings> onApply,
                            Function<Boolean, Boolean> previewSound,
                            Path projectRoot, ProjectCommandStore store,
                            Runnable onCommandsChanged) {
        open(owner, current, onApply, previewSound, null,
                projectRoot, store, onCommandsChanged);
    }

    public static void open(Window owner, AppSettings current,
                            Consumer<AppSettings> onApply,
                            Function<Boolean, Boolean> previewSound, BooleanSupplier previewCompletion,
                            Path projectRoot, ProjectCommandStore store,
                            Runnable onCommandsChanged) {
        create(owner, current, onApply, previewSound, previewCompletion,
                projectRoot, store, onCommandsChanged).showAndWait();
    }

    /** Open Preferences directly at the relevant project-command category. */
    public static void openCommands(Window owner, AppSettings current,
                                    Consumer<AppSettings> onApply,
                                    Function<Boolean, Boolean> previewSound,
                                    Path projectRoot, ProjectCommandStore store,
                                    Runnable onCommandsChanged) {
        openCommands(owner, current, onApply, previewSound, null,
                projectRoot, store, onCommandsChanged);
    }

    public static void openCommands(Window owner, AppSettings current,
                                    Consumer<AppSettings> onApply,
                                    Function<Boolean, Boolean> previewSound, BooleanSupplier previewCompletion,
                                    Path projectRoot, ProjectCommandStore store,
                                    Runnable onCommandsChanged) {
        Stage dialog = create(owner, current, onApply, previewSound, previewCompletion,
                projectRoot, store, onCommandsChanged);
        @SuppressWarnings("unchecked")
        ListView<String> navigation = (ListView<String>)
                dialog.getScene().getRoot().lookup(".prefs-navigation");
        if (navigation != null) {
            navigation.getSelectionModel().select("Comandos");
        }
        dialog.showAndWait();
    }

    /** Allows GUI smoke tests to inspect the scene before opening the modal. */
    public static Stage create(Window owner, AppSettings current,
                               Consumer<AppSettings> onApply,
                               Function<Boolean, Boolean> previewSound) {
        return create(owner, current, onApply, previewSound,
                null, null, () -> {});
    }

    public static Stage create(Window owner, AppSettings current,
                               Consumer<AppSettings> onApply,
                               Function<Boolean, Boolean> previewSound,
                               Path projectRoot, ProjectCommandStore store,
                               Runnable onCommandsChanged) {
        return create(owner, current, onApply, previewSound, null,
                projectRoot, store, onCommandsChanged);
    }

    public static Stage create(Window owner, AppSettings current,
                               Consumer<AppSettings> onApply,
                               Function<Boolean, Boolean> previewSound, BooleanSupplier previewCompletion,
                               Path projectRoot, ProjectCommandStore store,
                               Runnable onCommandsChanged) {
        Stage dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.setTitle("Preferencias — CodeTrace");
        WindowBranding.apply(dialog);
        dialog.setMinWidth(700);
        dialog.setMinHeight(500);

        BorderPane root = new BorderPane();
        root.getStyleClass().add("prefs-root");
        Label heading = new Label("Preferencias");
        heading.getStyleClass().add("prefs-window-heading");
        HBox header = new HBox(heading);
        header.getStyleClass().add("prefs-header");
        header.setAlignment(Pos.CENTER_LEFT);
        root.setTop(header);

        ListView<String> navigation = new ListView<>(
                FXCollections.observableArrayList("Editor", "Ventana", "Grafo", "Sonido", "Avisos", "Comandos"));
        navigation.getStyleClass().add("prefs-navigation");
        navigation.setPrefWidth(168);
        navigation.setMinWidth(168);
        navigation.setMaxWidth(168);
        navigation.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    FontIcon icon = new FontIcon(switch (item) {
                        case "Editor" -> "fth-type";
                        case "Ventana" -> "fth-layout";
                        case "Grafo" -> "fth-share-2";
                        case "Sonido" -> "fth-volume-2";
                        case "Avisos" -> "fth-alert-triangle";
                        default -> "fth-terminal";
                    });
                    icon.setIconSize(16);
                    // Icon color is owned by stylesheet selection/hover states.
                    setGraphic(icon);
                }
            }
        });

        ComboBox<String> families = new ComboBox<>(
                FXCollections.observableArrayList(Font.getFamilies()));
        families.getStyleClass().add("prefs-font-choice");
        families.setMaxWidth(Double.MAX_VALUE);
        families.setCellFactory(list -> new FontFamilyCell());
        families.setButtonCell(new FontFamilyCell());
        families.setValue(current.fontFamily());
        if (families.getValue() == null
                || !families.getItems().contains(families.getValue())) {
            families.setValue("Consolas");
        }

        Slider size = new Slider(10, 36, current.fontSize());
        size.setMajorTickUnit(1);
        size.setMinorTickCount(0);
        size.setBlockIncrement(1);
        size.setSnapToTicks(true);
        size.setMinWidth(120);
        HBox.setHgrow(size, Priority.ALWAYS);
        Label sizeValue = new Label(current.fontSize() + " pt");
        sizeValue.getStyleClass().add("prefs-size-value");
        sizeValue.setMinWidth(44);

        // Opacity is a continuous visual preference, so use a horizontal
        // Slider rather than a numeric Spinner. The value stays readable.
        Slider opacity = new Slider(20, 100, current.templateOpacity());
        opacity.getStyleClass().add("prefs-opacity-slider");
        opacity.setSnapToTicks(true);
        opacity.setMajorTickUnit(5);
        opacity.setMinorTickCount(4);
        opacity.setBlockIncrement(1);
        opacity.setMinWidth(130);
        HBox.setHgrow(opacity, Priority.ALWAYS);
        opacity.setTooltip(new Tooltip(
                "Opacidad de la plantilla pendiente; los aciertos y errores permanecen nítidos."));
        Label opacityValue = new Label(current.templateOpacity() + " %");
        opacityValue.setMinWidth(48);
        opacityValue.getStyleClass().add("prefs-size-value");
        HBox opacityRow = new HBox(10, opacity, opacityValue);
        opacityRow.setAlignment(Pos.CENTER_LEFT);

        Slider commentOpacity = new Slider(0, 100, current.editorAppearance().commentOpacityPercent());
        commentOpacity.getStyleClass().add("prefs-opacity-slider");
        commentOpacity.setMajorTickUnit(5);
        commentOpacity.setMinorTickCount(4);
        commentOpacity.setBlockIncrement(1);
        commentOpacity.setSnapToTicks(true);
        commentOpacity.setMinWidth(130);
        HBox.setHgrow(commentOpacity, Priority.ALWAYS);
        commentOpacity.setTooltip(new Tooltip(
                "Respecto a la opacidad de la plantilla. 0 % oculta comentarios pendientes u omitidos sin cambiar la práctica."));
        Label commentOpacityValue = new Label(current.editorAppearance().commentOpacityPercent() + " %");
        commentOpacityValue.setMinWidth(48);
        commentOpacityValue.getStyleClass().add("prefs-size-value");
        HBox commentOpacityRow = new HBox(10, commentOpacity, commentOpacityValue);
        commentOpacityRow.setAlignment(Pos.CENTER_LEFT);

        Label preview = new Label("public class Main {\n    int valor = 21;\n}");
        Label commentPreview = new Label("// Comentario de ejemplo");
        VBox previewBox = new VBox(3, preview, commentPreview);
        previewBox.getStyleClass().add("prefs-code-preview");
        previewBox.setMaxWidth(Double.MAX_VALUE);
        preview.setWrapText(false);
        preview.setMaxWidth(Double.MAX_VALUE);
        preview.setMinHeight(Region.USE_PREF_SIZE);
        Runnable updatePreview = () -> {
            String family = families.getValue() == null ? "Consolas" : families.getValue();
            int points = (int) Math.round(size.getValue());
            preview.setFont(Font.font(family, points));
            commentPreview.setFont(Font.font(family, points));
            int percentage = (int) Math.round(opacity.getValue());
            preview.setOpacity(percentage / 100.0);
            int relative = (int) Math.round(commentOpacity.getValue());
            commentPreview.setOpacity(percentage * relative / 10000.0);
            commentOpacityValue.setText(relative + " %");
            opacityValue.setText(percentage + " %");
            sizeValue.setText(points + " pt");
        };
        size.valueProperty().addListener((obs, previous, value) -> updatePreview.run());
        families.valueProperty().addListener((obs, previous, value) -> updatePreview.run());
        opacity.valueProperty().addListener((obs, previous, value) -> updatePreview.run());
        commentOpacity.valueProperty().addListener((obs, previous, value) -> updatePreview.run());
        updatePreview.run();

        CheckBox turbo = AppControls.checkBox("Omitir automáticamente símbolos y puntuación");
        turbo.setSelected(current.turboMode());

        Button recommendedFont = new Button("Usar IBM Plex Mono");
        recommendedFont.setTooltip(new Tooltip(
                "Fuente recomendada de CodeTrace. No instala nada en Windows."));
        recommendedFont.setDisable(!FontResources.bundledCodeAvailable());
        recommendedFont.setOnAction(event ->
                families.setValue(FontResources.codeFamily()));
        var appearance = current.editorAppearance();
        ComboBox<EditorAppearance.Theme> theme = new ComboBox<>(
                FXCollections.observableArrayList(EditorAppearance.Theme.values()));
        theme.setValue(appearance.theme());
        theme.setMaxWidth(Double.MAX_VALUE);
        Runnable updatePreviewTheme = () -> {
            var palette = theme.getValue();
            if (palette == null) return;
            SyntaxPalette.applyThemeClass(previewBox, palette);
            preview.setTextFill(SyntaxPalette.plain(palette));
            commentPreview.setTextFill(SyntaxPalette.color(
                    com.mmdev.codetrace.languages.LanguageSupport.Kind.COMMENT, palette));
        };
        updatePreviewTheme.run();
        theme.valueProperty().addListener((obs, old, next) -> updatePreviewTheme.run());
        CheckBox delimiters = AppControls.checkBox("Resaltar delimitadores");
        delimiters.setSelected(appearance.delimiters());
        ComboBox<EditorAppearance.Mode> delimiterMode = new ComboBox<>(
                FXCollections.observableArrayList(EditorAppearance.Mode.values()));
        delimiterMode.setValue(appearance.mode());
        delimiterMode.setMaxWidth(Double.MAX_VALUE);
        delimiterMode.disableProperty().bind(delimiters.selectedProperty().not());
        ComboBox<EditorAppearance.Accent> accent = new ComboBox<>(
                FXCollections.observableArrayList(EditorAppearance.Accent.values()));
        accent.setValue(appearance.accent());
        accent.setMaxWidth(Double.MAX_VALUE);
        accent.disableProperty().bind(delimiters.selectedProperty().not());
        VBox editorPanel = section("Editor");
        editorPanel.getChildren().addAll(
                field("Fuente de código", families),
                recommendedFont,
                field("Tamaño de letra", new HBox(10, size, sizeValue)),
                field("Opacidad de la plantilla", opacityRow),
                field("Opacidad relativa de comentarios", commentOpacityRow),
                groupHeading("Práctica"), turbo,
                field("Paleta del código", theme), delimiters,
                field("Comportamiento", delimiterMode), field("Color del resaltado", accent),
                groupHeading("Vista previa"), previewBox);

        CheckBox explorer = AppControls.checkBox("Mostrar explorador de proyectos");
        explorer.setSelected(current.showExplorer());
        VBox windowPanel = section("Ventana");
        windowPanel.getChildren().addAll(groupHeading("Paneles"), explorer);

        // Layout is an application preference, not permanent map toolbar clutter.
        ExclusiveChoiceBar<GraphLayoutEngine.Mode> graphLayout =
                new ExclusiveChoiceBar<>(
                        List.of(
                                new ExclusiveChoiceBar.Choice<>(GraphLayoutEngine.Mode.ORGANIZED,
                                        "Organizado", "Agrupa archivos conectados y evita etiquetas superpuestas"),
                                new ExclusiveChoiceBar.Choice<>(GraphLayoutEngine.Mode.GRID,
                                        "Cuadrícula", "Distribución simple en filas y columnas")),
                        current.graphLayoutMode(), mode -> {});
        graphLayout.getStyleClass().add("prefs-graph-layout");
        graphLayout.setMaxWidth(javafx.scene.layout.Region.USE_PREF_SIZE);
        Label graphExplanation = new Label(
                "Organizado distribuye los archivos según sus dependencias. "
                + "La opción no modifica los imports ni los archivos originales. "
                + "Puedes arrastrar nodos y guardar su posición en la sesión.");
        graphExplanation.setWrapText(true);
        graphExplanation.getStyleClass().add("prefs-feedback");
        VBox graphPanel = section("Mapa de dependencias");
        graphPanel.getChildren().addAll(
                groupHeading("Distribución inicial"), graphLayout,
                graphExplanation);

        CheckBox sounds = AppControls.checkBox("Reproducir sonido de acierto");
        sounds.getStyleClass().add("prefs-correct-sound");
        sounds.setSelected(current.correctTypingSound());
        CheckBox errorSound = AppControls.checkBox("Reproducir sonido de error");
        errorSound.getStyleClass().add("prefs-error-sound");
        errorSound.setSelected(current.errorTypingSound());
        CheckBox completionSound = AppControls.checkBox(
                "Reproducir sonido al terminar un archivo");
        completionSound.setSelected(current.completionSound());
        CheckBox completionDialog = AppControls.checkBox(
                "Mostrar felicitación y estadísticas al terminar un archivo");
        completionDialog.setSelected(current.completionDialog());
        completionDialog.setTooltip(new javafx.scene.control.Tooltip(
                "Muestra aciertos, tiempo y velocidad media al finalizar "
                + "un ejercicio de mecanografía; no afecta a los multimedia."));
        Button sampleCorrect = new Button("Probar acierto");
        Button sampleError = new Button("Probar error");
        Button sampleCompletion = new Button("Probar finalización");
        sampleCompletion.getStyleClass().add("prefs-completion-sample");
        sampleCompletion.setDisable(previewCompletion == null);
        Label sampleStatus = new Label();
        sampleStatus.getStyleClass().add("prefs-feedback");
        sampleStatus.setWrapText(true);
        sampleStatus.setMinHeight(24);
        sampleStatus.setMaxWidth(Double.MAX_VALUE);
        sampleCorrect.setOnAction(event -> sampleStatus.setText(
                previewSound.apply(true) ? "Reproducción solicitada."
                        : "No se pudo reproducir el sonido."));
        sampleError.setOnAction(event -> sampleStatus.setText(
                previewSound.apply(false) ? "Reproducción solicitada."
                        : "No se pudo reproducir el sonido."));
        sampleCompletion.setOnAction(event -> sampleStatus.setText(
                previewCompletion != null && previewCompletion.getAsBoolean()
                        ? "Reproducción solicitada." : "No se pudo reproducir el sonido."));
        HBox previews = new HBox(9, sampleCorrect, sampleError);
        HBox completionPreview = new HBox(9, sampleCompletion);
        VBox soundPanel = section("Sonido");
        soundPanel.getChildren().addAll(
                groupHeading("Mecanografía"), sounds, errorSound,
                groupHeading("Finalización de archivos"), completionSound,
                completionDialog,
                groupHeading("Escuchar muestras"), previews, completionPreview, sampleStatus);

        CommandSettingsPane commandEditor = null;
        javafx.scene.Node commandsPage;
        if (projectRoot != null && store != null) {
            try {
                commandEditor = new CommandSettingsPane(store.load(projectRoot));
                commandsPage = commandEditor;
            } catch (IOException badConfiguration) {
                Label notice = new Label("No se pudieron abrir los comandos guardados: "
                        + badConfiguration.getMessage());
                notice.setWrapText(true);
                commandsPage = new VBox(notice);
                commandsPage.getStyleClass().add("prefs-section");
            }
        } else {
            Label notice = new Label(
                    "Abre una carpeta de referencia para configurar sus comandos.");
            notice.setWrapText(true);
            commandsPage = new VBox(notice);
            commandsPage.getStyleClass().add("prefs-section");
        }

        // One persistent choice controls both the warning dialog opt-out
        // and restoration here; no redundant second "restore" action.
        CheckBox realFilesWarning = AppControls.checkBox(
                "Confirmar antes de ejecutar comandos sobre archivos reales");
        realFilesWarning.getStyleClass().add("prefs-real-file-warning");
        realFilesWarning.setSelected(CommandWarningPreferences.mustConfirm());
        realFilesWarning.setTooltip(new Tooltip(
                "Se desactiva al marcar No volver a mostrar en el aviso. "
                + "Vuelve a activarla aquí con Aplicar o Aceptar."));
        Label safetyNote = new Label(
                "Los comandos se ejecutan sobre archivos del proyecto original, "
                + "no sobre la reconstrucción virtual. Si marcas «No volver a mostrar "
                + "esta advertencia» en el diálogo, esta casilla se desactiva. "
                + "Puedes reactivarla aquí cuando quieras; guarda con Aplicar o Aceptar.");
        safetyNote.setWrapText(true);
        safetyNote.getStyleClass().add("prefs-feedback");
        CheckBox readOnlyNotice = AppControls.checkBox(
                "Mostrar aviso al abrir archivos solo de consulta");
        readOnlyNotice.getStyleClass().add("read-only-consultation-notice");
        readOnlyNotice.setSelected(current.readOnlyNotice());
        readOnlyNotice.setTooltip(new Tooltip(
                "Cuando está desactivado, los archivos de solo lectura se abren "
                + "directamente sin interrumpir con una ventana informativa."));
        VBox noticesPanel = section("Avisos");
        noticesPanel.getChildren().addAll(
                groupHeading("Confirmaciones de seguridad"),
                realFilesWarning, safetyNote,
                groupHeading("Avisos informativos"), readOnlyNotice);
        final javafx.scene.Node stableCommandsPage = commandsPage;

        javafx.scene.control.ScrollPane editorScroll = new javafx.scene.control.ScrollPane(editorPanel);
        editorScroll.setFitToWidth(true);
        editorScroll.setHbarPolicy(javafx.scene.control.ScrollPane.ScrollBarPolicy.NEVER);
        editorScroll.setStyle("-fx-background-color: transparent;");
        BorderPane sectionContent = new BorderPane();
        sectionContent.getStyleClass().add("prefs-content");
        sectionContent.setCenter(editorScroll);
        navigation.getSelectionModel().selectedItemProperty().addListener(
                (obs, previous, selected) -> sectionContent.setCenter(
                        "Ventana".equals(selected) ? windowPanel
                                : "Grafo".equals(selected) ? graphPanel
                                : "Sonido".equals(selected) ? soundPanel
                                : "Avisos".equals(selected) ? noticesPanel
                                : "Comandos".equals(selected) ? stableCommandsPage : editorScroll));
        navigation.getSelectionModel().selectFirst();
        root.setLeft(navigation);
        root.setCenter(sectionContent);

        final CommandSettingsPane editableCommands = commandEditor;
        java.util.function.BooleanSupplier apply = () -> {
            if (editableCommands != null) {
                if (!editableCommands.commitDraft()) return false;
                try {
                    store.save(projectRoot, editableCommands.profiles());
                    onCommandsChanged.run();
                } catch (IOException error) {
                    ProductDialogs.error(dialog, "Comandos del proyecto",
                            "No se pudieron guardar: " + error.getMessage());
                    return false;
                }
            }
            CommandWarningPreferences.setMustConfirm(realFilesWarning.isSelected());
            onApply.accept(new AppSettings(
                    families.getValue() == null ? current.fontFamily() : families.getValue(),
                    (int) Math.round(size.getValue()),
                    explorer.isSelected(), current.keyboardLayout(), sounds.isSelected(),
                    (int) Math.round(opacity.getValue()), turbo.isSelected(),
                    completionSound.isSelected(), completionDialog.isSelected(),
                    readOnlyNotice.isSelected(), graphLayout.selected(),
                    new EditorAppearance(theme.getValue(), delimiters.isSelected(),
                            delimiterMode.getValue(), accent.getValue(),
                            (int) Math.round(commentOpacity.getValue())), errorSound.isSelected()));
            return true;
        };
        Button accept = new Button("Aceptar");
        accept.setDefaultButton(true);
        accept.setOnAction(event -> {
            if (apply.getAsBoolean()) dialog.close();
        });
        Button cancel = new Button("Cancelar");
        cancel.setCancelButton(true);
        cancel.setOnAction(event -> dialog.close());
        Button applyButton = new Button("Aplicar");
        applyButton.setOnAction(event -> apply.getAsBoolean());
        HBox buttons = new HBox(9, accept, cancel, applyButton);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        buttons.getStyleClass().add("prefs-actions");
        root.setBottom(buttons);

        Scene scene = new Scene(root, 830, 600);
        scene.getStylesheets().add(PreferencesWindow.class
                .getResource("/css/codetrace.css").toExternalForm());
        dialog.setScene(scene);
        return dialog;
    }

    /**
     * A single list-cell component for the opened catalogue and selected value.
     * The sample uses the actual installed family instead of an approximation.
     */
    private static final class FontFamilyCell extends ListCell<String> {
        @Override
        protected void updateItem(String family, boolean empty) {
            super.updateItem(family, empty);
            setText(null);
            if (empty || family == null) {
                setGraphic(null);
                return;
            }
            Label name = new Label(family);
            name.setMinWidth(160);
            name.setMaxWidth(160);
            name.getStyleClass().add("font-family-name");
            Label sample = new Label(family);
            sample.setFont(Font.font(family, 14));
            sample.setMaxWidth(170);
            sample.setTooltip(new Tooltip(family));
            sample.getStyleClass().add("font-family-preview");
            HBox row = new HBox(9, name, sample);
            row.setAlignment(Pos.CENTER_LEFT);
            setGraphic(row);
        }
    }

    private static VBox section(String title) {
        Label heading = new Label(title);
        heading.getStyleClass().add("prefs-section-heading");
        VBox panel = new VBox(16, heading);
        panel.getStyleClass().add("prefs-section");
        panel.setFillWidth(true);
        return panel;
    }

    private static Label groupHeading(String title) {
        Label heading = new Label(title);
        heading.getStyleClass().add("prefs-group-heading");
        return heading;
    }

    private static VBox field(String title, javafx.scene.Node control) {
        Label name = new Label(title);
        name.getStyleClass().add("prefs-field-label");
        VBox wrapper = new VBox(7, name, control);
        wrapper.setFillWidth(true);
        return wrapper;
    }
}
