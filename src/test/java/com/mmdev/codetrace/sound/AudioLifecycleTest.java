package com.mmdev.codetrace.sound;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AudioLifecycleTest {
    @Test void closedServicesCannotLazilyInitializeAgain() {
        var typing = new TypingSounds();
        var completion = new CompletionSound();
        typing.close();
        completion.close();
        assertFalse(typing.play(true));
        assertFalse(typing.preview(false));
        assertFalse(completion.play());
        typing.close();
        completion.close();
    }
}
