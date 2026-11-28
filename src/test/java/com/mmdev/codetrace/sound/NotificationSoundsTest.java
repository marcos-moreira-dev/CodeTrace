package com.mmdev.codetrace.sound;

import java.io.ByteArrayInputStream;
import java.util.Arrays;
import javax.sound.sampled.AudioSystem;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NotificationSoundsTest {
    @Test
    void eachCueIsDistinctShortAndReadableWithoutAudioDevice() throws Exception {
        byte[] previous = null;
        for (var cue : NotificationSounds.Cue.values()) {
            byte[] wav = NotificationSounds.wav(cue);
            assertFalse(Arrays.equals(previous, wav));
            previous = wav;
            try (var audio = AudioSystem.getAudioInputStream(new ByteArrayInputStream(wav))) {
                assertEquals(22050f, audio.getFormat().getSampleRate());
                assertEquals(16, audio.getFormat().getSampleSizeInBits());
                assertEquals(1, audio.getFormat().getChannels());
                assertTrue(audio.getFrameLength() > 0);
                assertTrue(audio.getFrameLength() < 22050);
                byte[] pcm = audio.readAllBytes();
                assertTrue(Arrays.mismatch(pcm, new byte[pcm.length]) >= 0);
                assertEquals(0, pcm[0]);
                assertEquals(0, pcm[pcm.length - 1]);
            }
        }
    }

    @Test
    void preferencesRespectGroupsAndMute() {
        var quiet = new SoundPreferences(true, true, 0);
        assertFalse(quiet.allows(NotificationSounds.Cue.ERROR));
        var warningsOnly = new SoundPreferences(false, true, 65);
        assertTrue(warningsOnly.allows(NotificationSounds.Cue.WARNING));
        assertFalse(warningsOnly.allows(NotificationSounds.Cue.SUCCESS));
        assertEquals(0.65, warningsOnly.gain(), 0.0001);
        assertEquals(100, new SoundPreferences(true, true, 200).volume());
    }
}
