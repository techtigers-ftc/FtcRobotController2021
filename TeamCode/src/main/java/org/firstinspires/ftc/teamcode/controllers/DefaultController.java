package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

public class DefaultController implements IController {

    private Gamepad gamepad;

    public DefaultController(Gamepad gamepad){
        this.gamepad = gamepad;
    }

    public float computeDirection() {
        if (gamepad.left_stick_x == 0){
            return 0;
        }
        double robotAngle = Math.atan2(gamepad.left_stick_y,gamepad.left_stick_x);

        return (float) robotAngle;
    }

    public float computePower() {
        return 0;
    }
}
