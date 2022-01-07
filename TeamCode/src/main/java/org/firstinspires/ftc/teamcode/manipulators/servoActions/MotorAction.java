package org.firstinspires.ftc.teamcode.manipulators.servoActions;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Allows a motor to run for a certain amount of time
 */
public class MotorAction implements IAction {
    private DcMotor motor;
    private long duration;
    private ElapsedTime time;
    private double speed;

    /**
     * Initializes all values as well as throws exceptions for invalid inputs
     * @param motor DcMotor object
     * @param speed speed and direction motor runs
     * @param duration time for the motor to run
     */

    public MotorAction(DcMotor motor, double speed, long duration) {

        if (motor == null) {
            throw new IllegalArgumentException("Invalid motor (arg #1)");
        }
        if (duration < 0) {
            throw new IllegalArgumentException("Invalid duration (arg #3)");
        }
        if (speed > 1 || speed < -1) {
            throw new IllegalArgumentException("Invalid speed (arg #2)");
        }

        this.motor = motor;
        this.duration = duration;
        this.speed = speed;

        this.time = new ElapsedTime();
    }

    @Override
    public void start(){
        this.time.reset();
    }

    @Override
    public void update() {
        this.motor.setPower(speed);
    }

    @Override
    public boolean isFinished() {
        return this.time.milliseconds() >= this.duration;
    }
}
