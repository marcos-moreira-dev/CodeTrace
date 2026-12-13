package com.mmdev.codetrace.ui;

import com.mmdev.codetrace.app.EditorAppearance;
import com.mmdev.codetrace.languages.DelimiterIndex;
import com.mmdev.codetrace.languages.LanguageRegistry;
import com.mmdev.codetrace.languages.LanguageSupport;
import com.mmdev.codetrace.practice.TypingSession;
import com.mmdev.codetrace.practice.CommentSpans;
import java.util.BitSet;
import com.mmdev.codetrace.practice.EmojiUnits;
import com.mmdev.codetrace.practice.DependencyDeclarationRules;
import com.mmdev.codetrace.reference.SourceRange;
import com.mmdev.codetrace.reference.SourceLineIndex;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.BooleanSupplier;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.skin.VirtualFlow;
import javafx.scene.input.KeyCode;
import javafx.scene.input.Clipboard;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

/**
 * CodeTrace is a tracer, not a text editor: every visible glyph comes from the
 * immutable reference. Typing only changes the color of its existing position.
 * One selected, full-width row defines where the user practices next.
 *
 * ListView virtualizes lines, so refreshing a large document only recreates
 * visible cells instead of allocating a Text node for every character.
  * <p><strong>Engineering rationale.</strong> Input events update a TypingSession rather than modifying the immutable reference text. Rows are virtualized so rendering scales with visible lines instead of the full source length; caret navigation and auto-scroll belong to the presentation layer while Unicode correctness and skip rules stay in the practice model.</p>
*/
public final class TypingEditor extends BorderPane {
    // Unwritten reference characters must remain comfortably legible on white.
    // Existing opacity preferences still apply; correctness colors stay intact.
    private static final Color KEYWORD = Color.web("#164D9F");

    private final TypingSession session;
    private final String filename;
    private Color[] syntaxColors;
    private EditorAppearance appearance = EditorAppearance.DEFAULT;
    private final DelimiterIndex delimiters;
    private final int[] sourceOffsets;
    private final BitSet commentCells;
    private boolean highlightDelimiters = true;
    private Color delimiterColor = Color.web("#087E91");
    private final List<SourceLine> sourceLines = new ArrayList<>();
    private final SourceLineIndex lineIndex;
    private final ListView<SourceLine> lines = new ListView<>();
    private final Runnable onChange;
    private final Consumer<Boolean> onTypedCharacter;
    private double fontSize;
    private double pendingOpacity = 0.70;
    private String fontFamily;
    private long firstKeyNanos;
    private long correctTypedEvents;
    private long incorrectTypedEvents;
    private boolean synchronizingLine;
    private boolean highlightPending;
    private boolean highlightTypedCharacters = true;
    private Runnable onPracticePolicyChanged = () -> {};
    private int searchFirst = -1;
    private int searchLast = -1;
    private Consumer<String> onNotice = ignored -> {};
    private BooleanSupplier mayPractice = () -> true;
    private Runnable onPracticeBlocked = () -> {};

    private record SourceLine(int number, int first, int last, String original) {}

