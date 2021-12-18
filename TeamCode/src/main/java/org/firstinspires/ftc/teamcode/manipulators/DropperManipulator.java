package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.DropperActions;

/**
 * Is the manipulator for the Slide
 * Takes inputs from the slide actions enum and sets the power of the motor accordingly
 */

public class DropperManipulator implements IManipulator {
    Servo leftArmServo;
    Servo rightArmServo;
    Servo cageServo;
    DropperActions currentAction;
    ElapsedTime timer;
    IServoAction servoAction;
    boolean isWaiting;
    int curIndex;
    Telemetry deleteTelemetry;

    /**
     * Sets all class variables to the params
     *
     * @param leftArmServo  servo object for the left arm servo
     * @param rightArmServo  servo object for the right arm servo
     * @param cageServo servo object for the armServo mount
     */

    public DropperManipulator(Servo leftArmServo, Servo rightArmServo, Servo cageServo, Telemetry deleteTelemetry) {

        this.leftArmServo = leftArmServo;
        this.rightArmServo = rightArmServo;
        this.cageServo = cageServo;
        this.currentAction = DropperActions.NONE;
        this.timer = new ElapsedTime();
        this.timer.reset();
        this.servoAction = null;
        this.isWaiting = true;
        this.curIndex = 0;
        this.deleteTelemetry = deleteTelemetry;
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
                        new ParallelServoAction(new IServoAction[]{
                                this.getArmAction(0, 500),
                                new ServoAction(this.cageServo, 0, 500)
                        })
                };
            case GOTO_1:
                return new IServoAction[]{
                        new ParallelServoAction(new IServoAction[]{
                                this.getArmAction(0.25, 500),
                                new ServoAction(this.cageServo, 0.25, 500)
                        })
                };
            case GOTO_2:
                return new IServoAction[]{
                        new ParallelServoAction(new IServoAction[]{
                                this.getArmAction(0.5, 500),
                                new ServoAction(this.cageServo, 0.5, 500)
                        })
                };
            case GOTO_3:
                return new IServoAction[]{
                        new ParallelServoAction(new IServoAction[]{
                                this.getArmAction(0.75, 500),
                                new ServoAction(this.cageServo, 0.75, 500)
                        })
                };
            case DROP:
                return new IServoAction[]{
                        new ServoAction(this.cageServo, 1, 500)
                };

        }
        return new IServoAction[0];
    }

    private ParallelServoAction getArmAction(double expectedServoPos, long duration){
        return new ParallelServoAction(new IServoAction[]{
                new ServoAction(this.leftArmServo, expectedServoPos, duration),
                new ServoAction(this.rightArmServo, expectedServoPos, duration)
        });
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
        DropperActions dropperAction = controller.getDropperAction();

        if (this.isWaiting) {
            if (dropperAction == DropperActions.NONE){
                return;
            }
            this.isWaiting = false;
            this.currentAction = dropperAction;
            this.curIndex = 0;
        }
        this.runActions(this.createActions(controller));
    }
}