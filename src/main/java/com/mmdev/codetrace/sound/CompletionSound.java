package com.mmdev.codetrace.sound;

import com.mmdev.codetrace.lifecycle.RuntimeTempFiles;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import javafx.scene.media.AudioClip;

/**
 * Per-file success cue. Loaded lazily, kept separate from the typing samples,
 * and extracted to a temporary file so it also works from a packaged JAR.
  * <p><strong>Engineering rationale.</strong> Completion feedback is an optional effect triggered by a transition in typing state, never a condition for marking an exercise finished. Audio playback failures must not affect the progress model or stop the user from continuing.</p>
*/
public final class CompletionSound implements AutoCloseable {
    private AudioClip clip;
    private Path temporary;
    private boolean initialized;
    private boolean closed;
    private String failure;

    public synchronized boolean play() {
        if (closed) return false;
        if (!initialized) initialize();
        if (clip == null) return false;
        try {
            clip.play();
            return true;
        } catch (RuntimeException problem) {
            failure = problem.getMessage();
            return false;
        }
    }

    public synchronized String failureReason() {
        return failure;
    }

    @Override
    public synchronized void close() {
        closed = true;
        if (clip != null) {
            try { clip.stop(); }
            catch (RuntimeException problem) {
                failure = problem.getMessage();
                return; // do not delete a file if stopping its consumer failed
            }
            clip = null;
        }
        if (temporary != null) {
            try {
                RuntimeTempFiles.shared().release(temporary);
                temporary = null;
            } catch (IOException | RuntimeException problem) {
                // Preserve the creation record if the decoder holds the file.
                failure = problem.getMessage();
            }
        }
    }

    private void initialize() {
        initialized = true;
        try (InputStream source = getClass().getResourceAsStream("/sounds/success.mp3")) {
            if (source == null) throw new IOException("Missing completion sound");
            temporary = RuntimeTempFiles.shared().create("success-", ".mp3");
            try {
                // Write into the exact registered file; do not replace its identity.
                try (var output = Files.newOutputStream(temporary)) {
                    source.transferTo(output);
                }
                clip = new AudioClip(temporary.toUri().toString());
                clip.setVolume(0.9);
            } catch (IOException | RuntimeException problem) {
                close();
                throw problem;
            }
        } catch (IOException | RuntimeException problem) {
            failure = problem.getMessage();
            clip = null;
        }
    }
}
