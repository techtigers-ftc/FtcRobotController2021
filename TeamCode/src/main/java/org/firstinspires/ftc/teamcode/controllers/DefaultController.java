package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

/**
 *
 */
public class DefaultController implements IController {

    private Gamepad gamepad;
    private float direction;
    private float power;
    private float turnPower;

    public DefaultController(Gamepad gamepad){
        this.gamepad = gamepad;
    }


    public void update(){
        this.direction = (float) Math.atan2(gamepad.left_stick_x,gamepad.left_stick_y);
        this.power = (float) Math.hypot(gamepad.left_stick_x, gamepad.left_stick_y);
        this.turnPower = (float) gamepad.right_stick_x;

    }

    public float getDriveDirection() {
        if (gamepad.left_stick_x == 0){
            return 0;
        }
        return this.direction;
    }

    public float getDrivePower() {
        return this.power;
    }

    public float getTurnPower() {
        return this.turnPower;
    }
}
