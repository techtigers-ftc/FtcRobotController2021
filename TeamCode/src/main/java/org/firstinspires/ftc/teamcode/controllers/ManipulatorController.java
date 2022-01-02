package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

/**
 * Takes inputs from a gamepad and converts them into a standard format that the driver and manipulators can read
 */
public class ManipulatorController implements IController {

    private Gamepad gamepad;
    private double driveDirection;
    private double drivePower;
    private double turnPower;
    private double intakePower;
    private double spinPower;
    private DropperActions dropperAction;
    private IntakeActions intakeActions;

    /**
     * Sets up the gamepad
     */
    public ManipulatorController(Gamepad gamepad){

        this.gamepad = gamepad;
    }

    /**
     * Does all the math and sets class atributes according to the gamepad
     */
    public void update(){

        this.intakePower = -gamepad.left_trigger + gamepad.right_trigger;

        // If left and right bumpers are pressed or left and right bumpers are not pressed, return 0.
        // Otherwise, left bumper is -1, right bumper is 1.
        this.spinPower = (gamepad.left_bumper?-1:0) + (gamepad.right_bumper?1:0);

        if (gamepad.b){
            this.dropperAction = DropperActions.RECEIVE;

        } else if (gamepad.y){
            this.dropperAction = DropperActions.GOTO_3;

        } else if (gamepad.x){
            this.dropperAction = DropperActions.GOTO_2;

        } else if (gamepad.a){
            this.dropperAction = DropperActions.GOTO_1;

        } else if (gamepad.dpad_right){
            this.dropperAction = DropperActions.DROP;
        } else {
            this.dropperAction = DropperActions.NONE;
        }

        if (gamepad.dpad_down){
            this.intakeActions = IntakeActions.RECEIVE;

        } else if (gamepad.dpad_up) {
            this.intakeActions = IntakeActions.TRANSFER;
            
        } else {
            this.intakeActions = IntakeActions.NONE;
        }


        HardwareManager.getInstance().getTelemetry().addData("Timer: ", Math.random());
        HardwareManager.getInstance().getTelemetry().addData("Controller Intake Action", this.intakeActions);
        HardwareManager.getInstance().getTelemetry().addData("Dpad Down?", this.gamepad.dpad_down);
    }

    /**
     * getter for the drive direction
     * @return drive direction
     */
    public double getDriveDirection() {
        return 0;
    }

    /**
     * getter for drive power
     * @return drive power
     */
    public double getDrivePower() {
        return 0;
    }

    /**
     * getter for turn power
     * @return turn power
     */
    public double getTurnPower() {
        return 0;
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
        return this.dropperAction;
    }

    @Override
    public IntakeActions getIntakeAction() {
        return this.intakeActions;
    }
}
