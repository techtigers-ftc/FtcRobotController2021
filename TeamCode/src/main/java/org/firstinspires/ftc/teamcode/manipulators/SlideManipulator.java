package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.SlideActions;

public class SlideManipulator implements IManipulator{
    DcMotor slideMotor;
    Servo claw;
    Servo clawMount;

    public SlideManipulator(DcMotor slideMotor, Servo claw, Servo clawMount){

        this.slideMotor = slideMotor;
        this.claw = claw;
        this.clawMount = clawMount;
    }
    /**
     * Invoked when the opmode wants to activate the manipulator
     *
     * @param controller Controller object that has inputs to the manipulators
     */
    @Override
    public void manipulate(IController controller) {

        SlideActions slideActions = controller.getSlideAction();
        if (slideActions != null) {
            slideMotor.setPower(slideActions.getFineDirection() * 0.5);
        }

        else {
            System.out.println("null boi");
            slideMotor.setPower(0);
        }

    }
}
