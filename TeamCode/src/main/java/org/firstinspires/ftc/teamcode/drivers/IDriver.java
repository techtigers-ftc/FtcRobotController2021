package org.firstinspires.ftc.teamcode.drivers;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.controllers.IController;

/**
 * Interface for classes that drive the robot. Drivers take inputs from Controllers and convert
 * into robot motion
 */
public interface IDriver {
    /**
     * Drives the robot based on inputs from the controller
     * @param controller Gives inputs to drive the robot
     */
    void drive(IController controller);
}
