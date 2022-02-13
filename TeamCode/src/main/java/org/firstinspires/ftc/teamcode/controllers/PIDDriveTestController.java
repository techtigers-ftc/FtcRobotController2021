package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.controllers.hops.ImuDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.ImuTurn;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.Pid;

/**
 * Takes inputs from a gamepad and converts them into a standard format that the driver and manipulators can read
 */
public class PIDDriveTestController implements IController {

    private Gamepad gamepad;
    private ImuDrive pidTurn;
    private int selectorIndex = 0;
    private double[] turnParameters = new double[] { 0.0, 0.0, 0.0, 0.9 };
    private String[] selectorValues = new String[]{"[ -- Kp -- ]", "[ -- Ki -- ]", "[ -- Kd -- ]", "[-- Target Angle --]"};

    /**
     * Sets up the gamepad
     */
    public PIDDriveTestController(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    /**
     * Does all the math and sets class atributes according to the gamepad
     */
    public void update() {
        boolean debounce = false;

        if (this.pidTurn != null) {
            if (this.pidTurn.isFinished() || this.gamepad.b) {
                this.pidTurn = null;
            } else {
                this.pidTurn.update();
            }
        } else if (gamepad.a) {
            this.pidTurn = new ImuDrive(
                    HardwareManager.getInstance().getImu(),
                    new Pid(this.turnParameters[0], this.turnParameters[1], this.turnParameters[2]),
                    0.5,
                    Math.PI/2,
                    turnParameters[3] * 100,
                    1,
                    2
            );
            this.pidTurn.start();
            debounce = true;

        } else {
            if (gamepad.dpad_right) {
                debounce = true;
                this.selectorIndex = (this.selectorIndex + 1) % this.selectorValues.length;
            }
            if (gamepad.dpad_left) {
                debounce = true;
                this.selectorIndex = (this.selectorIndex + this.selectorValues.length - 1) % this.selectorValues.length;
            }


            if (gamepad.right_trigger > 0) {
                debounce = true;
                turnParameters[selectorIndex] +=0.1;
            }
            if (gamepad.left_trigger > 0) {
                debounce = true;
                turnParameters[selectorIndex] -=0.1;
            }

            if (gamepad.right_bumper) {
                debounce = true;
                turnParameters[selectorIndex] +=1;
            }

            if (gamepad.left_bumper) {
                debounce = true;
                turnParameters[selectorIndex] -=1;
            }

            if (gamepad.dpad_up) {
                debounce = true;
                turnParameters[selectorIndex] +=0.01;
            }

            if (gamepad.dpad_down) {
                debounce = true;
                turnParameters[selectorIndex] -=0.01;
            }

            if (gamepad.x) {
                debounce = true;
                this.turnParameters[0] = 0;
                this.turnParameters[1] = 0;
                this.turnParameters[2] = 0;
            }
        }

        if (debounce) {
            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * getter for turn power
     *
     * @return turn power
     */
    public double getTurnPower() {
        return this.pidTurn == null ? 0 : this.pidTurn.getTurnPower();
    }

    public boolean isTurning() {
        return this.pidTurn != null && !this.pidTurn.isFinished();
    }

    public String getSelector() {
        return this.selectorValues[this.selectorIndex];
    }

    public double getKp(){
        return this.turnParameters[0];
    }
    public double getKi(){
        return this.turnParameters[1];
    }
    public double getKd(){
        return this.turnParameters[2];
    }
    public double getTargetAngle(){
        return this.turnParameters[3] * 100;
    }

    /**
     * getter for the drive direction
     *
     * @return drive direction
     */
    public double getDriveDirection() {
        return 0;
    }

    /**
     * getter for drive power
     *
     * @return drive power
     */
    public double getDrivePower() {
        return 0;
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
    public DropperActions getDropperAction() {
        return null;
    }

    @Override
    public IntakeActions getIntakeAction() {
        return null;
    }

}
