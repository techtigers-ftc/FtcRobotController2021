package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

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
                                new ServoAction(this.intakeServo, 0.03, 500),

                        })
                };
            case TRANSFER:
                return new IServoAction[]{
                        new ParallelServoAction(new ServoAction[]{
                                new ServoAction(this.intakeServo, 0.3, 500),

                        })
                };
            default:
                return new IServoAction[0];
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

        IServoAction action = this.servoActions[this.curIndex];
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
            HardwareManager.getInstance().getTelemetry().addData("Intake Action", intakeActions);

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