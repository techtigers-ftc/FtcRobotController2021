package org.firstinspires.ftc.teamcode.controllers.modes;

import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * A mode that does nothing for a period of time or forever.
 */
public class NothingMode  extends BaseMode{
    private long waitTime;
    private ElapsedTime runTime;

    /**
     * Initializes a NothingMode that finishes after a given amount of time
     * @param waitTime The amount of time the mode will run
     */
    public NothingMode(long waitTime) {
        this.waitTime = waitTime;
        this.runTime = new ElapsedTime();
    }

    /**
     * Initializes a NothingMode that will never end
     */
    public NothingMode() {
        this(-1);
    }

    @Override
    public void start() {
        runTime.reset();
    }

    @Override
    public boolean isFinished() {
        return waitTime > 0 && runTime.milliseconds() >= waitTime;
    }

    @Override
    public void update() {

    }

    @Override
    public double getDriveDirection() {
        return 0;
    }

    @Override
    public double getDrivePower() {
        return 0;
    }

    @Override
    public double getTurnPower() {
        return 0;
    }

    @Override
    public double getIntakePower() {
        return 0;
    }

    @Override
    public double getSpinPower() {
        return 0;
    }
}
