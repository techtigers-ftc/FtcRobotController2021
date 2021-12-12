package org.firstinspires.ftc.teamcode.controllers.hops;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BaseModeTest {

    private void verifyZero(BaseHop mode) {
        for (int i = 0; i < 5; i++) {
            mode.update();
            assertEquals(0, mode.getDriveDirection());
            assertEquals(0, mode.getDrivePower());
            assertEquals(0, mode.getTurnPower());
            assertFalse(mode.isFinished());
        }
    }

    @Test
    @DisplayName("Test Base")
    public void testBaseClass() {
        BaseHop mode = new BaseHop();
        mode.start();
        verifyZero(mode);
    }
}
