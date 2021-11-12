package org.firstinspires.ftc.teamcode.controllers.modes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RunIntakeTest {

    @Test
    public void testStopAfterTimeExpires() throws InterruptedException {
        RunIntake mode = new RunIntake(1,1000);
        mode.start();
        assertFalse(mode.isFinished());
        Thread.sleep(1200);
        assertTrue(mode.isFinished());

    }

    @Test
    public void testRunIntake() throws InterruptedException {
        RunIntake mode = new RunIntake(1,1000);
        mode.start();


        for (int i = 0; i < 10; i++) {

            assertEquals(1, mode.getIntakePower());
            assertFalse(mode.isFinished());
            Thread.sleep(100);
        }
        assertTrue(mode.isFinished());
    }
}
