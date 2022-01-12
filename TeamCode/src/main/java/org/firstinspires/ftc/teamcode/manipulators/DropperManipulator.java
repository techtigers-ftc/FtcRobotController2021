package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.IAction;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.ParallelAction;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.ServoAction;

/**
 * Is the manipulator for the Slide
 * Takes inputs from the slide actions enum and sets the power of the motor accordingly
 */

public class DropperManipulator implements IManipulator {
    Servo leftArmServo;
    Servo rightArmServo;
    Servo cageServo;
    IAction[] servoActions;
    boolean isWaiting;
    int curIndex;
    DropperActions dropperAction;

    /**
     * Sets all class variables to the params
     *
     * @param leftArmServo  servo object for the left arm servo
     * @param rightArmServo  servo object for the right arm servo
     * @param cageServo servo object for the armServo mount
     */

    public DropperManipulator(Servo leftArmServo, Servo rightArmServo, Servo cageServo) {
        if (leftArmServo == null){
            throw new IllegalArgumentException("Invalid Left Arm Servo (arg 1)");
        }

        if (rightArmServo == null){
            throw new IllegalArgumentException("Invalid Right Arm Servo (arg 2)");
        }

        if (cageServo == null){
            throw new IllegalArgumentException("Invalid Cage Servo (arg 3)");
        }

        this.leftArmServo = leftArmServo;
        this.rightArmServo = rightArmServo;
        this.cageServo = cageServo;
        this.servoActions = new IAction[0];
        this.isWaiting = true;
        this.curIndex = 0;
        this.dropperAction = DropperActions.NONE;
    }

    /**
     * Will create an array of servo actions for the action the robot wants to perform
     *
     * @param action The action used to generate the list of commands for the servo to run.
     * @return The array of servo actions
     */
    private IAction[] createActions(DropperActions action) {
        switch (action) {
            case RECEIVE:
                return new IAction[]{
                        new ParallelAction(new IAction[]{
                                this.getArmAction(0.03, 500),
                                new ServoAction(this.cageServo, 0.09, 500)
                        })
                };
            case GOTO_1:
                return new IAction[]{
                        new ParallelAction(new IAction[]{
                                this.getArmAction(0.1, 500),
                                new ServoAction(this.cageServo, 0.25, 500)
                        })
                };
            case GOTO_2:
                return new IAction[]{
                        new ParallelAction(new IAction[]{
                                this.getArmAction(0.3, 500),
                                new ServoAction(this.cageServo, 0.4, 500)
                        })
                };
            case GOTO_3:
                return new IAction[]{
                        new ParallelAction(new IAction[]{
                                this.getArmAction(0.45, 500),
                                new ServoAction(this.cageServo, 0.5, 500)
                        })
                };

            case GOTO_SHIPPING:
                return new IAction[]{
                        new ServoAction(this.cageServo, 0.49, 500),
//                        new ServoAction(this.cageServo, expectedPos, 2000),
                        new ServoAction(this.cageServo, 0.09, 500),
                        new ParallelAction(new IAction[]{
                                this.getArmAction(0.6, 1000),
                                new ServoAction(this.cageServo, 0.7, 1000)
                        })
                };
            case DROP_ELEMENT:
                return new IAction[]{
                        new ParallelAction(new IAction[]{
                                this.getArmAction(0.465, 500),
                                new ServoAction(this.cageServo, 0.75, 500)
                        })
                };
            case DROP:
                double expectedPos = this.cageServo.getPosition() + 0.4;
                if (expectedPos> 1 || expectedPos < 0){
                    expectedPos = 1;
                }
                return new IAction[]{
                        new ServoAction(this.cageServo, expectedPos, 500),
                        new ServoAction(this.cageServo, expectedPos, 2000),
                        new ServoAction(this.cageServo, expectedPos - 0.4, 500),
                };
            default:
                return new IAction[0];
        }
    }

    private ParallelAction getArmAction(double expectedServoPos, long duration){
        return new ParallelAction(new IAction[]{
                new ServoAction(this.leftArmServo, expectedServoPos, duration),
                new ServoAction(this.rightArmServo, expectedServoPos, duration)
        });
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
        if (this.isWaiting) {
            this.dropperAction = controller.getDropperAction();
            if (this.dropperAction != DropperActions.NONE) {
                this.isWaiting = false;
                this.curIndex = -1;
                this.servoActions = this.createActions(this.dropperAction);
                this.gotoNextAction();
            } else {
                d
            }
        }
        this.runActions();
    }
}