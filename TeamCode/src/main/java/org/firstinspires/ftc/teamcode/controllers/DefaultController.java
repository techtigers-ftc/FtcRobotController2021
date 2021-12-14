package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.Range;

/**
 * Takes inputs from a gamepad and converts them into a standard format that the driver and manipulators can read
 */
public class DefaultController implements IController {

    private Gamepad gamepad;
    private double driveDirection;
    private double drivePower;
    private double turnPower;
    private double intakePower;
    private double spinPower;
    private DropperActions slideAction;

    /**
     * Sets up the gamepad
     */
    public DefaultController(Gamepad gamepad){

        this.gamepad = gamepad;
    }

    /**
     * Does all the math and sets class atributes according to the gamepad
     */
    public void update(){


        // sets direction to the angle formed in the triangle made by the x and y of the stiks
        //Inverted from y/x to x/y so that the 0 points forward as it would face to the right in y/x
        double y = -1*(gamepad.left_stick_y);
        double actualDir = Math.atan2(y,gamepad.left_stick_x);
        this.driveDirection = (actualDir+ Math.PI*2)%(Math.PI*2);

        //power is the hypotenuse of the triangle made by the x and y of the left stick
        this.drivePower = Range.clip(Math.hypot(gamepad.left_stick_x, gamepad.left_stick_y), -1,1);

        //this is the speed of the orientation turn, just plain right stick x
        this.turnPower = gamepad.right_stick_x;

        this.intakePower = -gamepad.left_trigger + gamepad.right_trigger;

        // If left and right bumpers are pressed or left and right bumpers are not pressed, return 0.
        // Otherwise, left bumper is -1, right bumper is 1.
        this.spinPower = (gamepad.left_bumper?-1:0) + (gamepad.right_bumper?1:0);

        if (gamepad.b){
            // TODO: review and fix
           // this.slideAction = DropperActions.GOTO_0;

        } else if (gamepad.dpad_down){
            // TODO: review and fix
           // this.slideAction = DropperActions.MOVE_DOWN;

        } else if (gamepad.dpad_up){
            // TODO: review and fix
            //this.slideAction = DropperActions.MOVE_UP;

        } else if (gamepad.y){
            this.slideAction = DropperActions.GOTO_3;

        } else if (gamepad.x){
            this.slideAction = DropperActions.GOTO_2;

        } else if (gamepad.a){
            this.slideAction = DropperActions.GOTO_1;

        } else if (gamepad.dpad_right){
            this.slideAction = DropperActions.DROP;

        } else {
            this.slideAction = DropperActions.NONE;
        }

    }

    /**
     * getter for the drive direction
     * @return drive direction
     */
    public double getDriveDirection() {
        return this.driveDirection;
    }

    /**
     * getter for drive power
     * @return drive power
     */
    public double getDrivePower() {
        return this.drivePower;
    }

    /**
     * getter for turn power
     * @return turn power
     */
    public double getTurnPower() {
        return this.turnPower;
    }

    @Override
    public double getIntakePower() {
        return this.intakePower;
    }

    @Override
    public double getSpinPower() {
        return this.spinPower;
    }

    public DropperActions getDropperAction() {
        return this.slideAction;
    }

    @Override
    public IntakeActions getIntakeAction() {
        return null;
    }
}
