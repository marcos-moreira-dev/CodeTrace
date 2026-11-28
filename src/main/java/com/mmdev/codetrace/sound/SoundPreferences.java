package com.mmdev.codetrace.sound;

import java.util.prefs.Preferences;

/** Persistent audio options, independent of the current practice session. */
public record SoundPreferences(boolean confirmations, boolean warnings, int volume) {
    private static final Preferences STORE =
            Preferences.userNodeForPackage(SoundPreferences.class);
    private static volatile SoundPreferences current = load();

    public SoundPreferences {
        volume = Math.max(0, Math.min(100, volume));
    }

    private static SoundPreferences load() {
        try {
            return new SoundPreferences(STORE.getBoolean("confirmations", true),
                    STORE.getBoolean("warnings", true), STORE.getInt("volume", 65));
        } catch (RuntimeException unavailable) {
            return new SoundPreferences(true, true, 65);
        }
    }

    public static SoundPreferences current() { return current; }

    public double gain() { return volume / 100.0; }

    public boolean allows(NotificationSounds.Cue cue) {
        return volume > 0 && switch (cue) {
            case INFO, SUCCESS -> confirmations;
            case WARNING, ERROR -> warnings;
        };
    }

    public void save() {
        current = this;
        try {
            STORE.putBoolean("confirmations", confirmations);
            STORE.putBoolean("warnings", warnings);
            STORE.putInt("volume", volume);
        } catch (RuntimeException unavailable) {
            // Audio settings remain usable for the running application.
        }
    }
}
