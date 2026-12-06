package com.codealpha.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void formatsServiceStatusMessage() {
        App app = new App();
        String result = app.buildMessage("pipeline", "PASSED");
        assertEquals("[PIPELINE] status: PASSED", result);
    }
}
