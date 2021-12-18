package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;

/**
 * Is the manipulator for the Intake
 * Takes inputs from the intake actions enum and sets the power of the servo accordingly
 */

public class IntakeManipulator implements IManipulator {
    Servo intakeServo;
    DcMotor intakeMotor;
    boolean isWaiting;
    int curIndex;
    IServoAction[] servoActions;

    /**
     * Sets all class variables to the params
     * @param intakeServo Servo that controls the intake basket
     * @param intakeMotor Motor that spins the intake
     */
    public IntakeManipulator(Servo intakeServo, DcMotor intakeMotor) {

        this.intakeServo = intakeServo;
        this.intakeMotor = intakeMotor;
        this.servoActions = new IServoAction[0];
        this.isWaiting = true;
        this.curIndex = 0;
    }

    /**
     * Will create an array of servo actions for the action the robot wants to perform
     *
     * @param action The action used to generate the list of commands for the servo to run.
     * @return The array of servo actions
     */
    private IServoAction[] createActions(IntakeActions action) {
        switch (action) {
            case RECEIVE:
                return new IServoAction[]{
                        new ParallelServoAction(new ServoAction[]{
                                new ServoAction(this.intakeServo, 0.1, 500),

                        })
                };
            case TRANSFER:
                return new IServoAction[]{
                        new ParallelServoAction(new ServoAction[]{
                                new ServoAction(this.intakeServo, 0.25, 500),

                        })
                };
            default:
                return new IServoAction[0];
        }
    }

    /**
     * Will run through all servo actions in an array
     */
    private void runActions(){

        if (this.curIndex >= this.servoActions.length){
            this.isWaiting = true;
            return;
        }

        IServoAction action = this.servoActions[this.curIndex];
        if (action.isFinished()){
            this.curIndex++;
        }
        else {
            this.servoActions[curIndex].update();
        }
    }

    @Override
    public void manipulate(IController controller) {
        this.intakeMotor.setPower(controller.getIntakePower());

        if (this.isWaiting) {
            IntakeActions intakeAction = controller.getIntakeAction();
            if (intakeAction != IntakeActions.NONE) {
                this.isWaiting = false;
                this.curIndex = 0;
                this.servoActions = this.createActions(intakeAction);
            }
        }
        this.runActions();
    }
}