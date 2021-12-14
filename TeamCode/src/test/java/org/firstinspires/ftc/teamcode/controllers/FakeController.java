package org.firstinspires.ftc.teamcode.controllers;

public class FakeController implements IController {
    public double driveDirection;
    public double drivePower;
    public double turnPower;
    public double intakePower;
    public double spinPower;
    public DropperActions dropperActions;
    public IntakeActions intakeActions;

    private FakeController(){
        this.driveDirection = 0;
        this.drivePower = 0;
        this.turnPower = 0;
        this.intakePower = 0;
        this.spinPower = 0;
        this.dropperActions = null;
        this.intakeActions = null;
    }

    public FakeController(double drivePower, double driveDirection, double turnPower){
        this.drivePower = drivePower;
        // Doing this because controller is expected to return direction in radians
        this.driveDirection = Math.toRadians(driveDirection);
        this.turnPower = turnPower;
    }

    public static FakeController createControllerForIntake(double intakePower){
        FakeController controller = new FakeController();
        controller.intakePower = intakePower;
        return controller;
    }

    public static FakeController createControllerForSpinner(double intakeSpinner){
        FakeController controller = new FakeController();
        controller.spinPower = intakeSpinner;
        return controller;
    }

    public static FakeController createControllerForDropper(DropperActions dropperActions){
        FakeController controller = new FakeController();
        controller.dropperActions = dropperActions;
        return controller;
    }

    public static FakeController createControllerForIntake(IntakeActions intakeActions){
        FakeController controller = new FakeController();
        controller.intakeActions = intakeActions;
        return controller;
    }

    @Override
    public void update() {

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
        return this.intakePower;
    }

    @Override
    public double getSpinPower() {
        return this.spinPower;
    }

    @Override
    public DropperActions getDropperAction() {
        return this.dropperActions;
    }

    @Override
    public IntakeActions getIntakeAction() {
        return intakeActions;
    }
}