    public TypingEditor(TypingSession session, Runnable onChange,
                        String filename, String fontFamily, int fontSize,
                        Consumer<Boolean> onTypedCharacter) {
        this.session = session;
        this.filename = filename;
        this.onChange = onChange;
        this.onTypedCharacter = onTypedCharacter;
        this.fontFamily = fontFamily;
        this.fontSize = fontSize;
        this.syntaxColors = syntaxColors(session, filename, appearance.theme());
        this.delimiters = new DelimiterIndex(session.expectedText(), filename);
        this.sourceOffsets = new int[session.size() + 1];
        for (int i = 0; i < session.size(); i++) {
            sourceOffsets[i + 1] = sourceOffsets[i] + session.cell(i).expected().length();
        }
        this.commentCells = new BitSet(session.size());
        // Reuse the existing lexical policy, independent of theme colors and
        // whether the learner has opted to include comments in the exercise.
        var spans = CommentSpans.find(filename, session.expectedText());
        int range = 0;
        for (int i = 0; i < session.size() && range < spans.size(); i++) {
            while (range < spans.size() && spans.get(range).end() <= sourceOffsets[i]) range++;
            if (range < spans.size() && spans.get(range).start() < sourceOffsets[i + 1]
                    && spans.get(range).end() > sourceOffsets[i]) commentCells.set(i);
        }
        buildLines();
        lineIndex = new SourceLineIndex(
                sourceLines.stream().mapToInt(SourceLine::last).toArray());

        getStyleClass().add("typing-editor");
        lines.getStyleClass().add("typing-lines");
        lines.setItems(FXCollections.observableArrayList(sourceLines));
        lines.setFixedCellSize(cellHeight());
        lines.setCellFactory(view -> new ListCell<>() {
            @Override
            protected void updateItem(SourceLine line, boolean empty) {
                super.updateItem(line, empty);
                setText(null);
                if (empty || line == null) {
                    setGraphic(null);
                } else {
                    setGraphic(makeVisibleLine(line));
                }
            }
        });

        lines.getSelectionModel().selectedItemProperty().addListener(
                (observed, before, chosen) -> {
                    if (chosen != null && !synchronizingLine) {
                        session.moveCaret(chosen.first());
                        lines.refresh();
                    }
                });
        // A click on a different line uses the selection listener above.
        // Clicking the CURRENT line must preserve its current character position.
        lines.setOnMouseClicked(event -> lines.requestFocus());
        addEventFilter(KeyEvent.KEY_PRESSED, this::handlePressed);
        addEventFilter(KeyEvent.KEY_TYPED, this::handleTyped);
        setCenter(lines);
        synchronizeLine(false);
        Platform.runLater(lines::requestFocus);
    }

    private void buildLines() {
        int start = 0;
        StringBuilder text = new StringBuilder();
        for (int index = 0; index < session.size(); index++) {
            String expected = session.cell(index).expected();
            if ("\n".equals(expected)) {
                sourceLines.add(new SourceLine(
                        sourceLines.size(), start, index, text.toString()));
                start = index + 1;
                text.setLength(0);
            } else {
                text.append(expected);
            }
        }
        sourceLines.add(new SourceLine(
                sourceLines.size(), start, session.size(), text.toString()));
    }

    public TypingSession session() {
        return session;
    }

    /** Redraw after the comments training rule changes, without mutating text. */
    public void refreshCommentPolicy() {
        onPracticePolicyChanged.run();
        synchronizeLine(true);
    }

    public void setOnPracticePolicyChanged(Runnable callback) {
        onPracticePolicyChanged = java.util.Objects.requireNonNull(callback);
    }

    /** A view-only option; never changes source slots or the saved session. */
    public void setHighlightPending(boolean enabled) {
        if (highlightPending == enabled) return;
        highlightPending = enabled;
        lines.refresh();
    }

    /** Reading mode changes presentation only; the TypingSession is untouched. */
    public void setHighlightTypedCharacters(boolean enabled) {
        if (highlightTypedCharacters == enabled) return;
        highlightTypedCharacters = enabled;
        lines.refresh();
    }

    /** View-only decoration; correctness and reference offsets remain unchanged. */
    public void setEditorAppearance(EditorAppearance next) {
        java.util.Objects.requireNonNull(next);
        if (appearance.theme() != next.theme()) {
            syntaxColors = syntaxColors(session, filename, next.theme());
            SyntaxPalette.applyThemeClass(this, next.theme());
        }
        appearance = next;
        setDelimiterHighlight(next.delimiters(), Color.web(next.accent().hex(next.theme())));
    }

    public void setDelimiterHighlight(boolean enabled, Color color) {
        highlightDelimiters = enabled;
        delimiterColor = java.util.Objects.requireNonNull(color);
        lines.refresh();
    }

    public void jumpToNextUnresolved() {
        int target = session.nextUnresolvedPosition();
        if (target < 0) {
            onNotice.accept("No quedan caracteres pendientes ni incorrectos.");
            return;
        }
        session.moveCaret(target);
        synchronizeLine(true);
        lines.scrollTo(lineIndex.findLine(target));
        lines.requestFocus();
    }

