package org.firstinspires.ftc.teamcode.manipulators.servoActions;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

/**
 * Allows a motor to run for a certain amount of time
 */
public class RunUntilDistanceAction implements IAction {
    private DcMotor motor;
    private double distance;
    private double speed;
    private DistanceSensor colorSensor;
    private ElapsedTime debounceTime;
    private ElapsedTime timeoutTimer;
    private boolean freightDetected;
    private boolean debounceTriggered;

    /**
     * Initializes all values as well as throws exceptions for invalid inputs
     * @param motor DcMotor object
     * @param speed speed and direction motor runs
     * @param distance The distance that the distance sensor should reach to stop the action
     */

    public RunUntilDistanceAction(DcMotor motor, double speed, double distance) {

        if (motor == null) {
            throw new IllegalArgumentException("Invalid motor (arg #1)");
        }
        if (distance < 0) {
            throw new IllegalArgumentException("Invalid distance (arg #3)");
        }
        if (speed > 1 || speed < -1) {
            throw new IllegalArgumentException("Invalid speed (arg #2)");
        }

        this.motor = motor;
        this.distance = distance;
        this.speed = speed;
        this.colorSensor = HardwareManager.getInstance().getColorSensor();
        this.freightDetected = false;
        this.debounceTriggered = false;

        this.debounceTime = new ElapsedTime();
        this.timeoutTimer = new ElapsedTime();

    }

    private boolean checkFreight(){
        return this.colorSensor.getDistance(DistanceUnit.CM) < this.distance;
    }

    @Override
    public void start(){
        this.freightDetected = false;
        this.debounceTriggered = false;
    }

    @Override
    public void update() {
        this.motor.setPower(speed);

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
}
