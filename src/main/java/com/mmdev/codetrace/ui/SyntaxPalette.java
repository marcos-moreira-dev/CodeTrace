package com.mmdev.codetrace.ui;

import com.mmdev.codetrace.languages.LanguageSupport;
import com.mmdev.codetrace.app.EditorAppearance.Theme;
import javafx.scene.paint.Color;

/** Shared syntax palette for read-only previews and immutable typing glyphs.  * <p><strong>Engineering rationale.</strong> Syntax colors are presentation metadata applied to immutable reference text. Centralizing them prevents per-file viewers from inventing inconsistent rules or confusing highlighting with semantic validation by a compiler.</p>
*/
public final class SyntaxPalette {
    private SyntaxPalette() {}

    public static Color color(LanguageSupport.Kind kind, Theme theme) {
        if (theme == Theme.CLASSIC) return color(kind);
        return Color.web(switch (kind) {
            case KEYWORD -> theme == Theme.NORD ? "#81A1C1" : "#82AAFF";
            case TYPE, TAG -> "#8FBCBB";
            case CALL, SELECTOR, ANNOTATION -> "#D6B5EE";
            case MEMBER, PROPERTY, HEADING -> "#A8C7E8";
            case COLOR, NUMBER -> "#EBCB8B";
            case COMMENT -> "#A3BE8C";
            case STRING -> theme == Theme.NORD ? "#A3BE8C" : "#E9B998";
        });
    }

    public static Color plain(Theme theme) { return Color.web(theme == Theme.CLASSIC ? "#263B4C" : "#ECEFF4"); }
    public static Color correct(Theme theme) { return Color.web(theme == Theme.CLASSIC ? "#26834B" : "#BDE9B9"); }
    public static Color incorrect(Theme theme) { return Color.web(theme == Theme.CLASSIC ? "#B63E41" : "#FFD0D8"); }
    public static Color skipped(Theme theme) { return Color.web(theme == Theme.CLASSIC ? "#647689" : "#C5D0E0"); }

    static void applyThemeClass(javafx.scene.Node node, Theme theme) {
        node.getStyleClass().removeAll("editor-dark", "editor-nord");
        if (theme != Theme.CLASSIC) node.getStyleClass().add(theme == Theme.DARK ? "editor-dark" : "editor-nord");
    }

    public static Color color(LanguageSupport.Kind kind) {
        return switch (kind) {
            case KEYWORD -> Color.web("#245AA4");
            case TYPE -> Color.web("#1E708B");
            case CALL -> Color.web("#6D57A2");
            case MEMBER -> Color.web("#3B6D91");
            case PROPERTY -> Color.web("#356F9A");
            case SELECTOR -> Color.web("#8C58A4");
            case TAG -> Color.web("#A04F60");
            case COLOR -> Color.web("#A65E33");
            case COMMENT -> Color.web("#418052");
            case STRING -> Color.web("#997122");
            case NUMBER -> Color.web("#946029");
            case ANNOTATION -> Color.web("#875A9A");
            case HEADING -> Color.web("#316383");
        };
    }
}
