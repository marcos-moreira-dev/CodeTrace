package com.mmdev.codetrace.app;

import java.util.UUID;
import java.util.prefs.Preferences;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EditorAppearanceTest {
    @Test void settingsRoundTripAndInvalidValuesFallBack() throws Exception {
        Preferences isolated = Preferences.userRoot().node(
                "codetrace-test-appearance-" + UUID.randomUUID());
        try {
            assertEquals(EditorAppearance.DEFAULT, EditorAppearance.load(isolated));
            var configured = new EditorAppearance(EditorAppearance.Theme.NORD, false,
                    EditorAppearance.Mode.ADJACENT, EditorAppearance.Accent.PURPLE);
            configured.save(isolated);
            assertEquals(configured, EditorAppearance.load(isolated));
            isolated.put("editor.theme", "unknown-theme");
            assertEquals(EditorAppearance.Theme.CLASSIC, EditorAppearance.load(isolated).theme());
        } finally {
            isolated.removeNode();
        }
    }

    @Test void settingsCopiesPreserveAppearance() {
        var appearance = new EditorAppearance(EditorAppearance.Theme.DARK, true,
                EditorAppearance.Mode.ADJACENT, EditorAppearance.Accent.GOLD);
        var settings = new AppSettings("Monospace", 18, true, "LATAM", false,
                70, false, true, true, true, AppSettings.DEFAULT_GRAPH_MODE, appearance);
        assertEquals(appearance, settings.withLayout("US").editorAppearance());
        assertEquals(appearance, settings.withTurbo(true).editorAppearance());
        assertEquals(appearance, settings.withCompletionDialog(false).editorAppearance());
        assertEquals(appearance, settings.withReadOnlyNotice(false).editorAppearance());
        assertEquals(appearance, settings.withGraphLayoutMode(AppSettings.DEFAULT_GRAPH_MODE).editorAppearance());
    }
}
