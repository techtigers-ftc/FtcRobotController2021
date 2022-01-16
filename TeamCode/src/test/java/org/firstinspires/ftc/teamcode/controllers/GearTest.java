package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class GearTest {

    @Test
    public void testGearShift(){
        Gamepad gamepad = mock(Gamepad.class);
        DriverController driverController = new DriverController(gamepad);
        gamepad.left_stick_y= -1;
        driverController.update();

        assertEquals(1, driverController.getDrivePower());

        for (int i = 1; i < 100; i++) {
            gamepad.b = true;
            driverController.update();

            if (i%2 == 0){
                assertEquals(1, driverController.getDrivePower());
            }else {
                assertEquals(.25, driverController.getDrivePower());
            }
            gamepad.b = false;
        }
    }
}
