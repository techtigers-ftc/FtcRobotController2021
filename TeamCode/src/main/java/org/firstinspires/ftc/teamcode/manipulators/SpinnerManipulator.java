package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.controllers.IController;

/**
 * Implementation of a manipulator for an ducky spinner.
 */
public class SpinnerManipulator implements IManipulator {
    private DcMotor spinnerMotor;

    public SpinnerManipulator(DcMotor spinner){
        if (spinner == null){
            throw new IllegalArgumentException("Invalid Spinner (arg 1)");
        }

        this.spinnerMotor = spinner;
    }

    /**
     * Takes inputs from Controller and sets the power to the ducky spinner
     * @param controller Controller object that has inputs to the manipulators
     */
    @Override
    public void manipulate(IController controller) {
        spinnerMotor.setPower(controller.getSpinPower());

    }
}
