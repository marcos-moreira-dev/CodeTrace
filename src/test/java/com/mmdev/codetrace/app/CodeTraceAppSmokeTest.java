package com.mmdev.codetrace.app;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.fail;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.TabPane;
import javafx.scene.control.Slider;
import javafx.geometry.Orientation;
import javafx.stage.Window;
import com.mmdev.codetrace.ui.PreferencesWindow;
import com.mmdev.codetrace.ui.ProductDialogs;
import com.mmdev.codetrace.reference.ReferenceTreeIndex;
import com.mmdev.codetrace.commands.ProjectCommandStore;
import javafx.scene.control.ListView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.event.Event;
import com.mmdev.codetrace.ui.TypingEditor;
import com.mmdev.codetrace.workspace.VirtualWorkspace;
import com.mmdev.codetrace.practice.TypingSession;
import com.mmdev.codetrace.ui.EditorZoomControl;
import javafx.scene.control.CustomMenuItem;
import javafx.scene.control.MenuButton;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.SplitPane;
import javafx.scene.control.CheckBox;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.control.Spinner;
import com.mmdev.codetrace.ui.ReferenceTree;
import com.mmdev.codetrace.ui.ReconstructionStateIcons;
import com.mmdev.codetrace.ui.FileTypeIcons;
import com.mmdev.codetrace.ui.AudioSpectrumPane;
import com.mmdev.codetrace.ui.ProjectSearchWindow;
import com.mmdev.codetrace.ui.ReferenceMediaPane;
import com.mmdev.codetrace.practice.ReconstructionStatus;
import com.mmdev.codetrace.practice.PracticeMode;
import javafx.scene.layout.StackPane;
import org.kordamp.ikonli.javafx.FontIcon;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import com.mmdev.codetrace.ui.SymbolPalette;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

/**
 * Run separately under xvfb-run: validates actual JavaFX initialization,
 * stylesheet loading and showing the main window (not just javac).
 */
