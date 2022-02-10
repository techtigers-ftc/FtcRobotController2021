package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.IAction;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.MotorAction;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.ParallelAction;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.RunUntilDistanceAction;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.ServoAction;

/**
 * Is the manipulator for the Intake
 * Takes inputs from the intake actions enum and sets the power of the servo accordingly
 */

public class IntakeManipulator implements IManipulator {
    Servo intakeServo;
    DcMotor intakeMotor;
    boolean isWaiting;
    int curIndex;
    IAction[] servoActions;

    /**
     * Sets all class variables to the params
     * @param intakeServo Servo that controls the intake basket
     * @param intakeMotor Motor that spins the intake
     */
    public IntakeManipulator(Servo intakeServo, DcMotor intakeMotor) {
        if (intakeServo == null){
            throw new IllegalArgumentException("Invalid Intake Servo (arg 1)");
        }

        if (intakeMotor == null){
            throw new IllegalArgumentException("Invalid Intake Motor (arg 2)");
        }

        this.intakeServo = intakeServo;
        this.intakeMotor = intakeMotor;
        this.servoActions = new IAction[0];
        this.isWaiting = true;
        this.curIndex = 0;
    }

    /**
     * Will create an array of servo actions for the action the robot wants to perform
     *
     * @param action The action used to generate the list of commands for the servo to run.
     * @return The array of servo actions
     */
    private IAction[] createActions(IntakeActions action) {
        switch (action) {
            case RECEIVE:
                return new IAction[]{
                        new ParallelAction(new ServoAction[]{
                                new ServoAction(this.intakeServo, 0.03, 500),
                        }),
//                        new MotorAction(this.intakeMotor, -1, 2000)
                        new RunUntilDistanceAction(this.intakeMotor, -1, 1.5),

                        new ParallelAction(new IAction[]{
                                new ServoAction(this.intakeServo, 0.3, 500),
                                new MotorAction(this.intakeMotor, -1, 100)

                        }),
                        new MotorAction(this.intakeMotor, 1, 1000)
                };
            case TRANSFER:
                return new IAction[]{
                        new ServoAction(this.intakeServo, 0.3, 500)
                };
            default:
                return new IAction[0];
        }
    }


    private void gotoNextAction(){
        this.curIndex++;
        if(this.curIndex < this.servoActions.length){
            this.servoActions[this.curIndex].start();
        }
    }

    /**
     * Will run through all servo actions in an array
     */
    private void runActions(){
        if(this.curIndex >= this.servoActions.length) {
            this.isWaiting = true;
            return;
        }

        IAction action = this.servoActions[this.curIndex];
        if (action.isFinished()){
            this.gotoNextAction();
        } else {
            this.servoActions[this.curIndex].update();
        }
    }

    @Override
    public void manipulate(IController controller) {
        this.intakeMotor.setPower(controller.getIntakePower());

        if (this.isWaiting) {
            IntakeActions intakeActions = controller.getIntakeAction();
            if (intakeActions != IntakeActions.NONE) {
                this.isWaiting = false;
                this.curIndex = -1;
                this.servoActions = this.createActions(intakeActions);
                this.gotoNextAction();
            }
        }


        this.runActions();
    }
}