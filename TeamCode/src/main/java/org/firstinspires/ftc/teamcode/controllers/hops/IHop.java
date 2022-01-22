package org.firstinspires.ftc.teamcode.controllers.hops;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;

/**
 * Interface for a step passed to the controller
 */
public interface IHop {
    /**
     * Allows hop to initialize itself
     */
    void start();

    /**
     * Tells you if hop has finished executing
     * @return True if finished, false otherwise
     */
    boolean isFinished();

    /**
     * Allows the hop to update internal parameters
     */
    void update();

    /**
     * Returns the target direction of the robot in radians. this is for strafing only
     * @return target direction in raidans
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

    DropperActions getDropperActions();

    IntakeActions getIntakeActions();
}
