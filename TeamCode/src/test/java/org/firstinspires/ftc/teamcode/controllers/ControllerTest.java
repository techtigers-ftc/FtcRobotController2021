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
    public double leftX;
    public double leftY;
    public double rightX;
    public double leftTrigger;
    public double rightTrigger;
    public boolean leftBumper;
    public boolean rightBumper;

    public GamepadInputs(double leftX, double leftY, double rightX, double leftTrigger,
                         double rightTrigger, boolean leftBumper, boolean rightBumper) {

        this.leftX = leftX;
        this.leftY = leftY;
        this.rightX = rightX;
        this.leftTrigger = leftTrigger;
        this.rightTrigger = rightTrigger;
        this.leftBumper = leftBumper;
        this.rightBumper = rightBumper;
    }

    public GamepadInputs(double leftX, double leftY, double rightX, double leftTrigger,
                         double rightTrigger) {
        this(leftX, leftY, rightX, leftTrigger, rightTrigger, false, false);
    }

    public GamepadInputs(double leftX, double leftY, double rightX) {
        this(leftX, leftY, rightX, 0.0, 0.0);
    }
}

class ControllerOutputs{

    public double drivePower;
    public double driveDirection;
    public double turnPower;
    public double intakePower;
    public double spinPower;

    public ControllerOutputs(double drivePower, double driveDirection, double turnPower,
                             double intakePower, double spinPower){

        this.driveDirection = driveDirection;
        this.drivePower = drivePower;
        this.turnPower = turnPower;
        this.intakePower = intakePower;
        this.spinPower = spinPower;
    }

    public ControllerOutputs(double drivePower, double driveDirection, double turnPower){
        this(drivePower, driveDirection, turnPower, 0.0, 0.0);
    }
}
public class ControllerTest {

    private Gamepad mockGamepad;

