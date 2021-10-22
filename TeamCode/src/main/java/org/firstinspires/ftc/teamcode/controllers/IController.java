package org.firstinspires.ftc.teamcode.controllers;

/**
 * This interface will have the main functions of a controller
 * It will convert gamepad inputs into a standard type so that the driver and maniulater can take
 * those values and use them to move physicals arms or wheels.
 */
public interface IController {

    public void update();
    /**
     * Returns the target direction of the robot in radians. this is for strafing only
     * @return target direction in raidans
     */
    public double getDriveDirection();

    /**
     * Will get the power at which the robot should drive based on the stick inputs of the gamepad.
     * @return target power at which the robot should drive. ranges from -1 to 1
     */
    public double getDrivePower();

    /**
     * Returns the target power at which the robot will turn.
     * @return target power of turn. Range -1 to 1
     */
    public double getTurnPower();

}
