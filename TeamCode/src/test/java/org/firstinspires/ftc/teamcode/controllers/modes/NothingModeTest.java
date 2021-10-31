package org.firstinspires.ftc.teamcode.controllers.modes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NothingModeTest {
    private void verifyZero(NothingMode mode) {
        for (int i = 0; i < 5; i++) {
            mode.update();
            assertEquals(0, mode.getDriveDirection());
            assertEquals(0, mode.getDrivePower());
            assertEquals(0, mode.getTurnPower());
            assertEquals(0, mode.getIntakePower());
            assertEquals(0, mode.getSpinPower());
            assertFalse(mode.isFinished());
        }
    }

    @Test
    @DisplayName("Run infinite")
    public void testRunInfinite() {
        NothingMode mode = new NothingMode();
        mode.start();

        verifyZero(mode);
    }

    @Test
    @DisplayName("Run one second")
    public void testRunOneSecond() throws InterruptedException {
        NothingMode mode = new NothingMode(1000);
        mode.start();

        verifyZero(mode);
        Thread.sleep(1000);

        mode.update();
        assertTrue(mode.isFinished());
    }
}
