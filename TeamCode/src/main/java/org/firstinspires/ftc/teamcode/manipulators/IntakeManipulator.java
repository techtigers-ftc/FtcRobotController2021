package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.controllers.IController;

/**
 * Implementation of a manipulator for an intake spinner.
 */
public class IntakeManipulator implements IManipulator {
    private DcMotor intakeMotor;

    public IntakeManipulator(DcMotor intake){
        this.intakeMotor = intake;
    }

    /**
     * takes inputs from Controller and sets the power to the intake spinner
     * @param controller Controller object that has inputs to the manipulators
     */
    @Override
    public void manipulate(IController controller) {
        intakeMotor.setPower(controller.getIntakePower());

    }
}
