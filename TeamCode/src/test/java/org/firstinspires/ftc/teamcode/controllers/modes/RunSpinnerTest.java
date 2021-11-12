package org.firstinspires.ftc.teamcode.controllers.modes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RunSpinnerTest {

    @Test
    public void testStopAfterTimeExpires() throws InterruptedException {
        RunSpinner mode = new RunSpinner(1,1000);
        mode.start();
        assertFalse(mode.isFinished());
        Thread.sleep(1200);
        assertTrue(mode.isFinished());


    }
    @Test
    public void testRunSpinner() throws InterruptedException {
        RunSpinner mode = new RunSpinner(1,1000);
        mode.start();


        for (int i = 0; i < 10; i++) {

            assertEquals(1, mode.getSpinPower());
            assertFalse(mode.isFinished());
            Thread.sleep(100);
        }
        assertTrue(mode.isFinished());
    }
}