    /** Used for GUI regression tests, and guaranteed independent of typed input. */
    public String visibleLineText(int lineNumber) {
        return sourceLines.get(lineNumber).original();
    }

    public int activeLineNumber() {
        SourceLine chosen = lines.getSelectionModel().getSelectedItem();
        return chosen == null ? 0 : chosen.number();
    }

    public void selectLine(int lineNumber) {
        SourceLine target = sourceLines.get(lineNumber);
        session.moveCaret(target.first());
        synchronizeLine(true);
        lines.requestFocus();
    }

    /**
     * Search navigation highlights immutable reference glyphs and scrolls to
     * the matching row. It intentionally does NOT move the typing caret.
     */
    /** Navigation contract shared with read-only views (always 1-based). */
    public void showSearchMatch(SourceRange location) {
        showSearchMatch(location.lineIndex(), location.columnIndex(), location.length());
    }

    public void showSearchMatch(int zeroBasedLine, int zeroBasedColumn, int length) {
        if (zeroBasedLine < 0 || zeroBasedLine >= sourceLines.size()) return;
        SourceLine line = sourceLines.get(zeroBasedLine);
        int position = line.first();
        int offset = 0;
        int requestedStart = Math.max(0, zeroBasedColumn);
        while (position < line.last() && offset < requestedStart) {
            offset += session.cell(position).expected().length();
            position++;
        }
        searchFirst = position;
        int endOffset = requestedStart + Math.max(1, length);
        while (position < line.last() && offset < endOffset) {
            offset += session.cell(position).expected().length();
            position++;
        }
        searchLast = position;
        synchronizingLine = true;
        try {
            lines.getSelectionModel().select(zeroBasedLine);
        } finally {
            synchronizingLine = false;
        }
        // Rebuild the visible cell before requesting the target scroll position.
        lines.refresh();
        lines.scrollTo(zeroBasedLine);
    }

    /** Apply only to pending source characters, never to correctly typed tiles. */
    public void setTemplateOpacity(int percent) {
        if (percent < 20 || percent > 100) {
            throw new IllegalArgumentException("Opacity out of range");
        }
        pendingOpacity = percent / 100.0;
        lines.refresh();
    }

    public void setFontSettings(String family, int size) {
        fontFamily = family;
        fontSize = size;
        lines.setFixedCellSize(cellHeight());
        lines.refresh();
    }

    public double progress() {
        return session.visibleUnitCount() == 0 ? 1.0
                : (double) session.resolvedVisibleCount() / session.visibleUnitCount();
    }

    /** Elapsed wall-clock time since the first typing action (pauses included). */
    public long practiceElapsedMillis() {
        if (firstKeyNanos == 0) return 0;
        return Math.max(0L, java.util.concurrent.TimeUnit.NANOSECONDS.toMillis(
                System.nanoTime() - firstKeyNanos));
    }

    /** Correct visible keystrokes entered in this editor instance, not restored history. */
    public long correctTypedEvents() { return correctTypedEvents; }

    /** Incorrect visible keystrokes, including those subsequently corrected. */
    public long incorrectTypedEvents() { return incorrectTypedEvents; }

    public long correctCpm() {
        if (firstKeyNanos == 0) return 0;
        double minutes = (System.nanoTime() - firstKeyNanos) / 60_000_000_000.0;
        return minutes < (3.0 / 60) ? 0
                : Math.round(correctTypedEvents / minutes);
    }

    public int skipDependencyDeclarations() {
        if (!permitPractice() || !DependencyDeclarationRules.supports(filename)) return 0;
        int omittedBefore = session.skippedCount();
        int start = 0;
        boolean goBlock = false;
        StringBuilder line = new StringBuilder();
        for (int i = 0; i <= session.size(); i++) {
            boolean atEnd = i == session.size();
            String unit = atEnd ? "" : session.cell(i).expected();
            if (atEnd || "\n".equals(unit)) {
                String text = line.toString().strip();
                boolean beginsBlock = DependencyDeclarationRules.startsGoImportBlock(
                        filename, text);
                boolean declaration = goBlock || beginsBlock
                        || DependencyDeclarationRules.isDeclaration(filename, text);
                if (declaration) session.skip(start, Math.min(i + 1, session.size()));
                if (goBlock && text.equals(")")) goBlock = false;
                if (beginsBlock) goBlock = true;
                start = i + 1;
                line.setLength(0);
            } else {
                line.append(unit);
            }
        }
        int omitted = session.skippedCount() - omittedBefore;
        refresh(omitted > 0);
        return omitted;
    }

