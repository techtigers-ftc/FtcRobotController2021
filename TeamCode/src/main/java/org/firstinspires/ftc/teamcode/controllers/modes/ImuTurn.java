package org.firstinspires.ftc.teamcode.controllers.modes;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.utils.Pid;

public class ImuTurn extends BaseMode {

    ElapsedTime runTime = new ElapsedTime();
    private double turnPower;
    private long time;
    private Pid pid;


    public ImuTurn(double angle , BNO055IMU imu, Pid pid){

        this.turnPower = turnPower;
        this.time = time;
        this.pid = pid;


    }

    /**
     * Allows mode to initialize itself
     */
    @Override
    public void start() {
        pid.resetPid();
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
     * Returns the target power at which the robot will turn.
     *
     * @return target power of turn. Range -1 to 1
     */
    @Override
    public double getTurnPower() {
        return this.turnPower;
    }
}
