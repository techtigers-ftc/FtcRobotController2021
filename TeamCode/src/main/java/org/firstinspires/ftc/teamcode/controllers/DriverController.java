package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.Range;

/**
 * Takes inputs from a gamepad and converts them into a standard format that the driver and manipulators can read
 */
public class DriverController implements IController {

    private Gamepad gamepad;
    private double driveDirection;
    private double drivePower;
    private double turnPower;
    private double intakePower;
    private double spinPower;
    private DropperActions dropperActions;
    private int gear;
    private double[] gears;
    private boolean bPressed;

    /**
     * Sets up the gamepad
     */
    public DriverController(Gamepad gamepad){
        if (gamepad == null){
            throw new IllegalArgumentException("Invalid Gamepad (arg 1)");
        }

        this.gamepad = gamepad;
        this.gear = 1;
        this.gears = new double[] {1, 0.7};
        this.bPressed = false;
    }

    /**
     * Does all the math and sets class atributes according to the gamepad
     */
    public void update(){


        // sets direction to the angle formed in the triangle made by the x and y of the sticks
        //Inverted from y/x to x/y so that the 0 points forward as it would face to the right in y/x
        double y = -1*(gamepad.left_stick_y);
        double actualDir = Math.atan2(y,-gamepad.left_stick_x);
        this.driveDirection = (actualDir+ Math.PI*2)%(Math.PI*2);

        //power is the hypotenuse of the triangle made by the x and y of the left stick
        this.drivePower = Range.clip(Math.hypot(gamepad.left_stick_x, gamepad.left_stick_y), -1,1);

        //this is the speed of the orientation turn, just plain right stick x
        this.turnPower = (y < 0)? -gamepad.right_stick_x : gamepad.right_stick_x;

        if (gamepad.b && !bPressed){
            int numOfGears = gears.length;
            gear = gear%numOfGears + 1;
            bPressed = true;
        } else if (bPressed && !gamepad.b){
            bPressed = false;
        }

        this.spinPower = 0.6 * ((gamepad.left_bumper?-1:0) + (gamepad.right_bumper?1:0));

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
        return this.drivePower * gears[gear - 1];
    }

    /**
     * getter for turn power
     * @return turn power
     */
    public double getTurnPower() {
        return this.turnPower * gears[gear - 1];
    }

    @Override
    public double getIntakePower() {
        return 0;
    }

    @Override
    public double getSpinPower() {
        return this.spinPower;
    }

    @Override
    public DropperActions getDropperAction() {
        return DropperActions.NONE;
    }

    @Override
    public IntakeActions getIntakeAction() {
        return IntakeActions.NONE;
    }
}
