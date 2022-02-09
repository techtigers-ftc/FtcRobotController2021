package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.Pid;

/**
 * Takes inputs from a gamepad and converts them into a standard format that the driver and manipulators can read
 */
public class PIDTestController implements IController {

    private Gamepad gamepad;
    private double driveDirection;
    private double drivePower;
    private double turnPower;
    private double intakePower;
    private double spinPower;
    private DropperActions slideAction;
    private boolean turnActive = false;
    public int kp = 1;
    public int ki = 0;
    public int kd = 0;
    private Pid pid;
    private BNO055IMU imu = HardwareManager.getInstance().getImu();

    /**
     * Sets up the gamepad
     */
    public PIDTestController(Gamepad gamepad){

        this.gamepad = gamepad;
        this.pid = new Pid(kp,ki,kd);
    }

    /**
     * Does all the math and sets class atributes according to the gamepad
     */
    public void update(){
        if (gamepad.dpad_left){
            kp++;
        }
        if (gamepad.dpad_right){
            kp--;
        }

        if (gamepad.dpad_up){
            kd++;
        }
        if (gamepad.dpad_down){
            kd--;
        }

        if (gamepad.right_bumper){
            ki++;
        }
        if (gamepad.left_bumper){
            ki--;
        }

        if (gamepad.a){
            startTurn();
        }
        if (gamepad.b){
            resetTurn();
        }

        if (turnActive){
            Orientation imuOrientation = this.imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES);
            double error = imuOrientation.firstAngle - 90;
            turnPower = pid.computeDriveAngle(error);
            if (Math.abs(error) <= 2){
                turnActive = false;
            }
        }
    }

    public void resetTurn(){
        this.turnPower = 0;
        this.turnActive = false;
    }

    public void startTurn(){
        turnActive = true;
        this.pid = new Pid(kp,ki,kd);
    }

    /**
     * getter for the drive direction
     * @return drive direction
     */
    public double getDriveDirection() {
        return this.driveDirection;
    }

    /**
     * getter for drive power
     * @return drive power
     */
    public double getDrivePower() {
        return this.drivePower;
    }

    /**
     * getter for turn power
     * @return turn power
     */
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

    public DropperActions getDropperAction() {
        return this.slideAction;
    }

    @Override
    public IntakeActions getIntakeAction() {
        return null;
    }

    public int[] getPid(){
        return new int[]{kp, ki, kd};
    }
}