    private DefaultController initController(){
        mockGamepad = mock(Gamepad.class);
        return new DefaultController(mockGamepad);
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
                ),
                Arguments.of(
                        "Intake Forward 100%",
                        new GamepadInputs(0, 0, 0, 0, 1),
                        new ControllerOutputs(0, 0,0, 1, 0)
                ),
                Arguments.of(
                        "Intake Forward 50%",
                        new GamepadInputs(0, 0, 0, 0, 0.5),
                        new ControllerOutputs(0, 0,0, 0.5, 0)
                ),
                Arguments.of(
                        "Intake Reverse 100%",
                        new GamepadInputs(0, 0, 0, 1, 0),
                        new ControllerOutputs(0, 0,0, -1, 0)
                ),
                Arguments.of(
                        "Intake Reverse 50%",
                        new GamepadInputs(0, 0, 0, 0.5, 0),
                        new ControllerOutputs(0, 0,0, -0.5, 0)
                ),
                Arguments.of(
                        "Intake Both Triggers 100%",
                        new GamepadInputs(0, 0, 0, 1, 1),
                        new ControllerOutputs(0, 0,0, 0, 0)
                ),
                Arguments.of(
                        "Intake Both Triggers 50%",
                        new GamepadInputs(0, 0, 0, 0.5, 0.5),
                        new ControllerOutputs(0, 0,0, 0, 0)
                ),
                Arguments.of(
                        "Intake LT 100% RT 50%",
                        new GamepadInputs(0, 0, 0, 1, 0.5),
                        new ControllerOutputs(0, 0,0, -0.5, 0)
                ),
                Arguments.of(
                        "Intake LT 50% RT 100%",
                        new GamepadInputs(0, 0, 0, 0.5, 1),
                        new ControllerOutputs(0, 0,0, 0.5, 0)
                ),
                Arguments.of(
                        "Drive Forward 100% Intake Forward 100%",
                        new GamepadInputs(0, -1, 0, 0, 1),
                        new ControllerOutputs(1, Math.PI/2,0, 1, 0)
                ),
                Arguments.of(
                        "Drive Forward 50% Intake Forward 100%",
                        new GamepadInputs(0, -0.5, 0, 0, 1),
                        new ControllerOutputs(0.5, Math.PI/2,0, 1, 0)
                ),
                Arguments.of(
                        "Drive Reverse 100% Intake Forward 100%",
                        new GamepadInputs(0, 1, 0, 0, 1),
                        new ControllerOutputs(1, Math.PI*1.5,0, 1, 0)
                ),
                Arguments.of(
                        "Drive Reverse 50% Intake Forward 100%",
                        new GamepadInputs(0, 0.5, 0, 0, 1),
                        new ControllerOutputs(0.5, Math.PI*1.5,0, 1, 0)
                ),
                Arguments.of(
                        "Turn Right 100% Intake Forward 100%",
                        new GamepadInputs(0, 0, 1, 0, 1),
                        new ControllerOutputs(0, 0,1, 1, 0)
                ),
                Arguments.of(
                        "Turn Right 50% Intake Forward 100%",
                        new GamepadInputs(0, 0, 0.5, 0, 1),
                        new ControllerOutputs(0, 0,0.5, 1, 0)
                ),
                Arguments.of(
                        "Turn Left 100% Intake Forward 100%",
                        new GamepadInputs(0, 0, 1, 0, 1),
                        new ControllerOutputs(0, 0,1, 1, 0)
                ),
                Arguments.of(
                        "Turn Left 50% Intake Forward 100%",
                        new GamepadInputs(0, 0, 0.5, 0, 1),
                        new ControllerOutputs(0, 0,0.5, 1, 0)
                ),
                Arguments.of(
                        "Spin Forward",
                        new GamepadInputs(0, 0, 0, 0, 0,
                                false, true),
                        new ControllerOutputs(0, 0,0, 0, 1)
                ),
                Arguments.of(
                        "Spin Backward",
                        new GamepadInputs(0, 0, 0, 0, 0,
                                true, false),
                        new ControllerOutputs(0, 0,0, 0, -1)
                ),
                Arguments.of(
                        "Both Bumpers",
                        new GamepadInputs(0, 0, 0, 0, 0,
                                true, true),
                        new ControllerOutputs(0, 0,0, 0, 0)
                ),
                Arguments.of(
                        "Spin Forward Intake Forward 100%",
                        new GamepadInputs(0, 0, 0, 0, 1,
                                false, true),
                        new ControllerOutputs(0, 0,0, 1, 1)
                ),
                Arguments.of(
                        "Spin Forward Intake Forward 50%",
                        new GamepadInputs(0, 0, 0, 0, 0.5,
                                false, true),
                        new ControllerOutputs(0, 0,0, 0.5, 1)
                ),
                Arguments.of(
                        "Spin Reverse Intake Forward 100%",
                        new GamepadInputs(0, 0, 0, 0, 1,
                                true, false),
                        new ControllerOutputs(0, 0,0, 1, -1)
                ),
                Arguments.of(
                        "Spin Reverse Intake Forward 50%",
                        new GamepadInputs(0, 0, 0, 0, 0.5,
                                true, false),
                        new ControllerOutputs(0, 0,0, 0.5, -1)
                ),
                Arguments.of(
                        "Spin Forward Drive Forward 100%",
                        new GamepadInputs(0, -1, 0, 0, 0,
                                false, true),
                        new ControllerOutputs(1, Math.PI/2,0, 0, 1)
                ),
                Arguments.of(
                        "Spin Forward Turn Right 100%",
                        new GamepadInputs(0, 0, 1, 0, 0,
                                false, true),
                        new ControllerOutputs(0, 0,1, 0, 1)
                ),
                Arguments.of(
                        "Spin Forward Intake Forward 100% Drive Forward 100% Turn Right 100%",
                        new GamepadInputs(0, -1, 1, 0, 1,
                                false, true),
                        new ControllerOutputs(1, Math.PI/2,1, 1, 1)
                )
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForController")
    public void testController(String name, GamepadInputs inputs, ControllerOutputs expected ){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = (float) inputs.leftX;
        this.mockGamepad.left_stick_y = (float) inputs.leftY;
        this.mockGamepad.right_stick_x = (float) inputs.rightX;
        this.mockGamepad.left_trigger = (float) inputs.leftTrigger;
        this.mockGamepad.right_trigger = (float) inputs.rightTrigger;
        this.mockGamepad.left_bumper = inputs.leftBumper;
        this.mockGamepad.right_bumper = inputs.rightBumper;


        controller.update();

        double delta = 0.001;
        assertEquals(expected.driveDirection, controller.getDriveDirection(), delta);
        assertEquals(expected.drivePower, controller.getDrivePower(), delta);
        assertEquals(expected.turnPower,controller.getTurnPower(), delta);
        assertEquals(expected.intakePower, controller.getIntakePower(), delta);
        assertEquals(expected.spinPower,controller.getSpinPower(), delta);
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