@EnabledIfSystemProperty(named = "codetrace.guiSmoke", matches = "true")
class CodeTraceAppSmokeTest {
    @Test
    void launchesAndShowsTheMainWindow(@org.junit.jupiter.api.io.TempDir Path fixture) throws Exception {
        CountDownLatch finished = new CountDownLatch(1);
        AtomicReference<Throwable> failure = new AtomicReference<>();
        Platform.startup(() -> {
            Stage stage = new Stage();
            try {
                CodeTraceApp application = new CodeTraceApp();
                application.start(stage);
                assertTrue(stage.isShowing(), "The main window was not shown");
                assertNotNull(stage.getScene());
                stage.getScene().getRoot().applyCss();
                stage.getScene().getRoot().layout();
                // The commercial UI must not expose maintenance scaffolding.
                // Verify actual JavaFX menu instances, not source substrings.
                var menuBar = (javafx.scene.control.MenuBar) stage.getScene().getRoot().lookup(".menu-bar");
                assertNotNull(menuBar);
                assertEquals(java.util.List.of("Archivo", "Práctica", "Ver", "Herramientas", "Ayuda"),
                        menuBar.getMenus().stream().map(javafx.scene.control.Menu::getText).toList());
                var publicActions = java.util.Map.of(
                        "Archivo", java.util.List.of("Abrir referencia...", "Abrir proyecto CodeTrace (.ctrace)...",
                                "Guardar proyecto", "Guardar proyecto como...", "Salir"),
                        "Práctica", java.util.List.of("Omitir dependencias de código", "Modo Turbo · omitir símbolos",
                                "Modalidad del proyecto", "Biblioteca de práctica..."),
                        "Ver", java.util.List.of("Explorador", "Consola", "Modo concentración", "Pantalla completa"),
                        "Herramientas", java.util.List.of("Buscar en archivo...", "Buscar en proyecto...",
                                "Mapa de estructura y dependencias...", "Preferencias..."),
                        "Ayuda", java.util.List.of("Acerca de CodeTrace"));
                for (var menu : menuBar.getMenus()) {
                    assertEquals(publicActions.get(menu.getText()), menu.getItems().stream()
                            .filter(item -> !(item instanceof javafx.scene.control.SeparatorMenuItem))
                            .map(javafx.scene.control.MenuItem::getText).toList(), menu.getText());
                }
                var modesMenu = (javafx.scene.control.Menu) menuBar.getMenus().get(1).getItems().stream()
                        .filter(item -> item instanceof javafx.scene.control.Menu).findFirst().orElseThrow();
                assertEquals(java.util.List.of("Reconstrucción manual", "Transcripción directa"),
                        modesMenu.getItems().stream().map(javafx.scene.control.MenuItem::getText).toList());
                javafx.scene.control.Label statusContext = (javafx.scene.control.Label)
                        stage.getScene().getRoot().lookup(".status-context");
                assertNotNull(statusContext);
                assertTrue(statusContext.getFont().getSize() >= 13.0,
                        "Status text should not remain at its old microcopy size");
                VBox mainProject = (VBox) stage.getScene().getRoot()
                        .lookup(".main-project-section");
                assertNotNull(mainProject);
                assertEquals(javafx.geometry.Insets.EMPTY, mainProject.getPadding(),
                        "Explorer action strip should no longer have an outer inset");
                javafx.scene.control.ToolBar toolbar = (javafx.scene.control.ToolBar)
                        stage.getScene().getRoot().lookup(".tool-bar");
                assertNotNull(toolbar);
                assertEquals(1L, ((VBox) toolbar.getParent()).getChildren().stream()
                        .filter(javafx.scene.control.ToolBar.class::isInstance).count(),
                        "Main actions must share one toolbar row to preserve workspace height");
                assertFalse(toolbar.getItems().stream()
                        .filter(javafx.scene.control.Button.class::isInstance)
                        .map(javafx.scene.control.Button.class::cast)
                        .anyMatch(button -> "Abrir archivo".equals(button.getText())),
                        "The redundant single-file action must not return");
                assertTrue(toolbar.getItems().stream()
                        .filter(javafx.scene.control.Button.class::isInstance)
                        .map(javafx.scene.control.Button.class::cast)
                        .anyMatch(button -> "Abrir proyecto".equals(button.getText())));
                // Verify the compact gallery is present and copies without typing.
                SymbolPalette palette = toolbar.getItems().stream()
                        .filter(SymbolPalette.class::isInstance)
                        .map(SymbolPalette.class::cast).findFirst().orElse(null);
                assertNotNull(palette);
                VBox gallery = (VBox) ((CustomMenuItem) palette.getItems().getFirst())
                        .getContent();
                assertNotNull(gallery.lookup(".mini-keyboard"),
                        "Symbols should include a compact keyboard-layout reference");
                Button firstSymbol = (Button) ((FlowPane) gallery.getChildren().getFirst())
                        .getChildren().getFirst();
                firstSymbol.fire();
                assertEquals("{", Clipboard.getSystemClipboard().getString());

                // Regression: double-clicked reference files must open even
                // before their virtual path has been manually created.
                Path root = Files.createDirectory(fixture.resolve("reference"));
                Path src = Files.createDirectory(root.resolve("src"));
                Path file = src.resolve("Main.java");
                Files.writeString(file, "class Main {}");
                Field referenceField = CodeTraceApp.class.getDeclaredField("reference");
                referenceField.setAccessible(true);
                referenceField.set(application, root);
                Method open = CodeTraceApp.class.getDeclaredMethod(
                        "openForPractice", Path.class);
                open.setAccessible(true);
                open.invoke(application, file);
                Field tabsField = CodeTraceApp.class.getDeclaredField("tabs");
                tabsField.setAccessible(true);
                TabPane tabPane = (TabPane) tabsField.get(application);
                assertEquals(1, tabPane.getTabs().size());
                stage.getScene().getRoot().applyCss();
                stage.getScene().getRoot().layout();
                javafx.scene.control.Label tabCaption = (javafx.scene.control.Label)
                        stage.getScene().getRoot().lookup(".tab-pane .tab .tab-label");
                assertNotNull(tabCaption);
                assertTrue(tabCaption.getFont().getSize() >= 14.0,
                        "Tab titles should remain readable at desktop scale");
                Path imageFile = src.resolve("image.png");
                Files.write(imageFile, java.util.Base64.getDecoder().decode(
                        "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVQIHWP4"
                        + "z8DwHwAFgAI/ScLttAAAAABJRU5ErkJggg=="));
                open.invoke(application, imageFile);
                assertEquals(2, tabPane.getTabs().size());
                assertTrue(tabPane.getSelectionModel().getSelectedItem().getContent()
                        instanceof ReferenceMediaPane);
                ReferenceMediaPane selectedMedia = (ReferenceMediaPane)
                        tabPane.getSelectionModel().getSelectedItem().getContent();
                selectedMedia.setZoomPercent(150);
                assertEquals(150, selectedMedia.getZoomPercent());
                assertNotNull(selectedMedia.lookup(".media-zoom-viewport"));
                assertNotNull(stage.getScene().getRoot().lookup(".media-zoom-control"));
                assertTrue(tabPane.getSelectionModel().getSelectedItem().isClosable());
                // Spectrum rendering does not require an audio device.
                AudioSpectrumPane spectrum = new AudioSpectrumPane();
                spectrum.resize(520, 170);
                spectrum.layout();
                spectrum.accept(new float[] {-38f, -21f, -44f});
                spectrum.clear();
                spectrum.dispose();
                ProjectSearchWindow find = new ProjectSearchWindow(stage,
                        () -> root, () -> "src/Main.java", hit -> {});
                find.show(ProjectSearchWindow.Scope.FILE);
                Field searchStageField = ProjectSearchWindow.class
                        .getDeclaredField("stage");
                searchStageField.setAccessible(true);
                Stage searchStage = (Stage) searchStageField.get(find);
                assertTrue(searchStage.isShowing());
                assertFalse(searchStage.getIcons().isEmpty(),
                        "Find should show the CodeTrace titlebar icon");
                var filterRow = (FlowPane) searchStage.getScene().getRoot()
                        .lookup(".search-filter-options");
                assertNotNull(filterRow);
                assertEquals(4, filterRow.getChildren().size(),
                        "The scope and checkboxes share a responsive row");
                searchStage.close();
                tabPane.getSelectionModel().selectFirst();
                var zoom = stage.getScene().getRoot().lookup(".status-zoom-control");
                assertNotNull(zoom, "The zoom belongs to the status bar");
                assertSame(stage.getScene().getRoot().lookup(".statusbar"),
                        zoom.getParent());
                // Every read-only text format must follow the global font slider.
                com.mmdev.codetrace.ui.ReferenceTextPane xml =
                        new com.mmdev.codetrace.ui.ReferenceTextPane(
                                "<project><version>21</version></project>", "pom.xml");
                xml.setFontSettings("Consolas", 23);
                assertEquals(23, xml.fontSize());
                xml.setFontSettings("Consolas", 13);
                assertEquals(13, xml.fontSize());
                var gutter = com.mmdev.codetrace.ui.CodeLineGutter.number(42, 300, 13);
                assertEquals("42", gutter.getText());
                assertTrue(gutter.getStyleClass().contains("code-line-number"));
                assertEquals(com.mmdev.codetrace.ui.CodeLineGutter.rowHeight(13),
                        gutter.getPrefHeight());
                assertEquals(com.mmdev.codetrace.ui.CodeLineGutter.widthFor(300, 13),
                        gutter.getPrefWidth());
                var disposableTabs = new com.mmdev.codetrace.ui.DocumentTabs(
                        new TabPane(), () -> {});
                javafx.scene.control.Tab sampleTab = new javafx.scene.control.Tab("A");
                disposableTabs.open("src/A.java", sampleTab);
                assertSame(sampleTab, disposableTabs.find("src/A.java"));
                disposableTabs.close(sampleTab);
                assertNull(disposableTabs.find("src/A.java"));
                com.mmdev.codetrace.ui.ReferenceTextPane plain =
                        new com.mmdev.codetrace.ui.ReferenceTextPane("Hello", "notes.txt");
                plain.setFontSettings("Consolas", 24);
                assertEquals(24, plain.fontSize());

                // Graph mode swaps the same zoom control, not an extra slider.
                com.mmdev.codetrace.ui.MediaZoomControl graphZoom =
                        new com.mmdev.codetrace.ui.MediaZoomControl(value -> {});
                graphZoom.setGraphMode(true);
                assertTrue(graphZoom.getStyleClass().contains("graph-zoom-control"));
                graphZoom.setValue(175);
                assertEquals(1, graphZoom.lookupAll(".slider").size());
                var graphModel = new com.mmdev.codetrace.reference.ProjectDependencyGraph.Graph(
                        "src", java.util.List.of("src/Main.java", "src/Util.java"),
                        java.util.List.of(new com.mmdev.codetrace.reference
                                .ProjectDependencyGraph.Edge("src/Main.java",
                                        "src/Util.java", "import")),
                        2, false, "a".repeat(64));
                AtomicReference<com.mmdev.codetrace.reference.GraphLayout> graphChanges =
                        new AtomicReference<>();
                AtomicReference<String> selectedGraphPath = new AtomicReference<>();
                var graphPane = new com.mmdev.codetrace.ui.DependencyGraphPane(
                        graphModel, ignored -> {}, null, graphChanges::set,
                        selectedGraphPath::set);
                assertEquals(com.mmdev.codetrace.reference.GraphLayoutEngine.Mode.ORGANIZED,
                        graphPane.getLayoutMode());
                assertTrue(graphPane.hasUnboundedPan(),
                        "Graph navigation should use a camera, not finite ScrollPane edges");
                assertNull(graphPane.getTop());
                assertNull(graphPane.getBottom());
                graphPane.setLayoutMode(
                        com.mmdev.codetrace.reference.GraphLayoutEngine.Mode.GRID);
                assertEquals(com.mmdev.codetrace.reference.GraphLayoutEngine.Mode.GRID,
                        graphChanges.get().mode());
                graphPane.setLayoutMode(
                        com.mmdev.codetrace.reference.GraphLayoutEngine.Mode.ORGANIZED);
                assertEquals(com.mmdev.codetrace.reference.GraphLayoutEngine.Mode.ORGANIZED,
                        graphChanges.get().mode());
                var previousTab = tabPane.getSelectionModel().getSelectedItem();
                var mapTab = new javafx.scene.control.Tab("Mapa prueba", graphPane);
                tabPane.getTabs().add(mapTab);
                tabPane.getSelectionModel().select(mapTab);
                stage.getScene().getRoot().applyCss();
                stage.getScene().getRoot().layout();
                javafx.scene.layout.Pane graphViewport =
                        (javafx.scene.layout.Pane) graphPane.getCenter();
                javafx.scene.canvas.Canvas graphSurface =
                        (javafx.scene.canvas.Canvas) graphViewport.getChildren().getFirst();
                assertTrue(graphSurface.getWidth() > 300);
                assertEquals(graphViewport.getWidth(), graphSurface.getWidth(), 0.01,
                        "Graph Canvas should only allocate the viewport size");
                graphPane.setZoomPercent(55);
                double oldCameraX = graphPane.getCameraX();
                double oldCameraY = graphPane.getCameraY();
                graphPane.panByPixels(50_000, -30_000);
                assertTrue(Math.abs(graphPane.getCameraX() - oldCameraX) > 80_000,
                        "Pan is not constrained by finite canvas dimensions");
                graphPane.panByPixels(-50_000, 30_000);
                assertEquals(oldCameraX, graphPane.getCameraX(), 0.0001);
                assertEquals(oldCameraY, graphPane.getCameraY(), 0.0001);

                var oldNode = graphChanges.get().positions().get("src/Main.java");
                double x = (oldNode.x() - graphPane.getCameraX()) * 0.55
                        + graphSurface.getWidth() / 2;
                double y = (oldNode.y() - graphPane.getCameraY()) * 0.55
                        + graphSurface.getHeight() / 2;
                graphSurface.getOnMousePressed().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_PRESSED,
                                x, y, 0, 0,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, true, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(graphSurface, x, y)));
                graphSurface.getOnMouseDragged().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_DRAGGED,
                                x + 45, y + 30, 0, 0,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, true, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(graphSurface, x + 45, y + 30)));
                assertEquals(oldCameraX, graphPane.getCameraX(), 0.0001,
                        "Dragging a node must not move the graph camera");
                graphSurface.getOnMouseReleased().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_RELEASED,
                                x + 45, y + 30, 0, 0,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, false, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(graphSurface, x + 45, y + 30)));
                assertTrue(graphChanges.get().positions().get("src/Main.java").x()
                        > oldNode.x(), "The node moves independently from the viewport");
                assertEquals("src/Main.java", graphPane.getSelectedNode());
                assertTrue(graphPane.getSelectedNeighbors().contains("src/Util.java"));
                assertEquals("src/Main.java", selectedGraphPath.get());
                assertNotNull(graphPane.getRight(),
                        "Selecting a folder must expose the right-hand inspector");
                assertEquals(2, graphPane.getRight().lookupAll(".app-navigation-list").size(),
                        "Both inspector lists must reuse shared navigation styling");
                assertNotNull(graphPane.getRight().lookup(".app-panel-close"),
                        "The inspector should offer a visible close action");
                assertEquals(0, graphViewport.lookupAll(".dependency-map-legend-marker").size(),
                        "With only one connection kind, hide the redundant legend");

                // Middle button pans without affecting the selected node.
                double bgX = graphSurface.getWidth() - 20;
                double bgY = graphSurface.getHeight() - 20;
                graphSurface.getOnMousePressed().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_PRESSED,
                                bgX, bgY, 100, 100,
                                javafx.scene.input.MouseButton.MIDDLE, 1,
                                false, false, false, false, false, true, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(graphSurface, bgX, bgY)));
                assertEquals(javafx.scene.Cursor.CLOSED_HAND, graphSurface.getCursor());
                graphSurface.getOnMouseDragged().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_DRAGGED,
                                bgX + 90, bgY + 30, 190, 130,
                                javafx.scene.input.MouseButton.MIDDLE, 1,
                                false, false, false, false, false, true, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(graphSurface, bgX, bgY)));
                assertTrue(graphPane.getCameraX() < oldCameraX);
                graphSurface.getOnMouseReleased().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_RELEASED,
                                bgX + 90, bgY + 30, 190, 130,
                                javafx.scene.input.MouseButton.MIDDLE, 1,
                                false, false, false, false, false, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(graphSurface, bgX, bgY)));
                assertEquals(javafx.scene.Cursor.OPEN_HAND, graphSurface.getCursor());
                graphPane.clearSelection();
                assertNull(graphPane.getSelectedNode());
                assertNull(graphPane.getRight(),
                        "Closing the inspector must leave the canvas unobstructed");
                assertTrue(graphPane.getSelectedNeighbors().isEmpty());
                assertNull(selectedGraphPath.get());
                tabPane.getTabs().remove(mapTab);
                tabPane.getSelectionModel().select(previousTab);

                // The 180-folder limit can show an ancestor without its
                // descendants. That ancestor is an incomplete branch, not
                // evidence of an empty real directory.
                var cappedModel = new com.mmdev.codetrace.reference.ProjectDependencyGraph.Graph(
                        "src", java.util.List.of("src", "src/test"),
                        java.util.List.of(), 200, true, "f".repeat(64),
                        java.util.Map.of("src", java.util.List.of("src/Main.java")),
                        java.util.List.of(new com.mmdev.codetrace.reference
                                .ProjectDependencyGraph.FolderLink("src", "src/test")),
                        java.util.Map.of(),
                        java.util.Map.of("src/test",
                                java.util.List.of("src/test/java", "src/test/resources")));
                var cappedPane = new com.mmdev.codetrace.ui.DependencyGraphPane(
                        cappedModel, ignored -> {});
                assertTrue(cappedPane.hasHiddenDescendants("src/test"),
                        "A truncated fileless visible leaf must be marked incomplete");
                assertFalse(cappedPane.hasHiddenDescendants("src"),
                        "Visible descendants mean this parent isn't a truncated leaf");
                assertEquals(2, cappedModel.hiddenSubfolders("src/test").size(),
                        "The omitted children are real paths, not guessed numbers");
                // A partial scan elsewhere must never mark an unrelated true
                // leaf as having missing children.
                assertFalse(cappedPane.hasHiddenDescendants("src/Main.java"));

                // The same graph can reveal every recognized source file as
                // a read-only leaf without changing saved directory positions.
                var fileModel = new com.mmdev.codetrace.reference.ProjectDependencyGraph.Graph(
                        "src", java.util.List.of("src", "src/demo"),
                        java.util.List.of(), 3, false, "c".repeat(64),
                        java.util.Map.of("src", java.util.List.of(
                                        "src/Main.java", "src/Second.java"),
                                "src/demo", java.util.List.of("src/demo/Helper.py")),
                        java.util.List.of(new com.mmdev.codetrace.reference
                                .ProjectDependencyGraph.FolderLink("src", "src/demo")),
                        java.util.Map.of());
                AtomicReference<String> openedSource = new AtomicReference<>();
                AtomicReference<com.mmdev.codetrace.reference.GraphLayout> fileLayoutSaved =
                        new AtomicReference<>();
                var filePane = new com.mmdev.codetrace.ui.DependencyGraphPane(
                        fileModel, openedSource::set, null, fileLayoutSaved::set,
                        ignored -> {});
                var fileTab = new javafx.scene.control.Tab("Mapa con archivos", filePane);
                tabPane.getTabs().add(fileTab);
                tabPane.getSelectionModel().select(fileTab);
                stage.getScene().getRoot().applyCss();
                stage.getScene().getRoot().layout();
                assertFalse(filePane.isShowingCodeFiles());
                assertEquals(0, filePane.visibleCodeFileCount());
                assertEquals(3, filePane.availableCodeFileCount());
                assertEquals(0, filePane.getCenter()
                        .lookupAll(".dependency-map-legend-marker").size());
                // No matching text must not enable hidden code leaves.
                var initialSearch = (javafx.scene.control.TextField)
                        filePane.getCenter().lookup(".dependency-map-search");
                assertNotNull(initialSearch);
                initialSearch.setText("not-a-source");
                assertFalse(filePane.isShowingCodeFiles());
                assertTrue(filePane.getSearchMatches().isEmpty());
                // A real match reveals file leaves without opening any source.
                initialSearch.setText("main");
                assertTrue(filePane.isShowingCodeFiles());
                assertEquals(java.util.Set.of("src/Main.java"), filePane.getSearchMatches());
                assertNull(openedSource.get());
                initialSearch.clear();
                assertTrue(filePane.getSearchMatches().isEmpty());
                assertTrue(filePane.isShowingCodeFiles());
                assertEquals(3, filePane.visibleCodeFileCount());
                assertEquals(3, filePane.fileNodePositions().size());
                assertEquals(2, filePane.fileIslandBounds().size(),
                        "Each folder with code owns its own non-overlapping island");
                assertFalse(filePane.fileIslandBounds().get("src").overlaps(
                        filePane.fileIslandBounds().get("src/demo"), 10));
                assertEquals(2, filePane.getCenter()
                        .lookupAll(".dependency-map-legend-marker").size(),
                        "Hierarchy and file membership require two legend symbols");
                assertNull(fileLayoutSaved.get(),
                        "Showing files must not rewrite the saved folder layout");
                var leaf = filePane.fileNodePositions().get("src/Main.java");
                var leafSurface = (javafx.scene.canvas.Canvas)
                        ((javafx.scene.layout.Pane) filePane.getCenter())
                                .getChildren().getFirst();
                double leafScale = filePane.getZoomPercent() / 100.0;
                double leafX = leafSurface.getWidth() / 2
                        + (leaf.x() - filePane.getCameraX()) * leafScale;
                double leafY = leafSurface.getHeight() / 2
                        + (leaf.y() - filePane.getCameraY()) * leafScale;
                leafSurface.getOnMouseClicked().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                                leafX, leafY, 0, 0, javafx.scene.input.MouseButton.PRIMARY, 2,
                                false, false, false, false, true, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(leafSurface, leafX, leafY)));
                assertEquals("src/Main.java", openedSource.get(),
                        "Double-clicking a file opens the existing reference tab");
                assertEquals("src", filePane.getSelectedNode());

                // Inspector selection must be exclusive and reflected on the
                // canvas: stale highlights of an earlier file are forbidden.
                @SuppressWarnings("unchecked")
                var sourceInspector = (javafx.scene.control.ListView<String>)
                        filePane.getRight().lookupAll(".app-navigation-list").stream()
                            .filter(node -> node instanceof javafx.scene.control.ListView<?> list
                                    && list.getItems().contains("src/Second.java"))
                            .findFirst().orElseThrow();
                assertEquals(javafx.scene.control.SelectionMode.SINGLE,
                        sourceInspector.getSelectionModel().getSelectionMode());
                sourceInspector.getSelectionModel().select("src/Second.java");
                assertEquals("src/Second.java", filePane.getSelectedFile());
                assertEquals(1, sourceInspector.getSelectionModel().getSelectedItems().size());
                sourceInspector.getSelectionModel().select("src/Main.java");
                assertEquals("src/Main.java", filePane.getSelectedFile());
                assertEquals(1, sourceInspector.getSelectionModel().getSelectedItems().size());
                assertEquals("src/Main.java",
                        sourceInspector.getSelectionModel().getSelectedItem());

                // Search is separate from selectedFile: multiple orange matches
                // may coexist with the one purple manually selected file.
                var graphSearch = (javafx.scene.control.TextField)
                        filePane.getCenter().lookup(".dependency-map-search");
                assertNotNull(graphSearch);
                var beforeSearchPositions = filePane.fileNodePositions();
                int beforeSearchZoom = filePane.getZoomPercent();
                double beforeSearchX = filePane.getCameraX();
                graphSearch.setText(".JAVA");
                assertEquals(java.util.Set.of("src/Main.java", "src/Second.java"),
                        filePane.getSearchMatches());
                assertEquals("src/Main.java", filePane.getSelectedFile());
                graphSearch.setText("helper");
                assertEquals(java.util.Set.of("src/demo/Helper.py"),
                        filePane.getSearchMatches());
                graphSearch.setText("no-such-file");
                assertTrue(filePane.getSearchMatches().isEmpty());
                graphSearch.clear();
                assertTrue(filePane.getSearchMatches().isEmpty());
                assertEquals(beforeSearchPositions, filePane.fileNodePositions());
                assertEquals(beforeSearchZoom, filePane.getZoomPercent());
                assertEquals(beforeSearchX, filePane.getCameraX(), 0.001);
                assertEquals("src/Main.java", openedSource.get(),
                        "Typing a search must not open another file");

                // The WHOLE container moves: file positions remain rigid
                // relative to one another, even when drag begins on a file.
                stage.getScene().getRoot().layout();
                var oldFilePosition = filePane.fileNodePositions().get("src/Main.java");
                var oldSiblingPosition = filePane.fileNodePositions().get("src/Second.java");
                var oldOtherFile = filePane.fileNodePositions().get("src/demo/Helper.py");
                var oldIsland = filePane.fileIslandBounds().get("src");
                double dragScale = filePane.getZoomPercent() / 100.0;
                double pressFileX = leafSurface.getWidth() / 2
                        + (oldFilePosition.x() - filePane.getCameraX()) * dragScale;
                double pressFileY = leafSurface.getHeight() / 2
                        + (oldFilePosition.y() - filePane.getCameraY()) * dragScale;
                double dropFileY = pressFileY - 900 * dragScale;
                leafSurface.getOnMousePressed().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_PRESSED,
                                pressFileX, pressFileY, 0, 0,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, true, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(
                                        leafSurface, pressFileX, pressFileY)));
                leafSurface.getOnMouseDragged().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_DRAGGED,
                                pressFileX, dropFileY, 0, 0,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, true, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(
                                        leafSurface, pressFileX, dropFileY)));
                leafSurface.getOnMouseReleased().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_RELEASED,
                                pressFileX, dropFileY, 0, 0,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, false, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(
                                        leafSurface, pressFileX, dropFileY)));
                var draggedFile = filePane.fileNodePositions().get("src/Main.java");
                var draggedSibling = filePane.fileNodePositions().get("src/Second.java");
                var draggedIsland = filePane.fileIslandBounds().get("src");
                assertEquals(oldFilePosition.x(), draggedFile.x(), 1.0);
                assertEquals(oldFilePosition.y() - 900, draggedFile.y(), 1.0,
                        "A drag starting on a file moves its whole island");
                assertEquals(oldSiblingPosition.x(), draggedSibling.x(), 1.0);
                assertEquals(oldSiblingPosition.y() - 900, draggedSibling.y(), 1.0,
                        "Every sibling must move the same distance");
                assertEquals(oldIsland.minY() - 900, draggedIsland.minY(), 1.0);
                assertEquals(oldOtherFile,
                        filePane.fileNodePositions().get("src/demo/Helper.py"),
                        "An island drag cannot move another folder's files");
                assertEquals("src", filePane.getSelectedNode());
                assertNull(fileLayoutSaved.get(),
                        "Island movement cannot modify persisted folder coordinates");

                filePane.setShowCodeFiles(false);
                assertFalse(filePane.isShowingCodeFiles());
                assertTrue(filePane.fileNodePositions().isEmpty());
                assertTrue(filePane.fileIslandBounds().isEmpty());
                filePane.setShowCodeFiles(true);
                assertEquals(draggedFile, filePane.fileNodePositions().get("src/Main.java"),
                        "The whole island offset survives toggling in the open map");
                assertEquals(draggedSibling,
                        filePane.fileNodePositions().get("src/Second.java"));
                assertNull(fileLayoutSaved.get(),
                        "Showing or moving file islands must not persist folder changes");

                // Exploration-only checkbox lives beneath the contextual
                // legend and protects files and folders against accidental drag.
                assertNotNull(filePane.getCenter().lookup(".dependency-map-navigation-only"));
                filePane.setNavigationOnly(true);
                assertTrue(filePane.isNavigationOnly());
                var safeFile = filePane.fileNodePositions().get("src/Second.java");
                var savedFilePositions = filePane.fileNodePositions();
                double beforePan = filePane.getCameraX();
                double safeScale = filePane.getZoomPercent() / 100.0;
                double safeX = leafSurface.getWidth() / 2
                        + (safeFile.x() - filePane.getCameraX()) * safeScale;
                double safeY = leafSurface.getHeight() / 2
                        + (safeFile.y() - filePane.getCameraY()) * safeScale;
                leafSurface.getOnMousePressed().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_PRESSED,
                                safeX, safeY, 150, 130,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, true, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(leafSurface, safeX, safeY)));
                leafSurface.getOnMouseDragged().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_DRAGGED,
                                safeX + 75, safeY, 225, 130,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, true, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(leafSurface, safeX + 75, safeY)));
                leafSurface.getOnMouseReleased().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_RELEASED,
                                safeX + 75, safeY, 225, 130,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, false, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(leafSurface, safeX + 75, safeY)));
                assertTrue(Math.abs(beforePan - filePane.getCameraX()) > 0.01,
                        "Navigation mode drags should pan even when starting on a file");
                assertEquals(savedFilePositions, filePane.fileNodePositions(),
                        "Navigation mode must never drag source files");
                assertNull(fileLayoutSaved.get(),
                        "Navigation mode must not persist any layout changes");
                // JavaFX sends a click after a drag, which resets the
                // gesture-suppression flag before the next actual click.
                leafSurface.getOnMouseClicked().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                                safeX + 75, safeY, 225, 130,
                                javafx.scene.input.MouseButton.PRIMARY, 1,
                                false, false, false, false, true, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(
                                        leafSurface, safeX + 75, safeY)));

                // A click still selects a file, but even a double click must
                // not open another tab while navigation-only is enabled.
                safeScale = filePane.getZoomPercent() / 100.0;
                safeX = leafSurface.getWidth() / 2
                        + (safeFile.x() - filePane.getCameraX()) * safeScale;
                safeY = leafSurface.getHeight() / 2
                        + (safeFile.y() - filePane.getCameraY()) * safeScale;
                leafSurface.getOnMouseClicked().handle(
                        new javafx.scene.input.MouseEvent(
                                javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                                safeX, safeY, 0, 0,
                                javafx.scene.input.MouseButton.PRIMARY, 2,
                                false, false, false, false, true, false, false,
                                false, false, false,
                                new javafx.scene.input.PickResult(leafSurface, safeX, safeY)));
                assertEquals("src/Second.java", filePane.getSelectedFile());
                assertEquals("src/Main.java", openedSource.get(),
                        "Navigation-only mode forbids accidental file opening");
                filePane.setNavigationOnly(false);
                assertFalse(filePane.isNavigationOnly());

                // The wheel zooms without Ctrl in both exploration modes.
                for (boolean safeMode : new boolean[] {false, true}) {
                    filePane.setNavigationOnly(safeMode);
                    int previousZoom = filePane.getZoomPercent();
                    javafx.event.Event.fireEvent(filePane.getCenter(),
                            new javafx.scene.input.ScrollEvent(
                                    javafx.scene.input.ScrollEvent.SCROLL,
                                    30, 30, 30, 30,
                                    false, false, false, false,
                                    false, false,
                                    0, 40, 0, 40,
                                    javafx.scene.input.ScrollEvent.HorizontalTextScrollUnits.NONE,
                                    0,
                                    javafx.scene.input.ScrollEvent.VerticalTextScrollUnits.NONE,
                                    0, 0,
                                    new javafx.scene.input.PickResult(
                                            filePane.getCenter(), 30, 30)));
                    assertEquals(previousZoom + 10, filePane.getZoomPercent(),
                            "Wheel zoom must work without Ctrl regardless of checkbox");
                }
                filePane.setNavigationOnly(false);

                tabPane.getTabs().remove(fileTab);
                tabPane.getSelectionModel().select(previousTab);
                Slider fontSlider = (Slider) zoom.lookup(".slider");
                assertNotNull(fontSlider);
                assertEquals(Orientation.HORIZONTAL, fontSlider.getOrientation());
                assertNull(stage.getScene().getRoot().lookup(".sound-toggle"),
                        "Sound control is in Preferences, not the main toolbar");

                AtomicInteger completionPreviews = new AtomicInteger();
                Stage preferences = PreferencesWindow.create(stage, AppSettings.load(),
                        next -> {}, correct -> true, () -> {
                            completionPreviews.incrementAndGet();
                            return true;
                        }, null, null, () -> {});
                preferences.show();
                preferences.getScene().getRoot().applyCss();
                preferences.getScene().getRoot().layout();
                assertNotNull(preferences.getScene().getRoot().lookup(".prefs-navigation"));
                assertFalse(preferences.getIcons().isEmpty(),
                        "Preferences should use the CodeTrace window icon");
                assertNotNull(preferences.getScene().getRoot().lookup(".prefs-content"));
                assertNotNull(preferences.getScene().getRoot().lookup(".prefs-actions"));
                Slider opacitySlider = (Slider) preferences.getScene().getRoot()
                        .lookup(".prefs-opacity-slider");
                assertNotNull(opacitySlider, "Opacity must be a horizontal Slider");
                assertEquals(Orientation.HORIZONTAL, opacitySlider.getOrientation());
                assertEquals(20.0, opacitySlider.getMin());
                assertEquals(100.0, opacitySlider.getMax());
                assertNull(preferences.getScene().getRoot().lookup(".prefs-opacity-spinner"));
                assertNotNull(preferences.getScene().getRoot().lookup(".prefs-font-choice"));
                @SuppressWarnings("unchecked")
                ListView<String> preferencesNavigation = (ListView<String>)
                        preferences.getScene().getRoot().lookup(".prefs-navigation");
                assertTrue(preferencesNavigation.getItems().contains("Grafo"));
                preferencesNavigation.getSelectionModel().select("Grafo");
                preferences.getScene().getRoot().applyCss();
                preferences.getScene().getRoot().layout();
                javafx.scene.Node choices = preferences.getScene().getRoot()
                        .lookup(".prefs-graph-layout");
                assertNotNull(choices, "Graph distribution belongs in Preferences");
                assertTrue(choices instanceof javafx.scene.layout.VBox,
                        "Radio choices must be stacked vertically");
                assertEquals(2, ((javafx.scene.layout.VBox) choices)
                        .getChildren().size());
                // The active navigation category must contrast with the
                // pale sidebar in both text and its associated vector icon.
                javafx.scene.control.ListCell<?> selectedCategory =
                        preferencesNavigation.lookupAll(".list-cell").stream()
                        .filter(node -> node instanceof javafx.scene.control.ListCell<?> cell
                                && "Grafo".equals(cell.getItem()))
                        .map(node -> (javafx.scene.control.ListCell<?>) node)
                        .findFirst().orElseThrow();
                assertEquals(javafx.scene.paint.Color.WHITE,
                        selectedCategory.getTextFill());
                assertTrue(selectedCategory.getGraphic() instanceof FontIcon);
                assertEquals(javafx.scene.paint.Color.WHITE,
                        ((FontIcon) selectedCategory.getGraphic()).getIconColor());
                preferencesNavigation.getSelectionModel().select("Sonido");
                preferences.getScene().getRoot().applyCss();
                preferences.getScene().getRoot().layout();
                CheckBox correctSound = (CheckBox) preferences.getScene().getRoot()
                        .lookup(".prefs-correct-sound");
                CheckBox errorSound = (CheckBox) preferences.getScene().getRoot()
                        .lookup(".prefs-error-sound");
                assertNotNull(correctSound);
                assertNotNull(errorSound);
                correctSound.setSelected(false);
                errorSound.setSelected(true);
                assertFalse(correctSound.isSelected());
                assertTrue(errorSound.isSelected());
                Button completionSample = (Button) preferences.getScene().getRoot()
                        .lookup(".prefs-completion-sample");
                assertNotNull(completionSample);
                completionSample.fire();
                assertEquals(1, completionPreviews.get());
                preferencesNavigation.getSelectionModel().select("Avisos");
                preferences.getScene().getRoot().applyCss();
                preferences.getScene().getRoot().layout();
                assertNotNull(preferences.getScene().getRoot()
                        .lookup(".read-only-consultation-notice"),
                        "The notice can be reenabled in Preferences > Avisos");
                CheckBox realFileWarning = (CheckBox) preferences.getScene().getRoot()
                        .lookup(".prefs-real-file-warning");
                assertNotNull(realFileWarning, "Security warning needs one central setting");
                assertEquals(
                        com.mmdev.codetrace.commands.CommandWarningPreferences.mustConfirm(),
                        realFileWarning.isSelected(),
                        "The dialog opt-out and Preferences must share the same persisted state");
                preferences.close();
                var consultationNotice = ProductDialogs.createConsultationNotice(stage);
                consultationNotice.show();
                CheckBox optOut = (CheckBox) consultationNotice
                        .getDialogPane().lookup(".consultation-notice-optout");
                assertNotNull(optOut, "Read-only warning includes a one-click opt-out");
                assertFalse(optOut.isSelected(),
                        "Do not preselect 'do not show again'");
                consultationNotice.close();
                var about = ProductDialogs.createAbout(stage);
                about.show();
                about.getDialogPane().getScene().getRoot().applyCss();
                about.getDialogPane().getScene().getRoot().layout();
                javafx.scene.control.Label aboutCopy = (javafx.scene.control.Label)
                        about.getDialogPane().lookup(".about-description");
                assertNotNull(aboutCopy);
                assertTrue(aboutCopy.getText().contains("inteligencia artificial"));
                assertTrue(aboutCopy.getText().contains("consola integrada"),
                        "About must distinguish practice from real-file commands");
                assertEquals("Estudiante de Ingeniería en Computación · ESPOL",
                        ((javafx.scene.control.Label) about.getDialogPane()
                            .lookup(".about-author-role")).getText());
                assertNotNull(about.getDialogPane().lookup(".about-author-link"),
                        "The author's profile must be a working hyperlink");
                assertNotNull(about.getDialogPane().lookup(".about-legal-link"),
                        "Legal attributions must have a working destination");
                assertTrue(about.getDialogPane().lookupAll(".about-license-note").stream()
                        .filter(javafx.scene.control.Label.class::isInstance)
                        .map(javafx.scene.control.Label.class::cast)
                        .anyMatch(label -> label.getText().contains("MIT")
                                && label.getText().contains("© 2026 Marcos Moreira")
                                && label.getText().contains("Ikonli")));
                assertFalse(about.getDialogPane().lookupAll(".about-license-note").stream()
                        .filter(javafx.scene.control.Label.class::isInstance)
                        .map(javafx.scene.control.Label.class::cast)
                        .anyMatch(label -> label.getText().contains("aún por definir")),
                        "A released app must not claim its license is undecided");
                assertTrue(about.getDialogPane().lookupAll(".about-license-note").stream()
                        .filter(javafx.scene.control.Label.class::isInstance)
                        .map(javafx.scene.control.Label.class::cast)
                        .anyMatch(label -> label.getText().contains("WCAG 2.2")
                                && label.getText().contains("sin certificación")),
                        "About must mention the design reference without claiming conformity");
                javafx.scene.image.ImageView aboutImage =
                        (javafx.scene.image.ImageView)
                                about.getDialogPane().lookup(".about-logo-large");
                assertNotNull(aboutImage);
                assertTrue(aboutImage.getImage().getWidth() >= 256);
                javafx.scene.image.ImageView authorPortrait =
                        (javafx.scene.image.ImageView)
                                about.getDialogPane().lookup(".about-author-portrait");
                assertNotNull(authorPortrait, "The About author portrait must be packaged locally");
                assertEquals(112.0, authorPortrait.getImage().getWidth());
                javafx.scene.control.Label authorName =
                        (javafx.scene.control.Label)
                                about.getDialogPane().lookup(".about-author-name");
                assertNotNull(authorName);
                assertEquals("Marcos Moreira", authorName.getText());
                about.close();
                Stage projectPrefs = PreferencesWindow.create(
                        stage, AppSettings.load(), next -> {}, sample -> true,
                        root, new ProjectCommandStore(root.resolve("config-cache")), () -> {});
                projectPrefs.show();
                var projectNavigation = (ListView<String>) projectPrefs
                        .getScene().getRoot().lookup(".prefs-navigation");
                projectNavigation.getSelectionModel().select("Comandos");
                projectPrefs.getScene().getRoot().applyCss();
                projectPrefs.getScene().getRoot().layout();
                assertNotNull(projectPrefs.getScene().getRoot()
                        .lookup(".command-settings-pane"));
                projectPrefs.close();
                TypingEditor editor = (TypingEditor) tabPane.getTabs().getFirst().getContent();
                Field workspaceField = CodeTraceApp.class.getDeclaredField("workspace");
                workspaceField.setAccessible(true);
                VirtualWorkspace virtual = (VirtualWorkspace) workspaceField.get(application);

                // Opening the original is read-only; all attempted writes are blocked
                // until the file and each parent are explicitly created in memory.
                assertFalse(editor.isPracticeEnabled());
                AtomicInteger blocked = new AtomicInteger();
                editor.setPracticePermission(() ->
                        virtual.entry("src/Main.java") != null
                                && virtual.entry("src/Main.java").kind()
                                        == VirtualWorkspace.Kind.FILE,
                        blocked::incrementAndGet);
                Event.fireEvent(editor, new KeyEvent(KeyEvent.KEY_TYPED,
                        "c", "c", KeyCode.UNDEFINED, false, false, false, false));
                Event.fireEvent(editor, new KeyEvent(KeyEvent.KEY_PRESSED,
                        "", "", KeyCode.BACK_SPACE, false, false, false, false));
                assertEquals(2, blocked.get());
                assertEquals(1, virtual.entries().size(),
                        "Opening the reference must not create virtual paths");
                Field modeField = CodeTraceApp.class.getDeclaredField("practiceMode");
                modeField.setAccessible(true);
                Field autoCreate = CodeTraceApp.class.getDeclaredField("autoCreateCheck");
                autoCreate.setAccessible(true);
                CheckBox auto = (CheckBox) autoCreate.get(application);
                assertNotNull(auto, "Auto creation belongs to practice rules");
                Method selectMode = CodeTraceApp.class.getDeclaredMethod(
                        "selectPracticeMode", PracticeMode.class);
                selectMode.setAccessible(true);
                selectMode.invoke(application, PracticeMode.DIRECT);
                assertTrue(auto.isSelected());
                selectMode.invoke(application, PracticeMode.RECONSTRUCTION);
                assertFalse(auto.isSelected());
                assertEquals(PracticeMode.RECONSTRUCTION, modeField.get(application));
                assertEquals(0, editor.session().correctCount());
                assertEquals(0, editor.session().caret());

                virtual.createDirectory("src");
                virtual.createFile("src/Main.java");
                assertTrue(editor.isPracticeEnabled());
                Event.fireEvent(editor, new KeyEvent(KeyEvent.KEY_TYPED,
                        "c", "c", KeyCode.UNDEFINED, false, false, false, false));
                assertEquals("c", virtual.text("src/Main.java"));
                String untouched = editor.visibleLineText(0);
                Event.fireEvent(editor, new KeyEvent(KeyEvent.KEY_TYPED,
                        "x", "x", KeyCode.UNDEFINED, false, false, false, false));
                assertEquals(untouched, editor.visibleLineText(0),
                        "Wrong input must never replace the visible source");
                assertEquals(TypingSession.State.INCORRECT, editor.session().state(1));

                // Rendered glyphs remain from the reference; only backgrounds
                // communicate correct/incorrect. Nothing typed replaces a glyph.
                stage.getScene().getRoot().applyCss();
                stage.getScene().getRoot().layout();
                assertTrue(editor.lookupAll(".trace-correct").size() >= 1,
                        "Expected a green-background correct-character tile");
                assertTrue(editor.lookupAll(".trace-incorrect").size() >= 1,
                        "Expected a red-background incorrect-character tile");
                CheckBox readingHighlight = toolbar.getItems().stream()
                        .filter(CheckBox.class::isInstance).map(CheckBox.class::cast)
                        .filter(node -> node.getStyleClass().contains("reading-highlight-checkbox"))
                        .findFirst().orElse(null);
                assertNotNull(readingHighlight, "Reading switch belongs to the main toolbar, including native overflow");
                assertTrue(readingHighlight.isSelected(), "Practice highlighting defaults to enabled");
                int correctBefore = editor.session().correctCount();
                int caretBefore = editor.session().caret();
                readingHighlight.setSelected(false);
                stage.getScene().getRoot().applyCss();
                stage.getScene().getRoot().layout();
                assertTrue(editor.lookupAll(".trace-correct").isEmpty());
                assertTrue(editor.lookupAll(".trace-incorrect").isEmpty());
                assertEquals(TypingSession.State.INCORRECT, editor.session().state(1));
                assertEquals(correctBefore, editor.session().correctCount());
                assertEquals(caretBefore, editor.session().caret());
                assertEquals(untouched, editor.visibleLineText(0));
                readingHighlight.setSelected(true);
                stage.getScene().getRoot().applyCss();
                stage.getScene().getRoot().layout();
                assertFalse(editor.lookupAll(".trace-correct").isEmpty());
                assertFalse(editor.lookupAll(".trace-incorrect").isEmpty());
                editor.selectLine(0);
                assertEquals(0, editor.session().caret());
                assertEquals(0, editor.activeLineNumber());
                assertTrue(editor.lookupAll(".code-line-number").stream()
                        .anyMatch(node -> node instanceof javafx.scene.control.Label label
                                && "1".equals(label.getText())),
                        "Practice lines must have a native 1-based gutter");
                assertTrue(editor.getChildren().stream()
                        .anyMatch(node -> node.getStyleClass().contains("typing-lines")));

                TypingEditor second = new TypingEditor(
                        new TypingSession("alpha\nbeta"), () -> {},
                        "Example.java", "Consolas", 16, matched -> {});
                second.selectLine(1);
                assertEquals(6, second.session().caret());
                assertEquals("beta", second.visibleLineText(1));
                second.showSearchMatch(0, 1, 2);
                assertEquals(6, second.session().caret(),
                        "Find must never change the typing cursor");

                // Ctrl+V of ONE symbol writes into the existing reference slot
                // without shifting the source glyph or changing lines.
                int last = editor.session().size() - 1;
                editor.session().moveCaret(last);
                ClipboardContent copiedSymbol = new ClipboardContent();
                copiedSymbol.putString("}");
                Clipboard.getSystemClipboard().setContent(copiedSymbol);
                Event.fireEvent(editor, new KeyEvent(KeyEvent.KEY_PRESSED,
                        "", "", KeyCode.V, false, true, false, false));
                assertEquals(TypingSession.State.CORRECT, editor.session().state(last));
                assertEquals(editor.session().size(), editor.session().caret());
                assertEquals(untouched, editor.visibleLineText(0));

                // The tree has bounded expansion/collapse and explicit virtual
                // created/uncreated markers.
                ReferenceTree fileTree = (ReferenceTree) stage.getScene()
                        .getRoot().lookup(".tree-view");
                assertNotNull(fileTree);
                assertNotNull(stage.getScene().getRoot().lookup(".tree-name-search"));
                assertNotNull(stage.getScene().getRoot().lookup(".tree-exclude-checkbox"));
                assertTrue(toolbar.getItems().stream()
                        .anyMatch(node -> node.getStyleClass().contains("tabs-actions")),
                        "Tabs action must remain in the toolbar even when overflowed");
                // Regression: the virtual status must be a real vector icon,
                // not a Label whose text can collapse into an ellipsis.
                StackPane createdBadge = ReconstructionStateIcons.forCreated(true);
                StackPane pendingBadge = ReconstructionStateIcons.forCreated(false);
                assertTrue(FileTypeIcons.forPath(Path.of("install.bat"), false)
                        instanceof FontIcon, "Batch files require real vector icons");
                assertTrue(FileTypeIcons.forPath(Path.of("install.cmd"), false)
                        instanceof FontIcon, "CMD files require real vector icons");
                assertTrue(FileTypeIcons.forPath(Path.of("logo.svg"), false)
                        instanceof FontIcon, "SVG files require an image icon");
                assertTrue(createdBadge.getChildren().getFirst() instanceof FontIcon);
                assertTrue(pendingBadge.getChildren().getFirst() instanceof FontIcon);
                assertEquals(18.0, createdBadge.getMinWidth());
                assertEquals(18.0, pendingBadge.getMinWidth());
                assertTrue(createdBadge.getStyleClass().contains("state-created"));
                assertTrue(pendingBadge.getStyleClass().contains("state-pending"));
                StackPane completedBadge = ReconstructionStateIcons.forState(
                        ReconstructionStatus.State.COMPLETED);
                assertTrue(completedBadge.getChildren().getFirst() instanceof FontIcon);
                assertTrue(completedBadge.getStyleClass().contains("state-completed"));
                assertTrue(createdBadge.getStyleClass().contains("state-created"));
                // Menus must permit constructing a real reference directory
                // before the virtual file, with no implicit disk creation.
                Path nested = Files.createDirectory(src.resolve("ejemplos"));
                Path nestedFile = nested.resolve("Demo.java");
                Files.writeString(nestedFile, "class Demo {}");
                Path deep = Files.createDirectories(nested.resolve("deep/layer"));
                Files.writeString(deep.resolve("Example.java"), "class Example {}");
                fileTree.open(root);
                // During a real disk scan the tree has not yet published its
                // children. The application must show a useful loading state,
                // not an apparently empty and unresponsive explorer.
                VBox explorerLoading = (VBox) stage.getScene().getRoot()
                        .lookup(".explorer-loading");
                assertNotNull(explorerLoading);
                assertTrue(fileTree.isIndexing());
                assertTrue(explorerLoading.isVisible(),
                        "Cold indexing must expose the centered activity indicator");
                // The smoke test owns the FX thread and installs a prebuilt
                // index synchronously. Cancel the genuine background scan first;
                // otherwise loading stays true and expansion is correctly
                // deferred, while this fixture incorrectly expects immediate
                // recursive expansion without pumping another JavaFX pulse.
                fileTree.cancelPendingWork();
                Field treeIndexField = ReferenceTree.class.getDeclaredField("index");
                treeIndexField.setAccessible(true);
                treeIndexField.set(fileTree, ReferenceTreeIndex.scan(root));
                fileTree.refreshTree();
                Method menuFor = ReferenceTree.class.getDeclaredMethod(
                        "contextFor", Path.class);
                menuFor.setAccessible(true);
                ContextMenu rootMenu = (ContextMenu) menuFor.invoke(fileTree, root);
                assertFalse(rootMenu.getItems().stream().anyMatch(
                        item -> "Crear subcarpeta...".equals(item.getText())),
                        "No new-folder action when all immediate folders already exist");
                assertFalse(rootMenu.getItems().stream().anyMatch(
                        item -> "Crear archivo...".equals(item.getText())));
                ContextMenu srcMenu = (ContextMenu) menuFor.invoke(fileTree, src);
                assertTrue(srcMenu.getItems().stream().anyMatch(item ->
                        "Colapsar todas las subcarpetas".equals(item.getText())));
                assertTrue(srcMenu.getItems().stream().anyMatch(item ->
                        "Mapa de estructura y dependencias...".equals(item.getText())));
                ContextMenu folderMenu = (ContextMenu) menuFor.invoke(fileTree, nested);
                assertTrue(folderMenu.getItems().stream().anyMatch(item ->
                        "Colapsar todas las subcarpetas".equals(item.getText())),
                        "The nested folder now contains a deeper subfolder");
                assertFalse(((ContextMenu) menuFor.invoke(fileTree, deep))
                        .getItems().stream().anyMatch(item ->
                        "Colapsar todas las subcarpetas".equals(item.getText())));
                assertTrue(folderMenu.getItems().stream().anyMatch(item ->
                        "Mapa de estructura y dependencias...".equals(item.getText())));
                assertTrue(folderMenu.getItems().stream().anyMatch(
                        item -> "Crear esta carpeta".equals(item.getText())));
                assertTrue(folderMenu.getItems().stream().anyMatch(
                        item -> "Crear subcarpeta...".equals(item.getText())),
                        "The deep fixture includes an uncreated subfolder");
                folderMenu.getItems().stream()
                        .filter(item -> "Crear esta carpeta".equals(item.getText()))
                        .findFirst().orElseThrow().fire();
                assertTrue(virtual.exists("src/ejemplos"));
                // Recursive collapse keeps the clicked parent expanded,
                // while its already expanded child folders become collapsed.
                fileTree.refreshTree();
                var srcTree = fileTree.getRoot().getChildren().stream()
                        .filter(item -> src.equals(item.getValue()))
                        .findFirst().orElseThrow();
                srcTree.setExpanded(true);
                var nestedTree = srcTree.getChildren().stream()
                        .filter(item -> nested.equals(item.getValue()))
                        .findFirst().orElseThrow();
                nestedTree.setExpanded(true);
                var deepTree = nestedTree.getChildren().stream()
                        .filter(item -> nested.resolve("deep").equals(item.getValue()))
                        .findFirst().orElseThrow();
                deepTree.setExpanded(true);
                var layerTree = deepTree.getChildren().stream()
                        .filter(item -> deep.equals(item.getValue()))
                        .findFirst().orElseThrow();
                layerTree.setExpanded(true);
                assertTrue(layerTree.isExpanded());
                var untouchedRoot = fileTree.getRoot();
                srcMenu.getItems().stream()
                        .filter(item -> "Colapsar todas las subcarpetas".equals(item.getText()))
                        .findFirst().orElseThrow().fire();
                assertSame(untouchedRoot, fileTree.getRoot(),
                        "Collapsing one branch should not reconstruct unrelated branches");
                var collapsedSrc = fileTree.getRoot().getChildren().stream()
                        .filter(item -> src.equals(item.getValue()))
                        .findFirst().orElseThrow();
                var collapsedNested = collapsedSrc.getChildren().stream()
                        .filter(item -> nested.equals(item.getValue()))
                        .findFirst().orElseThrow();
                assertFalse(collapsedSrc.isExpanded(),
                        "Colapsar todas closes the selected branch itself");
                // Opening the branch again must not restore deep expansion.
                collapsedSrc.setExpanded(true);
                assertFalse(collapsedNested.isExpanded(),
                        "Nested directories should be recursively collapsed");
                assertTrue(collapsedSrc.getChildren().contains(collapsedNested),
                        "Immediate subfolders must remain visible");
                collapsedNested.setExpanded(true);
                var collapsedDeep = collapsedNested.getChildren().stream()
                        .filter(item -> nested.resolve("deep").equals(item.getValue()))
                        .findFirst().orElseThrow();
                assertFalse(collapsedDeep.isExpanded(),
                        "Reopening the first descendant must not restore deeper expansion");
                collapsedDeep.setExpanded(true);
                var collapsedLayer = collapsedDeep.getChildren().stream()
                        .filter(item -> deep.equals(item.getValue()))
                        .findFirst().orElseThrow();
                assertFalse(collapsedLayer.isExpanded(),
                        "All nested levels must stay collapsed, not just the first one");
                // User request: show ALL nested directories in one action.
                var expandedMenu = (ContextMenu) menuFor.invoke(fileTree, src);
                assertTrue(expandedMenu.getItems().stream().anyMatch(item ->
                        "Expandir todas las subcarpetas".equals(item.getText())));
                expandedMenu.getItems().stream()
                        .filter(item -> "Expandir todas las subcarpetas".equals(item.getText()))
                        .findFirst().orElseThrow().fire();
                assertTrue(collapsedSrc.isExpanded(), "Chosen folder stays visible");
                assertTrue(collapsedNested.isExpanded(), "First nested directory expanded");
                assertTrue(collapsedDeep.isExpanded(), "Grandchild directory expanded");
                assertTrue(collapsedLayer.isExpanded(), "Deep descendant expanded recursively");
                // Collapse a second time to check both commands are repeatable.
                fileTree.collapseRecursively(src);
                var againSrc = fileTree.getRoot().getChildren().stream()
                        .filter(item -> src.equals(item.getValue()))
                        .findFirst().orElseThrow();
                assertFalse(againSrc.isExpanded(),
                        "Second recursive collapse must close the branch itself");
                againSrc.setExpanded(true);
                assertFalse(againSrc.getChildren().stream()
                        .filter(item -> nested.equals(item.getValue()))
                        .findFirst().orElseThrow().isExpanded());
                assertTrue(Files.exists(nestedFile));
                ContextMenu fileMenu = (ContextMenu) menuFor.invoke(fileTree, nestedFile);
                assertTrue(fileMenu.getItems().stream().anyMatch(
                        item -> "Crear este archivo".equals(item.getText())));
                assertTrue(fileMenu.getItems().stream().anyMatch(
                        item -> "Mostrar en el Explorador".equals(item.getText())));
                fileMenu.getItems().stream()
                        .filter(item -> "Crear este archivo".equals(item.getText()))
                        .findFirst().orElseThrow().fire();
                assertTrue(virtual.exists("src/ejemplos/Demo.java"));
                ContextMenu createdFileMenu = (ContextMenu) menuFor.invoke(
                        fileTree, nestedFile);
                assertTrue(createdFileMenu.getItems().stream().anyMatch(
                        item -> "Mostrar en el Explorador".equals(item.getText())));
                assertFalse(createdFileMenu.getItems().stream().anyMatch(item ->
                        item.getText() != null && java.util.Set.of("Cambiar nombre...",
                                "Copiar", "Cortar", "Eliminar").contains(item.getText())));
                ContextMenu createdFolderMenu = (ContextMenu) menuFor.invoke(
                        fileTree, nested);
                assertFalse(createdFolderMenu.getItems().stream().anyMatch(
                        item -> "Crear archivo...".equals(item.getText())),
                        "No file-creation menu once all eligible files are created");
                assertFalse(createdFolderMenu.getItems().stream().anyMatch(item ->
                        item.getText() != null && java.util.Set.of("Cambiar nombre...",
                                "Copiar", "Cortar", "Eliminar").contains(item.getText())));
                assertTrue(createdFolderMenu.getItems().stream().anyMatch(item ->
                        "Excluir carpeta del progreso".equals(item.getText())));
                assertFalse(Files.size(nestedFile) == 0,
                        "The real source must never be modified by virtual creation");
                // Direct mode bypasses manual file/folder creation only at
                // the moment of typing, never while merely opening the preview.
                Path directFile = src.resolve("Direct.java");
                Files.writeString(directFile, "A");
                open.invoke(application, directFile);
                assertFalse(virtual.exists("src/Direct.java"));
                Method changeMode = CodeTraceApp.class.getDeclaredMethod(
                        "setPracticeMode", PracticeMode.class);
                changeMode.setAccessible(true);
                changeMode.invoke(application, PracticeMode.DIRECT);
                assertEquals(PracticeMode.DIRECT, modeField.get(application));
                TypingEditor directEditor = (TypingEditor) tabPane
                        .getSelectionModel().getSelectedItem().getContent();
                Event.fireEvent(directEditor, new KeyEvent(KeyEvent.KEY_TYPED,
                        "A", "A", KeyCode.UNDEFINED, false, false, false, false));
                assertTrue(virtual.exists("src/Direct.java"),
                        "Direct mode virtualizes the file on the first typed character");
                assertEquals("A", virtual.text("src/Direct.java"));
                changeMode.invoke(application, PracticeMode.RECONSTRUCTION);
                assertTrue(virtual.exists("src/Direct.java"),
                        "Switching modes must not discard created files");
                var beforeCollapseAll = fileTree.getRoot();
                fileTree.collapseAll();
                assertNotSame(beforeCollapseAll, fileTree.getRoot(),
                        "Collapse-all must reset the lazy expansion tree in one update");
                assertTrue(fileTree.getRoot().isExpanded());
                assertTrue(fileTree.getRoot().getChildren().stream()
                        .noneMatch(javafx.scene.control.TreeItem::isExpanded),
                        "Only the root stays open; old descendant flags are discarded");
                fileTree.expandAll();
                // Global expansion is now an asynchronous logical projection.
                // The TreeView must remain shallow: thousands of expanded
                // TreeItems are exactly what used to block the JavaFX pulse.
                assertNotSame(beforeCollapseAll, fileTree.getRoot());
                assertTrue(fileTree.getRoot().isExpanded());
                assertTrue(fileTree.getRoot().getChildren().stream()
                        .noneMatch(javafx.scene.control.TreeItem::isExpanded));
                assertNotNull(fileTree.projectedExplorer(),
                        "Large expansions use the ListView virtual-flow adapter");
                Method toggleConsole = CodeTraceApp.class.getDeclaredMethod(
                        "setConsoleVisible", boolean.class);
                toggleConsole.setAccessible(true);
                toggleConsole.invoke(application, true);
                var console = (com.mmdev.codetrace.ui.CommandConsolePane)
                        stage.getScene().getRoot().lookup(".command-console-pane");
                assertNotNull(console);
                console.setProject(root);
                console.setPresets(java.util.List.of());
                SplitPane workspaceLayout = (SplitPane) stage.getScene()
                        .getRoot().lookup(".workspace-split");
                assertNotNull(workspaceLayout);
                assertEquals(Orientation.VERTICAL, workspaceLayout.getOrientation());
                assertEquals(2, workspaceLayout.getItems().size(),
                        "Console must occupy a resizable SplitPane, not a fixed VBox");
                assertTrue(workspaceLayout.getItems().contains(console));
                assertTrue(stage.getScene().getRoot()
                        .lookup(".console-empty-state").isVisible());
                assertTrue(stage.getScene().getRoot()
                        .lookup(".console-configure").isVisible());
                toggleConsole.invoke(application, false);
                assertEquals(1, workspaceLayout.getItems().size());
                MenuButton filter = toolbar.getItems().stream()
                        .filter(MenuButton.class::isInstance).map(MenuButton.class::cast)
                        .filter(node -> node.getStyleClass().contains("practice-rules-button"))
                        .findFirst().orElse(null);
                assertNotNull(filter);
                CustomMenuItem filterPanel = (CustomMenuItem) filter.getItems().getFirst();
                assertFalse(filterPanel.isHideOnClick(),
                        "Checking files must keep the menu open");
                VBox filterChoices = (VBox) filterPanel.getContent();
                assertTrue(filterChoices.getChildren().size() >= 8);
                assertTrue(filterChoices.getChildren().stream().anyMatch(n ->
                        n.getStyleClass().contains("turbo-toggle")));
                assertFalse(filterChoices.getChildren().stream()
                        .filter(CheckBox.class::isInstance)
                        .map(CheckBox.class::cast)
                        .anyMatch(c -> "Todos".equals(c.getText())));
                CheckBox sourceRule = (CheckBox) filterChoices.getChildren().get(1);
                CheckBox markdown = (CheckBox) filterChoices.getChildren().get(2);
                assertEquals("Código fuente", sourceRule.getText());
                assertEquals("Markdown", markdown.getText());
                boolean previousSource = sourceRule.isSelected();
                boolean previousMarkdown = markdown.isSelected();
                sourceRule.fire();
                assertEquals(!previousSource, sourceRule.isSelected());
                assertEquals(previousMarkdown, markdown.isSelected(),
                        "Source and Markdown rules must be independent");
                markdown.fire();
                assertEquals(!previousMarkdown, markdown.isSelected());
                sourceRule.fire();
                markdown.fire();
                assertEquals(previousSource, sourceRule.isSelected());
                assertEquals(previousMarkdown, markdown.isSelected());
                Field skipRuleField = CodeTraceApp.class.getDeclaredField(
                        "skipImportsButton");
                skipRuleField.setAccessible(true);
                javafx.scene.control.ToggleButton skipRule =
                        (javafx.scene.control.ToggleButton)
                            skipRuleField.get(application);
                assertEquals("Omitir dependencias de código", skipRule.getText());
                assertNotNull(stage.getScene().getRoot().lookup(".tree-activity"));
                assertNotNull(stage.getScene().getRoot().lookup(".tree-scope-checkbox"));
                Method focusFolder = CodeTraceApp.class.getDeclaredMethod(
                        "setProgressFolder", String.class);
                focusFolder.setAccessible(true);
                focusFolder.invoke(application, "src");
                assertTrue(auto != null);
                CheckBox only = (CheckBox) stage.getScene().getRoot()
                        .lookup(".tree-scope-checkbox");
                assertTrue(only.isSelected());
                assertEquals("Solo esta carpeta", only.getText());
                assertEquals("src", fileTree.progressFocusFolder());
                Method scopedMenuAccessor = ReferenceTree.class.getDeclaredMethod(
                        "contextFor", Path.class);
                scopedMenuAccessor.setAccessible(true);
                ContextMenu restoreMenu = (ContextMenu) scopedMenuAccessor.invoke(fileTree, src);
                assertTrue(restoreMenu.getItems().stream()
                        .anyMatch(item -> "Progreso: todo el proyecto"
                                .equals(item.getText())));
                Field commentsControl = CodeTraceApp.class.getDeclaredField(
                        "includeCommentsCheck");
                commentsControl.setAccessible(true);
                CheckBox commentRule = (CheckBox) commentsControl.get(application);
                assertEquals("Practicar comentarios", commentRule.getText());
                assertFalse(fileTree.isDisabled(), "Outside folders remain navigable");
                var srcNode = fileTree.getRoot().getChildren().stream()
                        .filter(n -> n.getValue().equals(src)).findFirst().orElseThrow();
                var nestedNode = srcNode.getChildren().stream()
                        .filter(n -> n.getValue().equals(nested)).findFirst().orElseThrow();
                fileTree.getSelectionModel().select(nestedNode);
                assertEquals("src/ejemplos", fileTree.progressFocusFolder(),
                        "Selecting a different folder while Solo is on switches scope");
                fileTree.getSelectionModel().select(fileTree.getRoot());
                assertEquals("", fileTree.progressFocusFolder(),
                        "Selecting project root returns to whole-project progress");
                assertFalse(only.isSelected());

                Files.delete(imageFile);
                Files.delete(directFile);
                Files.delete(nestedFile);
                Files.delete(deep.resolve("Example.java"));
                Files.delete(deep);
                Files.delete(nested.resolve("deep"));
                Files.delete(nested);
                Files.delete(file);
                Files.delete(src);
                Files.delete(root);
            } catch (Throwable problem) {
                failure.set(problem);
            } finally {
                // This smoke test verifies synchronous JavaFX integration.
                // A deferred projection is covered by ExplorerRowsTest and
                // must be accepted visually on actual Windows hardware.
                stage.close();
                Platform.exit();
                finished.countDown();
            }
        });
        assertTrue(finished.await(25, TimeUnit.SECONDS),
                "JavaFX startup did not finish");
        if (failure.get() != null) {
            fail("JavaFX startup failed", failure.get());
        }
    }
}
