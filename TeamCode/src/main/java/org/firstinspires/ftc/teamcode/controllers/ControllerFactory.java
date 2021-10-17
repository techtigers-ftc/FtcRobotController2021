package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

public class ControllerFactory {


    public IController getController(String controller, Gamepad gamepad){

        if (controller == "DefaultController"){
            IController controllerObj = new DefaultController(gamepad);
            return controllerObj;
        }

        else;

        IController controllerObj = new DefaultController(gamepad);
        return controllerObj;
    }
}
