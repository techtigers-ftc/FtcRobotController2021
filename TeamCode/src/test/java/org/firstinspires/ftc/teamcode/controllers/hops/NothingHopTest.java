package org.firstinspires.ftc.teamcode.controllers.hops;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NothingHopTest {
    private void verifyZero(NothingHop hop) {
        for (int i = 0; i < 5; i++) {
            hop.update();
            assertEquals(0, hop.getDriveDirection());
            assertEquals(0, hop.getDrivePower());
            assertEquals(0, hop.getTurnPower());
            assertEquals(0, hop.getIntakePower());
            assertEquals(0, hop.getSpinPower());
            assertFalse(hop.isFinished());
        }
    }

    @Test
    @DisplayName("Run infinite")
    public void testRunInfinite() {
        NothingHop hop = new NothingHop();
        hop.start();

        verifyZero(hop);
    }

    @Test
    @DisplayName("Run one second")
    public void testRunOneSecond() throws InterruptedException {
        NothingHop hop = new NothingHop(1000);
        hop.start();

        verifyZero(hop);
        Thread.sleep(1000);

        hop.update();
        assertTrue(hop.isFinished());
    }
}
