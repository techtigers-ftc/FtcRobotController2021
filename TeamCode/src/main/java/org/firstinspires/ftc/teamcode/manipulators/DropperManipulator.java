package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;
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
    Servo armServo;
    Servo cageServo;
    DropperActions currentAction;
    ElapsedTime timer;
    private final double ARM_RECEIVE = 0.0;
    private final double ARM_POS_1 = 0.0;
    private final double ARM_POS_2 = 0.0;
    private final double ARM_POS_3 = 0.0;
    private final double CAGE_RECEIVE = 0.0;
    private final double CAGE_POS_1 = 0.0;
    private final double CAGE_POS_2 = 0.0;
    private final double CAGE_POS_3 = 0.0;
    private final double CAGE_DROP = 0.0;

    /**
     * Sets all class variables to the params
     *
     * @param armServo   servo object for the armServo
     * @param cageServo  servo object for the armServo mount
     */

    public DropperManipulator(Servo armServo, Servo cageServo) {

        this.armServo = armServo;
        this.cageServo = cageServo;
        this.currentAction = DropperActions.NONE;
        this.timer = new ElapsedTime();
        this.timer.reset();
    }

    private boolean isActionInProgress() {
        return this.currentAction != DropperActions.NONE;
    }

    private void startAction(IController controller) {
        DropperActions action = controller.getSlideAction();

        if (action == DropperActions.RECEIVE || action == DropperActions.GOTO_1
                || action == DropperActions.GOTO_2 || action == DropperActions.GOTO_3
                || action == DropperActions.DROP) {
            this.currentAction = action;
            this.timer.reset();
            this.finishAction(controller);
        }

    }

    private void finishAction(IController controller) {
        switch (this.currentAction) {
            case RECEIVE:
                this.moveCageFirst(CAGE_RECEIVE, ARM_RECEIVE);
                break;
            case GOTO_1:
                this.moveCageFirst(CAGE_POS_1 , ARM_POS_1);
                break;
            case GOTO_2:
                this.moveCageFirst(CAGE_POS_2 , ARM_POS_2);
                break;
            case GOTO_3:
                this.moveCageFirst(CAGE_POS_3 , ARM_POS_3);
                break;
            case DROP:
                this.moveCageOnly(CAGE_DROP);
                break;
        }
    }

    private void moveCageFirst(double cagePos, double armPos) {
        if (this.timer.milliseconds() <= 500) {
            this.cageServo.setPosition(cagePos);

        } else if (this.timer.milliseconds() <= 1000) {
            this.armServo.setPosition(armPos);

        } else {
            this.currentAction = DropperActions.NONE;
        }
    }

    private void moveArmFirst(double cagePos, double armPos) {

        if (this.timer.milliseconds() <= 500) {
            this.armServo.setPosition(armPos);

        } else if (this.timer.milliseconds() <= 1000) {
            this.cageServo.setPosition(cagePos);

        } else {
            this.currentAction = DropperActions.NONE;
        }
    }

    private void moveCageOnly(double cagePos) {

        if (this.timer.milliseconds() <= 500) {
            this.cageServo.setPosition(cagePos);

        } else {
            this.currentAction = DropperActions.NONE;
        }
    }

    @Override
    public void manipulate(IController controller) {
        DropperActions slideAction = controller.getSlideAction();

        if (this.isActionInProgress()) {
            this.finishAction(controller);

        } else {
            this.startAction(controller);
        }
    }
}