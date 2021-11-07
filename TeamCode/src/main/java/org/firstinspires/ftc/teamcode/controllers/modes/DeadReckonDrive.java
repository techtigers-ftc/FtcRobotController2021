package org.firstinspires.ftc.teamcode.controllers.modes;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.controllers.DefaultController;

public class DeadReckonDrive extends BaseMode {

    ElapsedTime runTime = new ElapsedTime();
    private double power;
    private long time;
    private double driveDirection;

    public DeadReckonDrive(double power,double driveDirection , long time){
        this.power = power;
        this.time = time;
        this.driveDirection = driveDirection;

    }

    /**
     * Allows mode to initialize itself
     */
    @Override
    public void start() {
        runTime.reset();
    }

    /**
     * Tells you if mode has finished executing
     *
     * @return True if finished, false otherwise
     */
    @Override
    public boolean isFinished() {
        return runTime.milliseconds() >= this.time;
    }

    /**
     * Allows the mode to update internal parameters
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
        return this.driveDirection;
    }

    /**
     * Will get the power at which the robot should drive based on the stick inputs of the gamepad.
     *
     * @return target power at which the robot should drive. ranges from -1 to 1
     */
    @Override
    public double getDrivePower() {
        return this.power;
    }
}
