package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.controllers.IController;

/**
 * Contract for manipulator objects that take inputs from a IController, and operates a manipulator
 * on the robot such as spinners, intakes, etc.
 */
public interface IManipulator {
    /**
     * Invoked when the opmode wants to activate the manipulator
     * @param controller Controller object that has inputs to the manipulators
     */
    void manipulate(IController controller);
}