    /** Compatibility with older callers; now applies to supported languages. */
    public int skipJavaImports() { return skipDependencyDeclarations(); }

    public void focusEditor() {
        lines.requestFocus();
    }

    public void setTurboMode(boolean enabled) {
        session.setTurboMode(enabled);
        refreshCommentPolicy();
    }

    public boolean isTurboMode() {
        return session.isTurboMode();
    }

    public void setOnNotice(Consumer<String> callback) {
        onNotice = callback == null ? ignored -> {} : callback;
    }

    /**
     * A reference is always readable but cannot be transcribed until its
     * matching file has been explicitly created in the virtual workspace.
     * Navigation remains available while viewing a pending source file.
     */
    public void setPracticePermission(BooleanSupplier allowed, Runnable onBlocked) {
        mayPractice = java.util.Objects.requireNonNull(allowed);
        onPracticeBlocked = java.util.Objects.requireNonNull(onBlocked);
    }

    public boolean isPracticeEnabled() {
        return mayPractice.getAsBoolean();
    }

    private boolean permitPractice() {
        if (mayPractice.getAsBoolean()) return true;
        onPracticeBlocked.run();
        return false;
    }

    private void handlePressed(KeyEvent event) {
        KeyCode key = event.getCode();
        boolean handled = true;
        boolean modified = true;
        switch (key) {
            case BACK_SPACE -> {
                if (permitPractice()) session.backspace();
                else modified = false;
            }
            case DELETE -> {
                if (permitPractice()) session.deleteAtCaret();
                else modified = false;
            }
            case LEFT -> {
                session.moveCaret(Math.max(0, session.caret() - 1));
                modified = false;
            }
            case RIGHT -> {
                session.moveCaret(Math.min(session.size(), session.caret() + 1));
                modified = false;
            }
            case HOME -> {
                session.moveCaret(event.isControlDown()
                        ? 0 : startOfLine(session.caret()));
                modified = false;
            }
            case END -> {
                session.moveCaret(event.isControlDown()
                        ? session.size() : endOfLine(session.caret()));
                modified = false;
            }
            case UP -> {
                session.moveCaret(verticalTarget(-1));
                modified = false;
            }
            case DOWN -> {
                session.moveCaret(verticalTarget(1));
                modified = false;
            }
            case TAB -> {
                if (permitPractice()) {
                    beginTyping();
                    typeAndNotify("\t");
                } else {
                    modified = false;
                }
            }
            case V -> {
                if (event.isShortcutDown()) {
                    modified = permitPractice() && pasteSingleSymbol();
                } else {
                    handled = false;
                }
            }
            default -> handled = false;
        }
        if (handled) {
            event.consume();
            refresh(modified);
        }
    }

    private void handleTyped(KeyEvent event) {
        String input = event.getCharacter();
        if (input == null || input.isEmpty() || event.isMetaDown()
                || (event.isControlDown() && !event.isAltDown())) {
            return;
        }
        if (input.equals("\t") || input.equals("\b") || input.equals("\u007F")) {
            return;
        }
        int cp = input.codePointAt(0);
        if (Character.isISOControl(cp) && !input.equals("\n") && !input.equals("\r")) {
            return;
        }
        event.consume();
        if (!permitPractice()) return;
        beginTyping();
        typeAndNotify(input);
        refresh(true);
    }

    /**
     * A copied programming symbol can be pasted into the reference position.
     * Pasting a whole source file is deliberately not an alternative to typing.
     */
    private boolean pasteSingleSymbol() {
        Clipboard clipboard = Clipboard.getSystemClipboard();
        if (!clipboard.hasString()) return false;
        String pasted = clipboard.getString();
        if (pasted == null || pasted.isEmpty()) return false;
        if (new TypingSession(pasted).size() != 1) {
            onNotice.accept("Para practicar, pega un solo carácter cada vez.");
            return false;
        }
        int before = session.caret();
        beginTyping();
        typeAndNotify(pasted);
        return session.caret() != before;
    }

