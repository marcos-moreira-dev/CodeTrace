package com.mmdev.codetrace.sound;

import com.mmdev.codetrace.lifecycle.RuntimeTempFiles;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.GZIPInputStream;
import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import javafx.scene.media.AudioClip;

/**
 * Short, local audio cues supplied by the user.
 *
 * The compact embedded WAVs are 8-bit samples at very low amplitude. Restore
 * them as louder PCM16 WAVs before passing them to JavaFX AudioClip. Never let
 * a missing audio device interfere with typing.
  * <p><strong>Engineering rationale.</strong> Keystroke feedback belongs to a disposable UI/audio service rather than to the Unicode comparison algorithm. The application can disable sound or fall back gracefully without altering which graphemes count as correct.</p>
*/
public final class TypingSounds implements AutoCloseable {
    private static final long MIN_GAP_NANOS = 55_000_000L;
    private final Cue correct = new Cue("tecla-correcta.wav.gz", 7.0, 0.9);
    private final Cue wrong = new Cue("tecla-error.wav.gz", 3.5, 0.8);
    private String failure;
    private boolean closed;

    public synchronized boolean play(boolean succeeded) {
        return play(succeeded, false);
    }

    /** Explicit previews do not change the live typing throttle. */
    public synchronized boolean preview(boolean succeeded) {
        return play(succeeded, true);
    }

    public synchronized String failureReason() { return failure; }

    private boolean play(boolean succeeded, boolean preview) {
        if (closed) return false;
        Cue cue = succeeded ? correct : wrong;
        if (!cue.initialize()) {
            failure = cue.failure;
            return false;
        }
        long now = System.nanoTime();
        if (!preview && cue.played && now - cue.lastPlay < MIN_GAP_NANOS) return true;
        try {
            cue.clip.play();
            if (!preview) {
                cue.lastPlay = now;
                cue.played = true;
            }
            return true;
        } catch (RuntimeException problem) {
            failure = problem.getMessage();
            return false;
        }
    }

    @Override
    public synchronized void close() {
        closed = true;
        correct.close();
        wrong.close();
    }

    private static final class Cue {
        final String resource;
        final double gain;
        final double volume;
        AudioClip clip;
        Path temporary;
        String failure;
        boolean initialized;
        boolean played;
        long lastPlay;

        Cue(String resource, double gain, double volume) {
            this.resource = resource;
            this.gain = gain;
            this.volume = volume;
        }

        boolean initialize() {
            if (initialized) return clip != null;
            initialized = true;
            try {
                temporary = normalizedWav(resource, gain);
                clip = new AudioClip(temporary.toUri().toString());
                clip.setVolume(volume);
                return true;
            } catch (IOException | UnsupportedAudioFileException | RuntimeException issue) {
                failure = issue.getMessage();
                close();
                return false;
            }
        }

        void close() {
            if (clip != null) {
                try { clip.stop(); }
                catch (RuntimeException issue) {
                    failure = issue.getMessage();
                    return; // decoder release is unconfirmed; keep file and clip
                }
                clip = null;
            }
            if (temporary != null) {
                try {
                    RuntimeTempFiles.shared().release(temporary);
                    temporary = null;
                } catch (IOException | RuntimeException issue) {
                    // Preserve the creation record for a later explicit retry.
                    failure = issue.getMessage();
                }
            }
        }
    }

    /**
     * Converts quiet unsigned 8-bit PCM WAVs to amplified signed 16-bit PCM.
     * Package-visible for a no-sound-device unit test.
     */
    static Path normalizedWav(String filename, double gain)
            throws IOException, UnsupportedAudioFileException {
        InputStream compressed = TypingSounds.class.getResourceAsStream("/sounds/" + filename);
        if (compressed == null) throw new IOException("Missing WAV sample " + filename);

        byte[] pcm8;
        float sampleRate;
        try (InputStream resource = compressed;
             GZIPInputStream unpacked = new GZIPInputStream(resource);
             BufferedInputStream buffered = new BufferedInputStream(unpacked);
             AudioInputStream audio = AudioSystem.getAudioInputStream(buffered)) {
            AudioFormat format = audio.getFormat();
            if (format.getChannels() != 1 || format.getSampleSizeInBits() != 8
                    || format.getEncoding() != AudioFormat.Encoding.PCM_UNSIGNED) {
                throw new IOException("Unexpected WAV sample format: " + format);
            }
            sampleRate = format.getSampleRate();
            pcm8 = audio.readAllBytes();
        }

        byte[] pcm16 = new byte[pcm8.length * 2];
        for (int i = 0; i < pcm8.length; i++) {
            int centered = (pcm8[i] & 0xff) - 128;
            int amplified = (int) Math.round(centered * 256.0 * gain);
            amplified = Math.max(-32768, Math.min(32767, amplified));
            pcm16[i * 2] = (byte) amplified;
            pcm16[i * 2 + 1] = (byte) (amplified >>> 8);
        }

        AudioFormat outputFormat = new AudioFormat(
                AudioFormat.Encoding.PCM_SIGNED, sampleRate, 16, 1,
                2, sampleRate, false);
        Path destination = RuntimeTempFiles.shared().create("cue-", ".wav");
        try (AudioInputStream sound = new AudioInputStream(
                new ByteArrayInputStream(pcm16), outputFormat, pcm8.length)) {
            AudioSystem.write(sound, AudioFileFormat.Type.WAVE, destination.toFile());
            return destination;
        } catch (IOException issue) {
            try { RuntimeTempFiles.shared().release(destination); }
            catch (IOException cleanup) { issue.addSuppressed(cleanup); }
            throw issue;
        }
    }
}
