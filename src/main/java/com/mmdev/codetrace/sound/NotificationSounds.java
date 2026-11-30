package com.mmdev.codetrace.sound;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import javafx.scene.media.AudioClip;

/** Short original tones for significant UI events, not typing or media playback. */
public final class NotificationSounds {
    public enum Cue {
        SUCCESS(new double[]{523.25, 783.99}, 105),
        INFO(new double[]{659.25}, 135),
        WARNING(new double[]{440.0, 440.0}, 115),
        ERROR(new double[]{392.0, 261.63}, 145);

        final double[] frequencies;
        final int noteMillis;
        Cue(double[] frequencies, int noteMillis) {
            this.frequencies = frequencies;
            this.noteMillis = noteMillis;
        }
    }

    private static final int RATE = 22050;
    private static final long MIN_GAP = 250_000_000L;
    private static final EnumMap<Cue, AudioClip> clips = new EnumMap<>(Cue.class);
    private static long lastPlay;
    private static AudioClip active;

    private NotificationSounds() {}

    public static synchronized boolean play(Cue cue) {
        SoundPreferences settings = SoundPreferences.current();
        if (!settings.allows(cue)) return true;
        long now = System.nanoTime();
        if (now - lastPlay < MIN_GAP && cue != Cue.ERROR) return true;
        lastPlay = now;
        return playAt(cue, settings.gain());
    }

    /** Previews honor the draft volume, not the saved notification switches. */
    public static synchronized boolean preview(Cue cue, int volume) {
        return playAt(cue, Math.max(0, Math.min(100, volume)) / 100.0);
    }

    private static boolean playAt(Cue cue, double gain) {
        try {
            if (active != null) active.stop();
            if (gain == 0) return true;
            AudioClip clip = clips.get(cue);
            if (clip == null) {
                Path sample = Files.createTempFile("codetrace-notification-", ".wav");
                try {
                    Files.write(sample, wav(cue));
                    clip = new AudioClip(sample.toUri().toString());
                    sample.toFile().deleteOnExit();
                    clips.put(cue, clip);
                } catch (IOException | RuntimeException failure) {
                    Files.deleteIfExists(sample);
                    return false;
                }
            }
            active = clip;
            clip.play(gain * 0.75);
            return true;
        } catch (IOException | RuntimeException unavailable) {
            // An unavailable sound device must never interrupt a dialog or saving.
            return false;
        }
    }

    /** Original PCM16 mono WAV with a smooth attack and release; no external assets. */
    static byte[] wav(Cue cue) {
        int note = RATE * cue.noteMillis / 1000;
        int gap = RATE * 30 / 1000;
        int count = cue.frequencies.length * note + (cue.frequencies.length - 1) * gap;
        ByteBuffer data = ByteBuffer.allocate(44 + count * 2).order(ByteOrder.LITTLE_ENDIAN);
        data.put("RIFF".getBytes(StandardCharsets.US_ASCII)).putInt(36 + count * 2);
        data.put("WAVEfmt ".getBytes(StandardCharsets.US_ASCII)).putInt(16);
        data.putShort((short) 1).putShort((short) 1).putInt(RATE).putInt(RATE * 2);
        data.putShort((short) 2).putShort((short) 16);
        data.put("data".getBytes(StandardCharsets.US_ASCII)).putInt(count * 2);
        for (int n = 0; n < cue.frequencies.length; n++) {
            for (int i = 0; i < note; i++) {
                double t = i / (double) RATE;
                double envelope = Math.min(1.0, Math.min(i / (RATE * .012),
                        (note - 1 - i) / (RATE * .045)));
                double phase = 2 * Math.PI * cue.frequencies[n] * t;
                double wave = Math.sin(phase) + .12 * Math.sin(phase * 2);
                data.putShort((short) Math.round(9000 * envelope * wave));
            }
            if (n + 1 < cue.frequencies.length)
                for (int i = 0; i < gap; i++) data.putShort((short) 0);
        }
        return data.array();
    }
}
