package org.firstinspires.ftc.teamcode.controllers;

/**
 * This interface will have the main functions of a controller
 * It will convert gamepad inputs into a standard type so that the driver and maniulater can take
 * those values and use them to move physicals arms or wheels.
 */
public interface IController {

    void update();
    /**
     * Returns the target direction of the robot in radians. this is for strafing only
     * @return target direction in radians
     */
    double getDriveDirection();

    /**
     * Will get the power at which the robot should drive based on the stick inputs of the gamepad.
     * @return target power at which the robot should drive. ranges from -1 to 1
     */
    double getDrivePower();

    /**
     * Returns the target power at which the robot will turn.
     * @return target power of turn. Range -1 to 1
     */
    double getTurnPower();

    /**
     * Returns the target power which the intake motor should run.
     * @return target power at which the intake motor should run. Range -1 to 1
     */
    double getIntakePower();

    /**
     * Returns the target power at which the spinner should run.
     * @return target power of spinner. Range -1 to 1
     */
    double getSpinPower();

    /**
     * Returns the dropper actions enum to control the actions of the dropper
     * @return
     */

    DropperActions getDropperAction();

    /**
     * Returns the intake actions enum to control the actions of the intake
     * @return
     */
    IntakeActions getIntakeAction();
}
