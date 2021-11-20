package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.SlideActions;

/**
 * Is the manipulator for the Slide
 * Takes inputs from the slide actions enum and sets the power of the motor accordingly
 */

public class SlideManipulator implements IManipulator {
    DcMotor slideMotor;
    Servo armServo;
    Servo cageServo;
    SlideActions currentAction;
    ElapsedTime timer;
    private final double ARM_RECEIVE = 0.0;
    private final double ARM_CARRY = 0.4;
    private final double ARM_DROP_1 = 0.75;
    private final double ARM_DROP_2 = 0.5;
    private final double DROPPER_CARRY = 0.1;
    private final double DROPPER_DROP_1 = 0.2;
    private final double DROPPER_DROP_2 = 0.4;
    private final long ACTION_LENGTH_PER_SERVO = 0;


    public Telemetry deleteTelemetry;




    /**
     * Sets all class variables to the params
     *
     * @param slideMotor Motor object for the slide
     * @param armServo   servo object for the armServo
     * @param cageServo  servo object for the armServo mount
     */

    public SlideManipulator(DcMotor slideMotor, Servo armServo, Servo cageServo) {

        this.slideMotor = slideMotor;
        this.armServo = armServo;
        this.cageServo = cageServo;
        this.currentAction = SlideActions.NONE;
        this.timer = new ElapsedTime();
        this.timer.reset();
    }

    private boolean isActionInProgress() {
        return this.currentAction != SlideActions.NONE;
    }

    private void startAction(IController controller) {
        deleteTelemetry.addData("Started Action", false);
        SlideActions action = controller.getSlideAction();

        if (action == SlideActions.RECEIVE || action == SlideActions.CARRY || action == SlideActions.DROP_1 || action == SlideActions.DROP_2) {
            deleteTelemetry.addData("Started Action", true);
            this.currentAction = action;
            this.timer.reset();
            this.finishAction(controller);
        }

    }

    private void finishAction(IController controller) {
        switch (this.currentAction) {
            case RECEIVE:
                deleteTelemetry.addData("arm action", "receive");
                this.moveToReceive(DROPPER_CARRY, ARM_RECEIVE);
                break;
            case CARRY:
                deleteTelemetry.addData("arm action", "carry");
                this.moveCageFirst(DROPPER_CARRY, ARM_CARRY);
                break;
            case DROP_1:
                deleteTelemetry.addData("arm action", "drop_1");
                this.moveArmFirst(DROPPER_DROP_1, ARM_DROP_1);
                break;
            case DROP_2:
                deleteTelemetry.addData("arm action", "drop_2");
                this.moveArmFirst(DROPPER_DROP_2, ARM_DROP_2);
                break;
        }
    }

    private void moveCageFirst(double cagePos, double armPos) {
        if (this.timer.milliseconds() <= 500) {
            deleteTelemetry.addData("Servo Mode", "cage");
            this.cageServo.setPosition(cagePos);

        } else if (this.timer.milliseconds() <= 1000) {
            deleteTelemetry.addData("Servo Mode", "arm");
            this.armServo.setPosition(armPos);

        } else {
            deleteTelemetry.addData("Servo Mode", "stopped");
            this.currentAction = SlideActions.NONE;
            this.timer.reset();
        }
    }

    private void moveArmFirst(double cagePos, double armPos) {

        if (this.timer.milliseconds() <= 500) {
            deleteTelemetry.addData("Servo Mode", "arm");
            this.armServo.setPosition(armPos);

        } else if (this.timer.milliseconds() <= 1000) {
            deleteTelemetry.addData("Servo Mode", "cage");
            this.cageServo.setPosition(cagePos);

        } else {
            deleteTelemetry.addData("Servo Mode", "stopped");
            this.currentAction = SlideActions.NONE;
        }
    }

    private void moveToReceive(double cagePos, double armPos) {

        if (this.timer.milliseconds() <= 500) {
            deleteTelemetry.addData("Servo Mode", "cage");
            this.cageServo.setPosition(0);

        } else if (this.timer.milliseconds() <= 1000) {
            deleteTelemetry.addData("Servo Mode", "arm");
            this.armServo.setPosition(armPos+0.1);

        } else if (this.timer.milliseconds() <= 1500) {
                deleteTelemetry.addData("Servo Mode", "cage");
                this.cageServo.setPosition(cagePos);

        } else if (this.timer.milliseconds() <= 2000) {
            deleteTelemetry.addData("Servo Mode", "arm");
            this.armServo.setPosition(armPos);

        } else {
            deleteTelemetry.addData("Servo Mode", "stopped");
            this.currentAction = SlideActions.NONE;
        }
    }

    @Override
    public void manipulate(IController controller) {
        SlideActions slideAction = controller.getSlideAction();

        if (this.isActionInProgress()) {
            this.finishAction(controller);

        } else {
            this.startAction(controller);
        }

        deleteTelemetry.addData("timer", this.timer.milliseconds());
    }
}
//
//    /**
//     * Invoked when the opmode wants to activate the  Slide manipulator
//     *
//     * @param controller Controller object that has inputs to the manipulators
//     *
//    @Override
//    public void manipulate(IController controller) {
//
//        SlideActions slideAction = controller.getSlideAction();
//
//        if (this.isActionInProgress()) {
//            this.finishAction(controller);
//
//        } else {
//            this.startAction(controller);
//        }
//
//        if (slideAction != SlideActions.NONE) {
//            slideMotor.setPower(slideAction.getFineDirection() * 0.5);
//        }
//
//        else {
//            slideMotor.setPower(0);
//        }
//
//    }
//}
