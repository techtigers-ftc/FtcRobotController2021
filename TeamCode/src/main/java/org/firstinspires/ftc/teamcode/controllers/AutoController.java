package org.firstinspires.ftc.teamcode.controllers;

import org.firstinspires.ftc.teamcode.controllers.hops.IHop;
import org.firstinspires.ftc.teamcode.controllers.hops.NothingHop;

/**
 * A controller that runs a set of modes given to it
 */
public class AutoController implements IController{
    private double drivePower;
    private double turnPower;
    private double driveDirection;
    private int modeIndex;
    private IHop[] modes;
    private IHop currentMode;

    /**
     * Initializes AutoController and expects an array of modes. If the array is empty, then the
     * controller does nothing
     * @param modes The arr
     */
    public AutoController(IHop[] modes) throws IllegalArgumentException{
        if (modes == null) {
            throw new IllegalArgumentException("Invalid modes (arg #1)");
        }
        this.modes = modes;
        this.driveDirection = 0;
        this.drivePower = 0;
        this.turnPower = 0;
        this.modeIndex = -1;
        this.gotoNextMode();
    }

    private void gotoNextMode() {
        this.modeIndex++;
        this.currentMode = this.modes.length == this.modeIndex? new NothingHop() : this.modes[modeIndex];
        this.currentMode.start();
    }

    @Override
    public void update() {
        this.driveDirection = this.currentMode.getDriveDirection();
        this.drivePower = this.currentMode.getDrivePower();
        this.turnPower = this.currentMode.getTurnPower();

        if (currentMode.isFinished()) {
            this.gotoNextMode();
        }
    }

    @Override
    public double getDriveDirection() {
        return this.driveDirection;
    }

    @Override
    public double getDrivePower() {
        return this.drivePower;
    }

    @Override
    public double getTurnPower() {
        return this.turnPower;
    }

    @Override
    public double getIntakePower() {
        return 0;
    }

    @Override
    public double getSpinPower() {
        return 0;
    }

    @Override
    public DropperActions getSlideAction() {
        return null;
    }
}
