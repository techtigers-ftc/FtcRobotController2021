package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;

/**
 * Is the manipulator for the Intake
 * Takes inputs from the intake actions enum and sets the power of the servo accordingly
 */

public class IntakeManipulator implements IManipulator {
    Servo intakeServo;
    DcMotor intakeMotor;
    IntakeActions currentAction;
    ElapsedTime timer;
    IServoAction servoAction;
    boolean isWaiting;
    int curIndex;

    /**
     * Sets all class variables to the params
     *
     *
     */

    public IntakeManipulator(Servo intakeServo, DcMotor intakeMotor) {

        this.intakeServo = intakeServo;
        this.intakeMotor = intakeMotor;
        this.currentAction = IntakeActions.NONE;
        this.timer = new ElapsedTime();
        this.timer.reset();
        this.servoAction = null;
        this.isWaiting = true;
        this.curIndex = 0;
    }

    /**
     * Will create an array of servo actions for the action the robot wants to perform
     *
     * @param controller The controller inputs object
     * @return The array of servo actions
     */
    private IServoAction[] createActions(IController controller) {
        switch (this.currentAction) {
            case RECEIVE:
                return new IServoAction[]{
                        new ParallelServoAction(new ServoAction[]{
                                new ServoAction(this.intakeServo, 0, 500),

                        })
                };
            case TRANSFER:
                return new IServoAction[]{
                        new ParallelServoAction(new ServoAction[]{
                                new ServoAction(this.intakeServo, 0.25, 500),

                        })
                };
        }
        return new IServoAction[0];
    }

    /**
     * Will run through all servo actions in an array
     * @param actions The array of servo actions
     */
    public void runActions(IServoAction[] actions){

        IServoAction action = actions[this.curIndex];
        if (action.isFinished()){
            this.curIndex++;
            if (this.curIndex >= actions.length){
                this.isWaiting = true;
            }
        }
        else {
            actions[curIndex].update();
        }
    }

    @Override
    public void manipulate(IController controller) {
        IntakeActions intakeAction = controller.getIntakeAction();
        intakeMotor.setPower(controller.getIntakePower());

        if (this.isWaiting) {
            if (intakeAction == IntakeActions.NONE){
                return;
            }
            this.isWaiting = false;
            this.currentAction = intakeAction;
            this.curIndex = 0;
        }
        this.runActions(this.createActions(controller));
    }
}