    private void typeAndNotify(String committed) {
        // The session owns every automatic omission and cursor transition.
        int previous = session.caret();
        int previousTarget = session.previousTypingPosition();
        boolean wasIncorrect = previousTarget >= 0
                && session.state(previousTarget) == TypingSession.State.INCORRECT;
        session.type(committed);
        int afterTyping = session.caret();
        if (afterTyping > previous) {
            // Count this opening's actual attempts, not all characters already
            // present from a restored .ctrace session. Line separators are
            // structural and cannot inflate the visible-typing statistics.
            int typedSlot = -1;
            for (int i = previous; i < afterTyping; i++) {
                // Invisible line breaks and implicitly omitted comments are
                // NOT physical keystrokes. Never count them as mistakes or
                // trigger an incorrect-typing sound when the caret advances.
                if ("\n".equals(session.cell(i).expected())
                        || !session.isTypingTarget(i)
                        || session.state(i) == TypingSession.State.SKIPPED) continue;
                typedSlot = i;
                if (session.state(i) == TypingSession.State.CORRECT)
                    correctTypedEvents++;
                else incorrectTypedEvents++;
            }
            if (typedSlot >= previous)
                onTypedCharacter.accept(session.state(typedSlot)
                        == TypingSession.State.CORRECT);
        } else if (wasIncorrect
                && !"\n".equals(session.cell(previousTarget).expected())
                && session.state(previousTarget) == TypingSession.State.CORRECT) {
            // A separately committed combining accent can fix the last
            // grapheme without advancing the caret (LATAM/IME keyboards).
            correctTypedEvents++;
            onTypedCharacter.accept(true);
        }
    }

    private void beginTyping() {
        if (firstKeyNanos == 0) firstKeyNanos = System.nanoTime();
    }

    private int startOfLine(int position) {
        int i = position;
        while (i > 0 && !"\n".equals(session.cell(i - 1).expected())) i--;
        return i;
    }

    private int endOfLine(int position) {
        int i = position;
        while (i < session.size() && !"\n".equals(session.cell(i).expected())) i++;
        return i;
    }

    private int verticalTarget(int direction) {
        int position = session.caret();
        int column = position - startOfLine(position);
        if (direction < 0) {
            int priorEnd = startOfLine(position) - 1;
            if (priorEnd < 0) return position;
            return Math.min(startOfLine(priorEnd) + column, priorEnd);
        }
        int next = endOfLine(position) + 1;
        if (next > session.size()) return position;
        return Math.min(next + column, endOfLine(next));
    }

    private void refresh(boolean changed) {
        synchronizeLine(true);
        if (changed) onChange.run();
    }

    /** When relocating to a distant line, start with context above it. */
    static int firstLineWithContext(int activeLine) {
        return Math.max(0, activeLine - 3);
    }

    /**
     * Minimal row displacement needed to retain a small visual buffer around
     * the caret. A line already comfortably visible must NOT move the viewport.
     * Tiny windows reserve only as much context as they can display.
     */
    static int contextScrollRows(int first, int last, int active) {
        if (first < 0 || last < first) return 0;
        int visible = last - first + 1;
        int above = Math.min(3, Math.max(0, (visible - 1) / 2));
        int below = Math.min(2, Math.max(0, (visible - above - 1) / 2));
        int upperLimit = first + above;
        int lowerLimit = last - below;
        if (active < upperLimit) return active - upperLimit;
        if (active > lowerLimit) return active - lowerLimit;
        return 0;
    }

