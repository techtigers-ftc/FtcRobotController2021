package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockingDetails;

class GamepadInputs {
    public float leftX;
    public float leftY;
    public float rightX;

    public GamepadInputs(float leftX, float leftY, float rightX) {

        this.leftX = leftX;
        this.leftY = leftY;
        this.rightX = rightX;
    }
}

class ControllerOutputs{

    public double drivePower;
    public double driveDirection;
    public double turnPower;

    public ControllerOutputs(double drivePower, double driveDirection, double turnPower){

        this.driveDirection = driveDirection;
        this.drivePower = drivePower;
        this.turnPower = turnPower;
    }
}
public class ControllerTest {

    private Gamepad mockGamepad;

    private DefaultController initController(){
        mockGamepad = mock(Gamepad.class);
        DefaultController controller = new DefaultController(mockGamepad);
        return controller;
    }

    private static Stream<Arguments> providesParametersForController() {

        return Stream.of(
                Arguments.of(
                        "No inputs",
                        new GamepadInputs(0, 0, 0),
                        new ControllerOutputs(0, 0, 0)
                ),
                Arguments.of(
                        "Strafe Left",
                        new GamepadInputs(-1, 0, 0),
                        new ControllerOutputs(1, Math.PI, 0)
                ),
                Arguments.of(
                        "Strafe Right",
                        new GamepadInputs(1, 0, 0),
                        new ControllerOutputs(1, 0, 0)
                ),
                Arguments.of(
                        "Drive Reverse",
                        new GamepadInputs(0, 1, 0),
                        new ControllerOutputs(1, Math.PI*1.5, 0)
                ),
                Arguments.of(
                        "Drive Forward",
                        new GamepadInputs(0, -1, 0),
                        new ControllerOutputs(1, Math.PI/2, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal",
                        new GamepadInputs(1, -1, 0),
                        new ControllerOutputs(1, Math.PI/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal",
                        new GamepadInputs(-1, -1, 0),
                        new ControllerOutputs(1, Math.PI*3/4, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal Reverse",
                        new GamepadInputs(1, 1, 0),
                        new ControllerOutputs(1, Math.PI*7/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal Reverse",
                        new GamepadInputs(-1, 1, 0),
                        new ControllerOutputs(1, Math.PI*5/4, 0)
                ),


                Arguments.of(
                        "Strafe Left 50%",
                        new GamepadInputs(-0.5f, 0, 0),
                        new ControllerOutputs(.5, Math.PI, 0)
                ),
                Arguments.of(
                        "Strafe Right 50%",
                        new GamepadInputs(.5f, 0, 0),
                        new ControllerOutputs(.5, 0, 0)
                ),
                Arguments.of(
                        "Drive Reverse 50%",
                        new GamepadInputs(0, .5f, 0),
                        new ControllerOutputs(.5, Math.PI*1.5, 0)
                ),
                Arguments.of(
                        "Drive Forward 50%",
                        new GamepadInputs(0, -.5f, 0),
                        new ControllerOutputs(.5, Math.PI/2, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal 50%",
                        new GamepadInputs(.5f, -.5f, 0),
                        new ControllerOutputs(.5*Math.sqrt(2), Math.PI/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal 50%",
                        new GamepadInputs(-.5f, -.5f, 0),
                        new ControllerOutputs(.5*Math.sqrt(2), Math.PI*3/4, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal Reverse 50%",
                        new GamepadInputs(.5f, .5f, 0),
                        new ControllerOutputs(.5*Math.sqrt(2), Math.PI*7/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal Reverse 50%",
                        new GamepadInputs(-.5f, .5f, 0),
                        new ControllerOutputs(.5*Math.sqrt(2), Math.PI*5/4, 0)
                ),
                Arguments.of(
                        "Turn Right 50%",
                        new GamepadInputs(0, 0, .5f),
                        new ControllerOutputs(0, 0,.5)
                ),
                Arguments.of(
                        "Turn Left 50%",
                        new GamepadInputs(0, 0, -.5f),
                        new ControllerOutputs(0, 0,-.5)
                ),
                Arguments.of(
                        "Turn Right 100%",
                        new GamepadInputs(0, 0, 1),
                        new ControllerOutputs(0, 0,1)
                ),
                Arguments.of(
                        "Turn Left 100%",
                        new GamepadInputs(0, 0, -1),
                        new ControllerOutputs(0, 0,-1)
                )
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForController")
    public void testController(String name, GamepadInputs inputs, ControllerOutputs expected ){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = inputs.leftX;
        this.mockGamepad.left_stick_y = inputs.leftY;
        this.mockGamepad.right_stick_x = inputs.rightX;

        controller.update();

        double delta = 0.001;
        assertEquals(expected.driveDirection, controller.getDriveDirection(), delta);
        assertEquals(expected.drivePower, controller.getDrivePower(), delta);
        assertEquals(expected.turnPower,controller.getTurnPower(), delta);
    }




















//
//    @Test()
//    public void testForward(){
//        DefaultController controller = this.initController();
//        this.mockGamepad.left_stick_x = 0;
//        this.mockGamepad.left_stick_y = 1;
//        controller.update();
//        assertEquals( (double) controller.getDriveDirection(), 0);
//        assertEquals(controller.getDrivePower(), 1);
//    }
//
//    @Test()
//    public void testRight(){
//        DefaultController controller = this.initController();
//        this.mockGamepad.left_stick_x = 1;
//        this.mockGamepad.left_stick_y = 0;
//        controller.update();
//        assertEquals( (double) controller.getDriveDirection(), (double) Math.PI/2);
//        assertEquals(controller.getDrivePower(), 1);
//    }
//    @Test()
//    public void testLeft(){
//        DefaultController controller = this.initController();
//        this.mockGamepad.left_stick_x = -1;
//        this.mockGamepad.left_stick_y = 0;
//        controller.update();
//        assertEquals(round(controller.getDriveDirection()), round(Math.PI*3/2));
//        assertEquals(controller.getDrivePower(), 1);
//    }
//    @Test()
//    public void testBack(){
//        DefaultController controller = this.initController();
//        this.mockGamepad.left_stick_x = 0;
//        this.mockGamepad.left_stick_y = -1;
//        controller.update();
//        assertEquals(round(controller.getDriveDirection()),0);
//        assertEquals(controller.getDrivePower(), 1);
//    }
//
//    @Test()
//    public void testRightDiagonal(){
//        DefaultController controller = this.initController();
//        this.mockGamepad.left_stick_x = 1;
//        this.mockGamepad.left_stick_y = 1;
//        controller.update();
//
//        assertEquals( (double) controller.getDriveDirection(), (double) Math.PI/4);
//        assertEquals(round(controller.getDrivePower()), round(Math.sqrt(2)));
//    }
//    @Test()
//    public void testPower(){
//        DefaultController controller = this.initController();
//        this.mockGamepad.left_stick_x = -1;
//        this.mockGamepad.left_stick_y = 1;
//        controller.update();
//
//        assertEquals( round(controller.getDrivePower()), round(Math.sqrt(2)));
//
//    }
//    @Test()
//    public void testDownLeftDiagonal(){
//        DefaultController controller = this.initController();
//        this.mockGamepad.left_stick_x = -1;
//        this.mockGamepad.left_stick_y = -1;
//        controller.update();
//
//        assertEquals( round(controller.getDriveDirection()), round(Math.PI + Math.PI/4));
//        assertEquals(round(controller.getDrivePower()), round(Math.sqrt(2)));
//    }


}
