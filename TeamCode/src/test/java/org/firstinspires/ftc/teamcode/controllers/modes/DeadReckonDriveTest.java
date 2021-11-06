package org.firstinspires.ftc.teamcode.controllers.modes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DeadReckonDriveTest {

    @Test
    public void testStopAfterTimeExpires() throws InterruptedException {
        DeadReckonDrive mode = new DeadReckonDrive(0,0,1000);
        mode.start();
        assertTrue(!mode.isFinished());
        Thread.sleep(1200);
        assertTrue(mode.isFinished());


    }
    @Test
    public void testDeadReckonDrive() throws InterruptedException {
        DeadReckonDrive mode = new DeadReckonDrive(1,10,1000);
        mode.start();
        assertEquals(mode.getDriveDirection(), 10);
        assertEquals(mode.getDrivePower(), 1);
        assertTrue(!mode.isFinished());
        Thread.sleep(100);

        assertEquals(mode.getDriveDirection(), 10);
        assertEquals(mode.getDrivePower(), 1);
        assertTrue(!mode.isFinished());
        Thread.sleep(100);

        assertEquals(mode.getDriveDirection(), 10);
        assertEquals(mode.getDrivePower(), 1);
        assertTrue(!mode.isFinished());
        Thread.sleep(100);

        assertEquals(mode.getDriveDirection(), 10);
        assertEquals(mode.getDrivePower(), 1);
        assertTrue(!mode.isFinished());
        Thread.sleep(800);
        assertTrue(mode.isFinished());


    }
}
