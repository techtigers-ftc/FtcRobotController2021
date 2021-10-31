package org.firstinspires.ftc.teamcode.drivers;

import org.firstinspires.ftc.teamcode.controllers.IController;

public class FakeController implements IController {
    public double driveDirection;
    public double drivePower;
    public double turnPower;

    public FakeController(double drivePower, double driveDirection, double turnPower){
        this.drivePower = drivePower;
        // Doing this because controller is expected to return direction in radians
        this.driveDirection = Math.toRadians(driveDirection);
        this.turnPower = turnPower;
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
}
