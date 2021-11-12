package org.firstinspires.ftc.teamcode.controllers.modes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RunSpinnerTest {

    @Test
    public void testStopAfterTimeExpires() throws InterruptedException {
        DeadReckonDrive mode = new DeadReckonDrive(0,0,1000);
        mode.start();
        assertFalse(mode.isFinished());
        Thread.sleep(1200);
        assertFalse(mode.isFinished());


    }
    @Test
    public void testRunSpinner() throws InterruptedException {
        DeadReckonDrive mode = new DeadReckonDrive(1,10,1000);
        mode.start();


        for (int i = 0; i < 10; i++) {

            assertEquals(mode.getIntakePower(), 10);
            assertEquals(mode.getDrivePower(), 1);
            assertFalse(mode.isFinished());
            Thread.sleep(100);
        }
        assertTrue(mode.isFinished());
    }
}
