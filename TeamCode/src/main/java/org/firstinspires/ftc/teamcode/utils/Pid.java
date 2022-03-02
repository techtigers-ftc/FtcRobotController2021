package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Takes error and returns turnPower based on inputed P, I, and D values
 */

public class Pid {
    private  ElapsedTime runTime;
    private double kp;
    private double ki;
    private double kd;

    private double lastError;
    private double lastTime;
    private double totalError;

    /**
     * Intializes values
     * @param kp proportional value
     * @param ki integral value
     * @param kd derivative value
     */

    public Pid(double kp, double ki, double kd){

        this.runTime = new ElapsedTime();

        this.kp = kp;
        this.ki = ki;
        this.kd = kd;

        this.lastError = 0;
        this.lastTime = 0;
        this.lastTime = 0;


    }

    /**
     * Reset values to 0 and reset the clock
     */
    public void  resetPid(){
        this.runTime.reset();

        this.lastError = 0;
        this.lastTime = runTime.milliseconds()/1000;
        this.lastTime = 0;


    }

    /**
     * Compute the turn power based on values and error
     * @param error target - actual
     * @return turn power
     */

    public double computeDriveAngle(double error){
        if(error > 180){
            error = error - 360;
        }
        if (error < -180){
            error = error + 360;
        }
        HardwareManager.getInstance().getTelemetry().addData("error", error);

        double currentTime = this.runTime.milliseconds()/1000;
        double elapsedTime = currentTime - lastTime;
        lastTime = currentTime;
        double errorChange = 0;

        if (elapsedTime > 0){
            errorChange = (error - lastError)/elapsedTime;
            totalError += (error + lastError) * 0.5 * elapsedTime;
        }

        lastError = error;

        double steering = error * kp;
        steering += errorChange * kd;
        steering += totalError * ki;

        return steering;
    }
}
