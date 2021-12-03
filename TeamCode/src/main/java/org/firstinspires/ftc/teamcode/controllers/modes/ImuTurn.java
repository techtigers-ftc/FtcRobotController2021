package org.firstinspires.ftc.teamcode.controllers.modes;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.teamcode.utils.Pid;

/**
 * a mode that takes inputs from the IMU and uses a pid to return a turnpower that will help the
 * robot orient itself towards a tagt angle
 */

public class ImuTurn extends BaseMode {


    private Pid pid;
    private BNO055IMU imu;
    private double targetAngle;
    private double tolerance;
    private double turnPower;
    private boolean isFinished;
    private long timeout;
    private  ElapsedTime runtime;

    /**
     * initializes all of the values
     * @param imu imu object
     * @param pid pid object
     * @param targetAngle target angle for the robot
     * @param tolerance tolerence of the target angle
     * @param timeout precaution if the robot gets stuck
     */


    public ImuTurn(BNO055IMU imu, Pid pid, double targetAngle , double tolerance, long timeout){
        this.pid = pid;
        this.imu = imu;
        this.targetAngle = targetAngle;
        this.tolerance = tolerance;
        this.turnPower = 0;
        this.isFinished = false;
        this.timeout = timeout;
        this.runtime = new ElapsedTime();
        this.runtime.reset();
    }

    public ImuTurn( BNO055IMU imu, Pid pid, double targetAngle){
        this(imu, pid, targetAngle, 999999999);
    }

    public ImuTurn( BNO055IMU imu, Pid pid, double targetAngle, long timeout){
        this(imu, pid, targetAngle, 2, timeout);
    }

    /**
     * updates all of the values of the turn
     */
    @Override
    public void update(){
        Orientation  imuOrientation = this.imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES);
        double error = imuOrientation.firstAngle - targetAngle;
        this.turnPower = pid.computeDriveAngle(error);
        this.isFinished = Math.abs(error) <= tolerance;
    }

    /**
     * Allows mode to initialize itself
     */
    @Override
    public void start() {
        pid.resetPid();
        this.runtime.reset();
    }

    /**
     * Tells you if mode has finished executing
     *
     * @return True if finished, false otherwise
     */
    @Override
    public boolean isFinished() {
        return this.isFinished;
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
