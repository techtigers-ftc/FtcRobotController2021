package org.firstinspires.ftc.teamcode.controllers.modes;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

public class ImuDriveMode extends BaseMode {

    ElapsedTime runTime = new ElapsedTime();
    private BNO055IMU imu;
    private long time;
    private double angle;
    private double drivePower;
    private double driveDirection;
    private double turnPower;

    public ImuDriveMode(BNO055IMU imu, long time, double angle){
        this.imu = imu;
        this.time = time;
        this.angle = angle;
    }

    @Override
    public void start() {
        runTime.reset();
    }

    /**
     * Allows the mode to update internal parameters
     */
    @Override
    public void update() {
        //code goes here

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
        return this.drivePower;
    }

    @Override
    public double getTurnPower() {
        return this.turnPower;
    }

}
