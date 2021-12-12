package org.firstinspires.ftc.teamcode.controllers.hops;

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
        assertFalse(mode.isFinished());
        Thread.sleep(1200);
        assertTrue(mode.isFinished());


    }
    @Test
    public void testDeadReckonTurnTest() throws InterruptedException {
        DeadReckonTurn mode = new DeadReckonTurn(1,1000);
        mode.start();

        for (int i = 0; i < 10; i++) {
            assertEquals(mode.getTurnPower(), 1);
            assertFalse(    mode.isFinished());
            Thread.sleep(100);

        }
        assertTrue(mode.isFinished());


    }
}