    private void keepLineWithContext(int active) {
        if (lines.getScene() == null) return;
        // The public JavaFX VirtualFlow API lets us move only the required
        // number of pixels, rather than anchoring every new row to the top.
        if (!(lines.lookup(".virtual-flow") instanceof VirtualFlow<?> flow)) return;
        var first = flow.getFirstVisibleCell();
        var last = flow.getLastVisibleCell();
        if (first == null || last == null) return;
        int deltaRows = contextScrollRows(first.getIndex(), last.getIndex(), active);
        if (deltaRows == 0) return;
        if (Math.abs(deltaRows) > last.getIndex() - first.getIndex()) {
            flow.scrollToTop(firstLineWithContext(active));
        } else {
            flow.scrollPixels(deltaRows * cellHeight());
        }
    }

    private void synchronizeLine(boolean scrollToLine) {
        // Source line bounds are immutable. Binary search avoids scanning
        // the entire document on every keystroke in very long files.
        int selected = lineIndex.findLine(session.caret());
        int previouslySelected = lines.getSelectionModel().getSelectedIndex();
        synchronizingLine = true;
        try {
            lines.getSelectionModel().select(selected);
        } finally {
            synchronizingLine = false;
        }
        lines.refresh();
        // Only line transitions trigger scrolling, never every typed glyph.
        // Defer until the selection model and JavaFX skin have settled.
        if (scrollToLine && selected != previouslySelected) {
            Platform.runLater(() -> {
                if (lines.getSelectionModel().getSelectedIndex() == selected) {
                    keepLineWithContext(selected);
                }
            });
        }
    }

    private double cellHeight() {
        return CodeLineGutter.rowHeight(fontSize);
    }

