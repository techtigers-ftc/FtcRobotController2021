package org.firstinspires.ftc.teamcode.controllers.hops;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

public class DeadReckonTurn extends BaseHop {

    ElapsedTime runTime = new ElapsedTime();
    private double turnPower;
    private long time;


    public DeadReckonTurn(double turnPower, long time){

        this.turnPower = turnPower;
        this.time = time;
        HardwareManager.getInstance().getTelemetry().addData("Turn Power: ", this.turnPower);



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
     * Returns the target power at which the robot will turn.
     *
     * @return target power of turn. Range -1 to 1
     */
    @Override
    public double getTurnPower() {
        return this.turnPower;
    }
}
