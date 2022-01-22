package org.firstinspires.ftc.teamcode.controllers;

import org.firstinspires.ftc.teamcode.controllers.hops.IHop;

public class FakeHop implements IHop {
    public double driveDirection = 0;
    public double drivePower = 0;
    public double turnPower = 0;
    public boolean finished = false;


    @Override
    public void start() {

    }

    @Override
    public boolean isFinished() {
        return finished;
    }

    @Override
    public void update() {

    }

    @Override
    public double getDriveDirection() {
        return driveDirection;
    }

    @Override
    public double getDrivePower() {
        return drivePower;
    }

    @Override
    public double getTurnPower() {
        return turnPower;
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
    public DropperActions getDropperActions() {
        return DropperActions.NONE;
    }

    @Override
    public IntakeActions getIntakeActions() {
        return IntakeActions.NONE;
    }
}
