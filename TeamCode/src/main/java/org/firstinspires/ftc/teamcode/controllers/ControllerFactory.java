package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

/**
 * Returns the correct controller cobject based on input
 */

public class ControllerFactory {

    /**
     *
     * @param controller which controller to return
     * @param gamepad gamepad object
     * @return controller object
     * @throws Exception if invalid controlle name is inputed
     */
    public static IController getController(String controller, Gamepad gamepad) throws Exception {

        if (controller == "DefaultController"){
            IController controllerObj = new DefaultController(gamepad);
            return controllerObj;
        }

        else;

        throw new Exception("please pass a valid controller");
    }
}
