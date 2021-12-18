package org.firstinspires.ftc.teamcode.controllers;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AutoControllerTest {

    private void verifyZero(AutoController controller) {
        for (int i = 0; i < 5; i++) {
            controller.update();
            assertEquals(0, controller.getDriveDirection());
            assertEquals(0, controller.getDrivePower());
            assertEquals(0, controller.getTurnPower());
            assertEquals(0, controller.getIntakePower());
            assertEquals(0, controller.getSpinPower());
        }
    }

    private void verifyHop(AutoController controller, FakeHop hop) {
        for (int i = 0; i < 5; i++) {
            double driveDirVal = Math.random();
            double drivePowVal = Math.random();
            double turnPowVal = Math.random();
            hop.driveDirection = driveDirVal;
            hop.drivePower = drivePowVal;
            hop.turnPower = turnPowVal;

            controller.update();
            assertEquals(driveDirVal, controller.getDriveDirection());
            assertEquals(drivePowVal, controller.getDrivePower());
            assertEquals(turnPowVal, controller.getTurnPower());
            assertEquals(0, controller.getIntakePower());
            assertEquals(0, controller.getSpinPower());
        }
    }

    @Test
    @DisplayName("Null Hops")
    public void testNullHops() {
        assertThrows(IllegalArgumentException.class, () -> {
            AutoController controller = new AutoController(null);
        });
    }

    @Test
    @DisplayName("Empty hops")
    public void testEmptyHops() {
        AutoController controller = new AutoController(new FakeHop[]{});
        this.verifyZero(controller);
    }

    @Test
    @DisplayName("One hop - infinite")
    public void testOneHopInfinite() {
        FakeHop hop = new FakeHop();
        AutoController controller = new AutoController(new FakeHop[]{hop});
        this.verifyHop(controller, hop);
    }

    @Test
    @DisplayName("One hop - finite")
    public void testOneHopFinite() {
        FakeHop hop = new FakeHop();
        AutoController controller = new AutoController(new FakeHop[]{hop});

        this.verifyHop(controller, hop);
        hop.finished = true;
        controller.update();

        this.verifyZero(controller);
    }
        @Test
        @DisplayName("Two hops - finite")
        public void testTwoHopsFinite() {
            FakeHop[] hops = new FakeHop[]{new FakeHop(), new FakeHop()};
            AutoController controller = new AutoController(hops);

            this.verifyHop(controller, hops[0]);
            hops[0].finished = true;
            controller.update();

            this.verifyHop(controller, hops[1]);
            hops[1].finished = true;
            controller.update();

            this.verifyZero(controller);
        }
}
