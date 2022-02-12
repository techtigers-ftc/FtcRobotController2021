package org.firstinspires.ftc.teamcode.controllers.hops;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.Pid;

/**
 * A mode that takes inputs from the IMU and uses a pid to return a turnPower that will help the
 * robot orient itself towards a target angle.
 */

public class ImuTurn extends BaseHop {


    private Pid pid;
    private BNO055IMU imu;
    private double targetAngle;
    private double tolerance;
    private double turnPower;
    private boolean isFinished;
    private  ElapsedTime runtime;
    private boolean firstTurnDone;
    private  ElapsedTime settleTime;

    /**
     * Initializes all of the values
     * @param imu imu object
     * @param pid pid object
     * @param targetAngle target angle for the robot
     * @param tolerance tolerence of the target angle
     */


    public ImuTurn(BNO055IMU imu, Pid pid, double targetAngle , double tolerance){
        this.pid = pid;
        this.imu = imu;
        this.targetAngle = targetAngle;
        this.tolerance = tolerance;
        this.turnPower = 0;
        this.isFinished = false;
        this.runtime = new ElapsedTime();
        this.runtime.reset();
        this.firstTurnDone=false;
        this.settleTime = null;

        HardwareManager.getInstance().getTelemetry().addData("this has run", null);
    }


    /**
     * Updates all of the values of the turn
     */
    @Override
    public void update(){
       Orientation  imuOrientation = this.imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES);
       double error = imuOrientation.firstAngle - targetAngle;
       this.turnPower = pid.computeDriveAngle(error);
       this.firstTurnDone = Math.abs(error) <= tolerance;

       if(this.firstTurnDone && settleTime == null){
           settleTime = new ElapsedTime();
           settleTime.reset();
       } else if(settleTime.milliseconds() >= 500){
           if(Math.abs(error) <= tolerance){
               isFinished = true;
           }
           else{
               settleTime = null;
               firstTurnDone = false;
           }
        }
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
