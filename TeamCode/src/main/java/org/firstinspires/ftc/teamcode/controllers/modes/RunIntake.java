package org.firstinspires.ftc.teamcode.controllers.modes;

import com.qualcomm.robotcore.util.ElapsedTime;

public class RunIntake extends BaseMode {

    ElapsedTime runTime = new ElapsedTime();
    private long time;
    private double intakePower;

    public RunIntake(double intakePower , long time){
        this.time = time;
        this.intakePower = intakePower;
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
    public double getIntakePower() {
        return this.intakePower;
    }
}
