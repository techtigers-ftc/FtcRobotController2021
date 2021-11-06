package org.firstinspires.ftc.teamcode.controllers.modes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DeadReckonTurnTest {

    @Test
    public void testStopAfterTimeExpires() throws InterruptedException {
        DeadReckonTurn mode = new DeadReckonTurn(1,1000);
        mode.start();
        assertTrue(!mode.isFinished());
        Thread.sleep(1200);
        assertTrue(mode.isFinished());


    }
    @Test
    public void testDeadReckonDrive() throws InterruptedException {
        DeadReckonTurn mode = new DeadReckonTurn(1,1000);
        mode.start();
        assertEquals(mode.getTurnPower(), 1);
        assertTrue(!mode.isFinished());
        Thread.sleep(100);

        assertEquals(mode.getTurnPower(), 1);
        assertTrue(!mode.isFinished());
        Thread.sleep(100);

        assertEquals(mode.getTurnPower(), 1);
        assertTrue(!mode.isFinished());
        Thread.sleep(100);

        assertEquals(mode.getTurnPower(), 1);
        assertTrue(!mode.isFinished());
        Thread.sleep(800);
        assertTrue(mode.isFinished());


    }
}

