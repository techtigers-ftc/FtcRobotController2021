package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

/**
 * Takes inputs from a gamepad and converts them into a standard format that the driver and manipulators can read
 */
public class DefaultController implements IController {

    private Gamepad gamepad;
    private float direction;
    private float power;
    private float turnPower;

    public DefaultController(Gamepad gamepad){
        /**
         * Sets up the gamepad
         */
        this.gamepad = gamepad;
    }


    public void update(){
        /**
         * Does all the math and sets class atributes according to the gamepad
         */

        // sets direction to the angle formed in the triangle made by the x and y of the stiks
        //Inverted from y/x to x/y so that the 0 points forward as it would face to the right in y/x
        this.direction = (float) Math.atan2(gamepad.left_stick_x,gamepad.left_stick_y);

        //power is the hypotenuse of the triangle made by the x and y of the left stick
        this.power = (float) Math.hypot(gamepad.left_stick_x, gamepad.left_stick_y);

        //this is the speed of the orientation turn, just plain right stick x
        this.turnPower = (float) gamepad.right_stick_x;

    }

    /**
     * getter for the drive direction
     * @return drive direction
     */
    public float getDriveDirection() {
        if (gamepad.left_stick_x == 0){
            return 0;
        }
        if (this.direction <= 0){
            return (float) ((float) (Math.PI - Math.abs(this.direction)) + Math.PI);
        }
        System.out.println(Math.toDegrees(this.direction));
        return this.direction;
    }

    /**
     * getter for drive power
     * @return drive power
     */
    public float getDrivePower() {
        return this.power;
    }

    /**
     * getter for turn power
     * @return turn power
     */
    public float getTurnPower() {
        return this.turnPower;
    }
}
