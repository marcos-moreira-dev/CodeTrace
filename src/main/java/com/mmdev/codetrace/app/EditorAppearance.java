package com.mmdev.codetrace.app;

import java.util.Objects;
import java.util.prefs.Preferences;

/** Persisted editor-only appearance, independent of the .ctrace archive. */
public record EditorAppearance(Theme theme, boolean delimiters, Mode mode, Accent accent) {
    public enum Theme {
        CLASSIC("CodeTrace clásico"), DARK("Oscuro"), NORD("Nord");
        private final String label;
        Theme(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    public enum Mode {
        SCOPE("Dentro del bloque"), ADJACENT("Junto al delimitador");
        private final String label;
        Mode(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    public enum Accent {
        AUTO("Según la paleta", "", ""), CYAN("Cian", "#087E91", "#88DDEE"),
        PURPLE("Morado", "#7138AF", "#D4B0FF"), GOLD("Dorado", "#916200", "#F4D477");
        private final String label;
        private final String light;
        private final String dark;
        Accent(String label, String light, String dark) {
            this.label = label; this.light = light; this.dark = dark;
        }
        public String hex(Theme theme) {
            if (this == AUTO) return theme == Theme.CLASSIC ? "#087E91" : "#EBCB8B";
            return theme == Theme.CLASSIC ? light : dark;
        }
        @Override public String toString() { return label; }
    }

    public static final EditorAppearance DEFAULT =
            new EditorAppearance(Theme.CLASSIC, true, Mode.SCOPE, Accent.AUTO);

    public EditorAppearance {
        Objects.requireNonNull(theme);
        Objects.requireNonNull(mode);
        Objects.requireNonNull(accent);
    }

    static EditorAppearance load(Preferences store) {
        return new EditorAppearance(
                read(Theme.class, store.get("editor.theme", ""), DEFAULT.theme),
                store.getBoolean("editor.delimiters", DEFAULT.delimiters),
                read(Mode.class, store.get("editor.delimiterMode", ""), DEFAULT.mode),
                read(Accent.class, store.get("editor.delimiterAccent", ""), DEFAULT.accent));
    }

    void save(Preferences store) {
        store.put("editor.theme", theme.name());
        store.putBoolean("editor.delimiters", delimiters);
        store.put("editor.delimiterMode", mode.name());
        store.put("editor.delimiterAccent", accent.name());
    }

    private static <E extends Enum<E>> E read(Class<E> type, String text, E fallback) {
        try { return Enum.valueOf(type, text); }
        catch (IllegalArgumentException invalid) { return fallback; }
    }
}
