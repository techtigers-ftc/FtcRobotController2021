package org.firstinspires.ftc.teamcode.controllers.hops;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.IAction;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

public class DriveAndIntakeBlockHop extends BaseHop {
    private double driveDirection;
    private double drivePower;
    private DistanceSensor colorSensor;
    private ElapsedTime debounceTime;
    private ElapsedTime timeoutTimer;
    private boolean freightDetected;
    private boolean debounceTriggered;

    public DriveAndIntakeBlockHop(double driveDirection, double drivePower) {

        this.driveDirection = driveDirection;
        this.drivePower = drivePower;
        this.colorSensor = HardwareManager.getInstance().getColorSensor();
        this.freightDetected = false;
        this.debounceTriggered = false;

        this.debounceTime = new ElapsedTime();
        this.timeoutTimer = new ElapsedTime();

    }

    private boolean checkFreight(){
        return this.colorSensor.getDistance(DistanceUnit.CM) < 1;
    }

    @Override
    public void start(){
        this.freightDetected = false;
        this.debounceTriggered = false;
    }

    @Override
    public void update() {
        if (!debounceTriggered) {
            if (checkFreight()){
                this.debounceTriggered = true;
                this.debounceTime.reset();
            }
        } else {
            if (this.debounceTime.milliseconds() > 200) {
                this.debounceTriggered = false;
                this.freightDetected = this.checkFreight();
            }
        }
    }

    @Override
    public boolean isFinished() {
        return (this.freightDetected || this.timeoutTimer.milliseconds() > 5000);
    }

    @Override
    public IntakeActions getIntakeActions() {
        return IntakeActions.RECEIVE;
    }

    @Override
    public double getDriveDirection() {
        return this.driveDirection;
    }

    @Override
    public double getDrivePower() {
        return this.drivePower;
    }
}
