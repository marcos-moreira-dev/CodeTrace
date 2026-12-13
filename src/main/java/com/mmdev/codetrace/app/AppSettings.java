package com.mmdev.codetrace.app;

import java.util.prefs.Preferences;
import com.mmdev.codetrace.reference.GraphLayoutEngine;

/** Window-level preferences are separate from each .ctrace training session.  * <p><strong>Engineering rationale.</strong> Application preferences describe persistent UX choices, not the state of a particular reconstructed project. The immutable settings value and its persistence boundary allow controls to apply changes consistently; avoid storing transient document, media or task state here.</p>
*/
public record AppSettings(String fontFamily, int fontSize, boolean showExplorer,
                          String keyboardLayout, boolean typingSounds,
                          int templateOpacity, boolean turboMode,
                          boolean completionSound, boolean completionDialog,
                          boolean readOnlyNotice, GraphLayoutEngine.Mode graphLayoutMode,
                          EditorAppearance editorAppearance, boolean errorTypingSound) {
    /** Former canonical constructor: the old switch governed both typing cues. */
    public AppSettings(String fontFamily, int fontSize, boolean showExplorer,
                       String keyboardLayout, boolean typingSounds, int templateOpacity,
                       boolean turboMode, boolean completionSound, boolean completionDialog,
                       boolean readOnlyNotice, GraphLayoutEngine.Mode graphLayoutMode,
                       EditorAppearance editorAppearance) {
        this(fontFamily, fontSize, showExplorer, keyboardLayout, typingSounds,
                templateOpacity, turboMode, completionSound, completionDialog,
                readOnlyNotice, graphLayoutMode, editorAppearance, typingSounds);
    }

    /** The legacy typingSounds accessor now denotes the correct-character cue. */
    public boolean correctTypingSound() { return typingSounds; }

    public boolean permitsTypingSound(boolean correct) {
        return correct ? correctTypingSound() : errorTypingSound;
    }

    public AppSettings withTypingSounds(boolean correct, boolean error) {
        return new AppSettings(fontFamily, fontSize, showExplorer, keyboardLayout,
                correct, templateOpacity, turboMode, completionSound, completionDialog,
                readOnlyNotice, graphLayoutMode, editorAppearance, error);
    }

    /** Compatibility for clients created before editor appearance settings. */
    public AppSettings(String fontFamily, int fontSize, boolean showExplorer,
                       String keyboardLayout, boolean typingSounds, int templateOpacity,
                       boolean turboMode, boolean completionSound, boolean completionDialog,
                       boolean readOnlyNotice, GraphLayoutEngine.Mode graphLayoutMode) {
        this(fontFamily, fontSize, showExplorer, keyboardLayout, typingSounds,
                templateOpacity, turboMode, completionSound, completionDialog,
                readOnlyNotice, graphLayoutMode, EditorAppearance.DEFAULT);
    }
    /** Retain the former 10-argument constructor for existing callers/tests. */
    public AppSettings(String fontFamily, int fontSize, boolean showExplorer,
                       String keyboardLayout, boolean typingSounds,
                       int templateOpacity, boolean turboMode,
                       boolean completionSound, boolean completionDialog,
                       GraphLayoutEngine.Mode graphLayoutMode) {
        this(fontFamily, fontSize, showExplorer, keyboardLayout, typingSounds,
                templateOpacity, turboMode, completionSound, completionDialog,
                true, graphLayoutMode);
    }

    private static final Preferences STORE =
            Preferences.userNodeForPackage(AppSettings.class);
    public static final GraphLayoutEngine.Mode DEFAULT_GRAPH_MODE =
            GraphLayoutEngine.Mode.ORGANIZED;

    /** Preserve the established 9-argument API for older settings callers. */
    public AppSettings(String fontFamily, int fontSize, boolean showExplorer,
                       String keyboardLayout, boolean typingSounds,
                       int templateOpacity, boolean turboMode,
                       boolean completionSound, GraphLayoutEngine.Mode graphLayoutMode) {
        this(fontFamily, fontSize, showExplorer, keyboardLayout, typingSounds,
                templateOpacity, turboMode, completionSound, true, graphLayoutMode);
    }

    /** Existing settings clients keep the organized graph default. */
    public AppSettings(String fontFamily, int fontSize, boolean showExplorer,
                       String keyboardLayout, boolean typingSounds,
                       int templateOpacity, boolean turboMode, boolean completionSound) {
        this(fontFamily, fontSize, showExplorer, keyboardLayout, typingSounds,
                templateOpacity, turboMode, completionSound, DEFAULT_GRAPH_MODE);
    }

    public AppSettings(String fontFamily, int fontSize, boolean showExplorer,
                       String keyboardLayout, boolean typingSounds) {
        this(fontFamily, fontSize, showExplorer, keyboardLayout, typingSounds, 70, false, true);
    }

    public AppSettings(String fontFamily, int fontSize, boolean showExplorer,
                       String keyboardLayout, boolean typingSounds, int opacity) {
        this(fontFamily, fontSize, showExplorer, keyboardLayout, typingSounds, opacity, false, true);
    }

    /** Compatibility for callers constructed before completion sounds existed. */
    public AppSettings(String fontFamily, int fontSize, boolean showExplorer,
                       String keyboardLayout, boolean typingSounds,
                       int templateOpacity, boolean turboMode) {
        this(fontFamily, fontSize, showExplorer, keyboardLayout, typingSounds,
                templateOpacity, turboMode, true);
    }

    public AppSettings {
        java.util.Objects.requireNonNull(editorAppearance);
        if (graphLayoutMode == null)
            throw new IllegalArgumentException("Graph layout mode is required");
        if (templateOpacity < 20 || templateOpacity > 100) {
            throw new IllegalArgumentException("Template opacity must be 20–100 percent");
        }
        if (fontFamily == null || fontFamily.isBlank()) {
            throw new IllegalArgumentException("Font family is required");
        }
        if (!keyboardLayout.equals("LATAM") && !keyboardLayout.equals("US")) {
            throw new IllegalArgumentException("Unsupported keyboard layout");
        }
        if (fontSize < 10 || fontSize > 36) {
            throw new IllegalArgumentException("Font size must be between 10 and 36");
        }
    }

    public static AppSettings load() { return load(STORE); }

    static AppSettings load(Preferences store) {
        String family = store.get("editor.font", FontResources.codeFamily());
        int size = Math.max(10, Math.min(36, store.getInt("editor.size", 16)));
        String layout = store.get("keyboard.layout", "LATAM");
        if (!layout.equals("LATAM") && !layout.equals("US")) {
            layout = "LATAM";
        }
        boolean legacyTypingSound = store.getBoolean("practice.typingSounds", false);
        return new AppSettings(family, size,
                store.getBoolean("explorer.visible", true),
                layout, store.getBoolean("practice.correctTypingSound", legacyTypingSound),
                Math.max(20, Math.min(100, store.getInt("editor.opacity", 70))),
                store.getBoolean("practice.turbo", false),
                store.getBoolean("practice.completionSound", true),
                store.getBoolean("practice.completionDialog", true),
                store.getBoolean("notice.readOnlyConsultation.v2", true),
                storedGraphMode(store), EditorAppearance.load(store),
                store.getBoolean("practice.errorTypingSound", legacyTypingSound));
    }

    private static GraphLayoutEngine.Mode storedGraphMode(Preferences store) {
        try {
            return GraphLayoutEngine.Mode.valueOf(
                    store.get("graph.layout.v2", DEFAULT_GRAPH_MODE.name()));
        } catch (IllegalArgumentException invalid) {
            return DEFAULT_GRAPH_MODE;
        }
    }

    public AppSettings withGraphLayoutMode(GraphLayoutEngine.Mode mode) {
        return new AppSettings(fontFamily, fontSize, showExplorer,
                keyboardLayout, typingSounds, templateOpacity, turboMode,
                completionSound, completionDialog, readOnlyNotice, mode, editorAppearance, errorTypingSound);
    }

    public AppSettings withLayout(String layout) {
        return new AppSettings(fontFamily, fontSize, showExplorer, layout,
                typingSounds, templateOpacity, turboMode, completionSound,
                completionDialog, readOnlyNotice, graphLayoutMode, editorAppearance, errorTypingSound);
    }

    public AppSettings withTurbo(boolean enabled) {
        return new AppSettings(fontFamily, fontSize, showExplorer,
                keyboardLayout, typingSounds, templateOpacity, enabled,
                completionSound, completionDialog, readOnlyNotice, graphLayoutMode, editorAppearance, errorTypingSound);
    }

    public AppSettings withCompletionDialog(boolean visible) {
        return new AppSettings(fontFamily, fontSize, showExplorer, keyboardLayout,
                typingSounds, templateOpacity, turboMode, completionSound,
                visible, readOnlyNotice, graphLayoutMode, editorAppearance, errorTypingSound);
    }

    public AppSettings withReadOnlyNotice(boolean enabled) {
        return new AppSettings(fontFamily, fontSize, showExplorer, keyboardLayout,
                typingSounds, templateOpacity, turboMode, completionSound,
                completionDialog, enabled, graphLayoutMode, editorAppearance, errorTypingSound);
    }

    public void save() { save(STORE); }

    void save(Preferences store) {
        store.put("editor.font", fontFamily);
        store.putInt("editor.size", fontSize);
        store.putBoolean("explorer.visible", showExplorer);
        store.put("keyboard.layout", keyboardLayout);
        // A downgrade cannot represent mixed preferences; prefer silence.
        store.putBoolean("practice.typingSounds", typingSounds && errorTypingSound);
        store.putBoolean("practice.correctTypingSound", typingSounds);
        store.putBoolean("practice.errorTypingSound", errorTypingSound);
        store.putInt("editor.opacity", templateOpacity);
        store.putBoolean("practice.turbo", turboMode);
        store.putBoolean("practice.completionSound", completionSound);
        store.putBoolean("practice.completionDialog", completionDialog);
        store.putBoolean("notice.readOnlyConsultation.v2", readOnlyNotice);
        // v2 intentionally does not inherit the older experimental GRID choice.
        // New and migrated installations start organized until explicitly changed.
        store.put("graph.layout.v2", graphLayoutMode.name());
        editorAppearance.save(store);
    }
}
