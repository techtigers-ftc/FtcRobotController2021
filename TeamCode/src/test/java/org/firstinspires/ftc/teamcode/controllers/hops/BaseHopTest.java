package org.firstinspires.ftc.teamcode.controllers.hops;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BaseHopTest {

    private void verifyZero(BaseHop hop) {
        for (int i = 0; i < 5; i++) {
            hop.update();
            assertEquals(0, hop.getDriveDirection());
            assertEquals(0, hop.getDrivePower());
            assertEquals(0, hop.getTurnPower());
            assertFalse(hop.isFinished());
        }
    }

    @Test
    @DisplayName("Test Base")
    public void testBaseClass() {
        BaseHop hop = new BaseHop();
        hop.start();
        verifyZero(hop);
    }
}