    /**
     * Reference glyphs and their positions never change. The node behind each
     * grapheme changes appearance instead: faint pending, mint correct, pink
     * incorrect. This mirrors the supplied typing reference image.
     *
     * Only the visible ListView rows are built, including for long projects.
     */
    private HBox makeVisibleLine(SourceLine line) {
        HBox row = new HBox(1.0);
        row.setAlignment(Pos.CENTER_LEFT);
        row.getStyleClass().add("typing-line-glyphs");
        Font font = Font.font(fontFamily, fontSize);

        Text measure = new Text("M");
        measure.setFont(font);
        double columnWidth = Math.max(7.0, measure.getLayoutBounds().getWidth());
        double tileHeight = Math.max(22, Math.ceil(fontSize * 1.45));
        double rowWidth = 0;
        DelimiterIndex.Pair activeDelimiter = highlightDelimiters
                ? (appearance.mode() == EditorAppearance.Mode.ADJACENT
                    ? delimiters.adjacentAt(sourceOffsets[session.caret()])
                    : delimiters.at(sourceOffsets[session.caret()])) : null;

        for (int index = line.first(); index < line.last(); index++) {
            TypingSession.Cell cell = session.cell(index);
            String original = cell.expected();
            boolean pending = highlightTypedCharacters && highlightPending && session.isPendingTarget(index);
            String visible = pending && original.equals(" ") ? "·"
                    : pending && original.equals("\t") ? "→"
                    : original.equals("\t") ? "    " : original;
            Text glyph = new Text(visible);
            glyph.setFont(EmojiUnits.isEmoji(original)
                    ? Font.font("Segoe UI Emoji", fontSize) : font);
            glyph.setMouseTransparent(true);
            glyph.setOpacity(pending || cell.state() != TypingSession.State.PENDING ? 1.0
                    : syntaxColors[index].equals(KEYWORD)
                        ? Math.max(0.92, pendingOpacity) : pendingOpacity);
            glyph.setFill(switch (cell.state()) {
                case CORRECT -> SyntaxPalette.correct(appearance.theme());
                case INCORRECT -> SyntaxPalette.incorrect(appearance.theme());
                case SKIPPED -> SyntaxPalette.skipped(appearance.theme());
                case PENDING -> pending ? Color.web("#594700") : syntaxColors[index];
            });

            if (!highlightTypedCharacters) {
                glyph.setFill(syntaxColors[index]);
                glyph.setOpacity(1.0);
            }

            // A delimiter is a visual hint only. Errors and explicitly
            // highlighted pending positions retain their existing colors.
            if (activeDelimiter != null && activeDelimiter.marks(sourceOffsets[index])
                    && (!highlightTypedCharacters || cell.state() != TypingSession.State.INCORRECT) && !pending) {
                glyph.setFill(delimiterColor);
                glyph.setOpacity(1.0);
                glyph.setUnderline(true);
            }

            // Pending and skipped comment glyphs remain template content.
            // Correct/incorrect feedback stays fully opaque; caret and tile
            // geometry are untouched even at zero relative comment opacity.
            if (highlightTypedCharacters && commentCells.get(index) && (cell.state() == TypingSession.State.PENDING
                    || cell.state() == TypingSession.State.SKIPPED)) {
                glyph.setOpacity(appearance.commentOpacity(pendingOpacity));
            }

            // Every position gets exactly the same width regardless of its
            // result. Tabs and wider Unicode graphemes preserve their extent.
            double width = original.equals("\t")
                    ? columnWidth * 4 : Math.max(columnWidth,
                            pending && original.equals(" ") ? columnWidth : glyph.getLayoutBounds().getWidth());
            StackPane tile = new StackPane(glyph);
            tile.setAlignment(Pos.CENTER);
            tile.setMouseTransparent(true);
            tile.getStyleClass().add("trace-character");
            if (highlightTypedCharacters) tile.getStyleClass().add(
                    switch (cell.state()) {
                        case CORRECT -> "trace-correct";
                        case INCORRECT -> "trace-incorrect";
                        case SKIPPED -> "trace-skipped";
                        case PENDING -> "trace-pending";
                    });
            if (pending) tile.getStyleClass().add("trace-highlight-pending");
            if (highlightTypedCharacters && index == session.caret()) {
                tile.getStyleClass().add("trace-caret");
            }
            if (index >= searchFirst && index < searchLast) {
                tile.getStyleClass().add("trace-search-hit");
            }
            sizeTile(tile, width, tileHeight);
            row.getChildren().add(tile);
            rowWidth += width + 1.0;
        }

        if (highlightTypedCharacters && session.caret() == line.last()) {
            // A zero-content caret AFTER the last glyph adds no extra source
            // character and never shifts the existing letters.
            StackPane caret = new StackPane();
            caret.setMouseTransparent(true);
            caret.getStyleClass().addAll("trace-character",
                    "trace-pending", "trace-caret", "trace-end-caret");
            sizeTile(caret, columnWidth, tileHeight);
            row.getChildren().add(caret);
            rowWidth += columnWidth + 1.0;
        }

        row.setMinWidth(rowWidth);
        row.setPrefWidth(rowWidth);
        // The gutter is part of the same virtualized line cell, not an overlay.
        // Its numbering is human-facing (1-based); caret indices stay 0-based.
        HBox visualLine = new HBox(10,
                CodeLineGutter.number(line.number() + 1, sourceLines.size(), fontSize), row);
        visualLine.setAlignment(Pos.CENTER_LEFT);
        visualLine.setMinHeight(cellHeight());
        visualLine.setPrefHeight(cellHeight());
        visualLine.setMaxHeight(cellHeight());
        visualLine.getStyleClass().add("code-line-row");
        return visualLine;
    }

    private static void sizeTile(StackPane tile, double width, double height) {
        tile.setMinSize(width, height);
        tile.setPrefSize(width, height);
        tile.setMaxSize(width, height);
    }

    private static Color[] syntaxColors(TypingSession session, String filename, EditorAppearance.Theme theme) {
        String original = session.expectedText();
        Color[] colors = new Color[session.size()];
        Arrays.fill(colors, SyntaxPalette.plain(theme));
        int[] units = new int[original.length() + 1];
        int offset = 0;
        for (int i = 0; i < session.size(); i++) {
            String unit = session.cell(i).expected();
            for (int j = 0; j < unit.length(); j++) units[offset + j] = i;
            offset += unit.length();
        }
        units[original.length()] = session.size();
        LanguageSupport support = LanguageRegistry.forFile(filename);
        for (LanguageSupport.Token token : support.highlight(original)) {
            if (token.start() == token.end()) continue;
            int first = units[token.start()];
            int last = units[token.end() - 1] + 1;
            Color tint = SyntaxPalette.color(token.kind(), theme);
            Arrays.fill(colors, first, last, tint);
        }
        return colors;
    }
}
