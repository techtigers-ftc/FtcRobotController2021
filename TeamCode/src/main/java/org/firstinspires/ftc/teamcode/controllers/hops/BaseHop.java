package org.firstinspires.ftc.teamcode.controllers.hops;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;

public class BaseHop implements IHop {
    /**
     * Allows hop to initialize itself
     */
    @Override
    public void start() {

    }

    /**
     * Tells you if hop has finished executing
     *
     * @return True if finished, false otherwise
     */
    @Override
    public boolean isFinished() {
        return false;
    }

    /**
     * Allows the hop to update internal parameters
     */
    @Override
    public void update() {

    }

    /**
     * Returns the target direction of the robot in radians. this is for strafing only
     *
     * @return target direction in raidans
     */
    @Override
    public double getDriveDirection() {
        return 0;
    }

    /**
     * Will get the power at which the robot should drive based on the stick inputs of the gamepad.
     *
     * @return target power at which the robot should drive. ranges from -1 to 1
     */
    @Override
    public double getDrivePower() {
        return 0;
    }

    /**
     * Returns the target power at which the robot will turn.
     *
     * @return target power of turn. Range -1 to 1
     */
    @Override
    public double getTurnPower() {
        return 0;
    }

    /**
     * Returns the target power which the intake motor should run.
     *
     * @return target power at which the intake motor should run. Range -1 to 1
     */
    @Override
    public double getIntakePower() {
        return 0;
    }

    /**
     * Returns the target power at which the spinner should run.
     *
     * @return target power of spinner. Range -1 to 1
     */
    @Override
    public double getSpinPower() {
        return 0;
    }

    @Override
    public DropperActions getDropperActions() {
        return DropperActions.NONE;
    }

    @Override
    public IntakeActions getIntakeActions() {
        return IntakeActions.NONE;
    }
}

