package org.firstinspires.ftc.teamcode.controllers.hops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DeadReckonDriveTest {

    @Test
    public void testStopAfterTimeExpires() throws InterruptedException {
        DeadReckonDrive hop = new DeadReckonDrive(0,0,1000);
        hop.start();
        assertFalse(hop.isFinished());
        Thread.sleep(1200);
        assertTrue(hop.isFinished());


    }
    @Test
    public void testDeadReckonDrive() throws InterruptedException {
        DeadReckonDrive hop = new DeadReckonDrive(1,10,1000);
        hop.start();


        for (int i = 0; i < 10; i++) {

            assertEquals(hop.getDriveDirection(), 10);
            assertEquals(hop.getDrivePower(), 1);
            assertFalse(hop.isFinished());
            Thread.sleep(100);
        }
        assertTrue(hop.isFinished());
    }
}
