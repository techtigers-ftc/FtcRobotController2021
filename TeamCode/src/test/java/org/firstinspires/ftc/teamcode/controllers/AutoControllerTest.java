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

    private void verifyMode(AutoController controller, FakeMode mode) {
        for (int i = 0; i < 5; i++) {
            double driveDirVal = Math.random();
            double drivePowVal = Math.random();
            double turnPowVal = Math.random();
            mode.driveDirection = driveDirVal;
            mode.drivePower = drivePowVal;
            mode.turnPower = turnPowVal;

            controller.update();
            assertEquals(driveDirVal, controller.getDriveDirection());
            assertEquals(drivePowVal, controller.getDrivePower());
            assertEquals(turnPowVal, controller.getTurnPower());
            assertEquals(0, controller.getIntakePower());
            assertEquals(0, controller.getSpinPower());
        }
    }

    @Test
    @DisplayName("Null Modes")
    public void testNullModes() {
        assertThrows(IllegalArgumentException.class, () -> {
            AutoController controller = new AutoController(null);
        });
    }

    @Test
    @DisplayName("Empty modes")
    public void testEmptyModes() {
        AutoController controller = new AutoController(new FakeMode[]{});
        this.verifyZero(controller);
    }

    @Test
    @DisplayName("One mode - infinite")
    public void testOneModeInfinite() {
        FakeMode mode = new FakeMode();
        AutoController controller = new AutoController(new FakeMode[]{mode});
        this.verifyMode(controller, mode);
    }

    @Test
    @DisplayName("One mode - finite")
    public void testOneModeFinite() {
        FakeMode mode = new FakeMode();
        AutoController controller = new AutoController(new FakeMode[]{mode});

        this.verifyMode(controller, mode);
        mode.finished = true;
        controller.update();

        this.verifyZero(controller);
    }
        @Test
        @DisplayName("Two modes - finite")
        public void testTwoModesFinite() {
            FakeMode[] modes = new FakeMode[]{new FakeMode(), new FakeMode()};
            AutoController controller = new AutoController(modes);

            this.verifyMode(controller, modes[0]);
            modes[0].finished = true;
            controller.update();

            this.verifyMode(controller, modes[1]);
            modes[1].finished = true;
            controller.update();

            this.verifyZero(controller);
        }
}
