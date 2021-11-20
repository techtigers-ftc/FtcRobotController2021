package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.util.ElapsedTime;

public class Pid {
    private  ElapsedTime runTime;
    private double kp;
    private double ki;
    private double kd;

    private double lastError;
    private double lastTime;
    private double totalError;

    public Pid(double kp, double ki, double kd){

        this.runTime = new ElapsedTime();

        this.kp = kp;
        this.ki = ki;
        this.kd = kd;

        this.lastError = 0;
        this.lastTime = 0;
        this.lastTime = 0;


    }

    public void  resetPid(){
        this.runTime.reset();

        this.lastError = 0;
        this.lastTime = runTime.milliseconds();
        this.lastTime = 0;


    }

    public double computeDriveAngle(double error){

        double currentTime = this.runTime.milliseconds();
        double elapsedTime = currentTime - lastTime;
        lastTime = currentTime;
        double errorChange = 0;

        if ( elapsedTime > 0){

            //slope
            errorChange = (error - lastError)/elapsedTime;


            totalError = lastError*elapsedTime + totalError;
        }

        lastError = error;

        double steering = error * kp;
        steering += errorChange * kd;
        steering += totalError * ki;


        return steering;

    }
}
