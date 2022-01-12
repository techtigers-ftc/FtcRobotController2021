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
        if (gamepad == null){
            throw new IllegalArgumentException("Invalid Gamepad (arg 1)");
        }

        this.gamepad = gamepad;
    }

    /**
     * Does all the math and sets class atributes according to the gamepad
     */
    public void update(){

        this.intakePower = -gamepad.left_trigger + gamepad.right_trigger;

        // If left and right bumpers are pressed or left and right bumpers are not pressed, return 0.
        // Otherwise, left bumper is -1, right bumper is 1.

        // Default Both Actions to none
        this.dropperAction = DropperActions.NONE;
        this.intakeActions = IntakeActions.NONE;

        // Set Dropper Actions ONLY
        if (gamepad.y){
            this.dropperAction = DropperActions.GOTO_3;

        } else if (gamepad.x){
            this.dropperAction = DropperActions.GOTO_2;

        } else if (gamepad.a){
            this.dropperAction = DropperActions.GOTO_1;

        } else if (gamepad.b) {
            this.dropperAction = DropperActions.DROP;

        } else if(gamepad.left_bumper){
            this.dropperAction = DropperActions.GOTO_SHIPPING;

        } else if(gamepad.right_bumper){
            this.dropperAction = DropperActions.DROP_ELEMENT;

        }

        // Set Intake Actions ONLY
        if (gamepad.dpad_up){
            this.intakeActions = IntakeActions.TRANSFER;
        }


        // Set Both Actions
        if (gamepad.dpad_down) {
            this.dropperAction = DropperActions.RECEIVE;
            this.intakeActions = IntakeActions.RECEIVE;
        }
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
        return 0;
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
