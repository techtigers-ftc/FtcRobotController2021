package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class DriverGamepadInputs {
    public double leftX;
    public double leftY;
    public double rightX;
    public double leftTrigger;
    public double rightTrigger;
    public boolean leftBumper;
    public boolean rightBumper;
    public boolean b;
    public boolean dpadUp;
    public boolean dpadDown;
    public boolean dpadRight;
    public boolean a;
    public boolean x;
    public boolean y;

    public DriverGamepadInputs(){
        this.leftX = 0;
        this.leftY = 0;
        this.rightX = 0;
        this.leftTrigger = 0;
        this.rightTrigger = 0;
        this.leftBumper = false;
        this.rightBumper = false;
        this.dpadDown = false;
        this.dpadUp = false;
        this.dpadRight = false;
        this.a = false;
        this.x = false;
        this.y = false;
        this.b = false;
    }


    public DriverGamepadInputs(double leftX, double leftY, double rightX, double leftTrigger,
                               double rightTrigger, boolean leftBumper, boolean rightBumper,
                               boolean dpadUp, boolean dpadDown, boolean dpadRight, boolean a, boolean x,
                               boolean y, boolean b) {

        this.leftX = leftX;
        this.leftY = leftY;
        this.rightX = rightX;
        this.leftTrigger = leftTrigger;
        this.rightTrigger = rightTrigger;
        this.leftBumper = leftBumper;
        this.rightBumper = rightBumper;
        this.dpadDown = dpadDown;
        this.dpadUp = dpadUp;
        this.dpadRight = dpadRight;
        this.a = a;
        this.x = x;
        this.y = y;
        this.b = b;

    }
    public DriverGamepadInputs(double leftX, double leftY, double rightX, double leftTrigger,
                               double rightTrigger, boolean leftBumper, boolean rightBumper) {
        this(leftX,leftY,rightX,leftTrigger,rightTrigger,leftBumper,rightBumper,false,false,false, false, false, false, false);

    }

    public DriverGamepadInputs(double leftX, double leftY, double rightX, double leftTrigger,
                               double rightTrigger) {
        this(leftX, leftY, rightX, leftTrigger, rightTrigger, false, false);
    }

    public DriverGamepadInputs(double leftX, double leftY, double rightX) {
        this(leftX, leftY, rightX, 0.0, 0.0);
    }

    public DriverGamepadInputs(boolean dpadUp, boolean dpadDown, boolean dpadRight, boolean a, boolean x, boolean y, boolean b){
        this(0,0,0,0,0, false, false, dpadUp,dpadDown, dpadRight, a, x, y, b);
    }


    public static DriverGamepadInputs createNoInputs(){
        return new DriverGamepadInputs();
    }

    public static DriverGamepadInputs createForLeftStick(double x, double y){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.leftX = x;
        inputs.leftY = y;
        return inputs;
    }

    public static DriverGamepadInputs createForRightStick(double x){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.rightX = x;
        return inputs;
    }

    public static DriverGamepadInputs createForTriggers(double left, double right){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.leftTrigger = left;
        inputs.rightTrigger = right;
        return inputs;
    }

    public static DriverGamepadInputs createForLeftStickAndTriggers(double leftX, double leftY, double leftTrigger, double rightTrigger){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.leftX = leftX;
        inputs.leftY = leftY;
        inputs.leftTrigger = leftTrigger;
        inputs.rightTrigger = rightTrigger;
        return inputs;
    }

    public static DriverGamepadInputs createForRightStickAndTriggers(double rightX, double leftTrigger, double rightTrigger){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.rightX = rightX;
        inputs.leftTrigger = leftTrigger;
        inputs.rightTrigger = rightTrigger;
        return inputs;
    }

    public static DriverGamepadInputs createForBumpers(boolean left, boolean right){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.leftBumper = left;
        inputs.rightBumper = right;
        return inputs;
    }

    public static DriverGamepadInputs createForTriggersAndBumpers(double leftTrigger, double rightTrigger,
                                                                  boolean leftBumper, boolean rightBumper){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.leftTrigger = leftTrigger;
        inputs.rightTrigger = rightTrigger;
        inputs.leftBumper = leftBumper;
        inputs.rightBumper = rightBumper;
        return inputs;
    }

    public static DriverGamepadInputs createForLeftStickAndBumpers(double leftX, double leftY,
                                                                   boolean leftBumper, boolean rightBumper){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.leftX = leftX;
        inputs.leftY = leftY;
        inputs.leftBumper = leftBumper;
        inputs.rightBumper = rightBumper;
        return inputs;
    }

    public static DriverGamepadInputs createForRightStickAndBumpers(double rightX, boolean leftBumper,
                                                                    boolean rightBumper){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.rightX = rightX;
        inputs.leftBumper = leftBumper;
        inputs.rightBumper = rightBumper;
        return inputs;
    }

    public static DriverGamepadInputs createForLeftStickRightStickTriggersAndBumpers(double leftX, double leftY,
                                                                                     double rightX, double leftTrigger,
                                                                                     double rightTrigger, boolean leftBumper,
                                                                                     boolean rightBumper){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.leftX = leftX;
        inputs.leftY = leftY;
        inputs.rightX = rightX;
        inputs.leftTrigger = leftTrigger;
        inputs.rightTrigger = rightTrigger;
        inputs.leftBumper = leftBumper;
        inputs.rightBumper = rightBumper;
        return inputs;
    }

    public static DriverGamepadInputs createForDpad(boolean dpadUp, boolean dpadDown, boolean dpadRight){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.dpadUp = dpadUp;
        inputs.dpadDown = dpadDown;
        inputs.dpadRight = dpadRight;
        return inputs;
    }

    public static DriverGamepadInputs createForABXY(boolean a, boolean b, boolean x, boolean y){
        DriverGamepadInputs inputs = new DriverGamepadInputs();
        inputs.a = a;
        inputs.b = b;
        inputs.x = x;
        inputs.y = y;
        return inputs;
    }

}

class DriverControllerOutputs {

    public double drivePower;
    public double driveDirection;
    public double turnPower;
    public double intakePower;
    public double spinPower;
    public DropperActions dropperActions;

    public DriverControllerOutputs(double drivePower, double driveDirection, double turnPower,
                                   double intakePower, double spinPower, DropperActions dropperActions){

        this.driveDirection = driveDirection;
        this.drivePower = drivePower;
        this.turnPower = turnPower;
        this.intakePower = intakePower;
        this.spinPower = spinPower;
        this.dropperActions = dropperActions;
    }

    public DriverControllerOutputs(double drivePower, double driveDirection, double turnPower, double intakePower, double spinPower){
        this(drivePower, driveDirection, turnPower, intakePower, spinPower, DropperActions.NONE);
    }
    public DriverControllerOutputs(double drivePower, double driveDirection, double turnPower){
        this(drivePower, driveDirection, turnPower, 0.0, 0.0);
    }
}

public class DriverControllerTest {

    private Gamepad mockGamepad;

    private DriverController initController(){
        mockGamepad = mock(Gamepad.class);
        return new DriverController(mockGamepad);
    }

    private static Stream<Arguments> providesParametersForController() {

        return Stream.of(
                Arguments.of(
                        "No inputs",
                        DriverGamepadInputs.createNoInputs(),
                        new DriverControllerOutputs(0, Math.PI, 0)
                ),
                Arguments.of(
                        "Strafe Left",
                        DriverGamepadInputs.createForLeftStick(-1, 0),
                        new DriverControllerOutputs(1, 0, 0)
                ),
                Arguments.of(
                        "Strafe Right",
                        DriverGamepadInputs.createForLeftStick(1, 0),
                        new DriverControllerOutputs(1, Math.PI, 0)
                ),
                Arguments.of(
                        "Drive Reverse",
                        DriverGamepadInputs.createForLeftStick(0, 1),
                        new DriverControllerOutputs(1, Math.PI*1.5, 0)
                ),
                Arguments.of(
                        "Drive Forward",
                        DriverGamepadInputs.createForLeftStick(0, -1),
                        new DriverControllerOutputs(1, Math.PI/2, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal",
                        DriverGamepadInputs.createForLeftStick(1, -1),
                        new DriverControllerOutputs(1, Math.PI*3/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal",
                        DriverGamepadInputs.createForLeftStick(-1, -1),
                        new DriverControllerOutputs(1, Math.PI/4, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal Reverse",
                        DriverGamepadInputs.createForLeftStick(1, 1),
                        new DriverControllerOutputs(1, Math.PI*5/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal Reverse",
                        DriverGamepadInputs.createForLeftStick(-1, 1),
                        new DriverControllerOutputs(1, Math.PI*7/4, 0)
                ),


                Arguments.of(
                        "Strafe Left 50%",
                        DriverGamepadInputs.createForLeftStick(-0.5, 0),
                        new DriverControllerOutputs(.5, 0, 0)
                ),
                Arguments.of(
                        "Strafe Right 50%",
                        DriverGamepadInputs.createForLeftStick(0.5, 0),
                        new DriverControllerOutputs(.5, Math.PI, 0)
                ),
                Arguments.of(
                        "Drive Reverse 50%",
                        DriverGamepadInputs.createForLeftStick(0, 0.5),
                        new DriverControllerOutputs(.5, Math.PI*1.5, 0)
                ),
                Arguments.of(
                        "Drive Forward 50%",
                        DriverGamepadInputs.createForLeftStick(0, -0.5),
                        new DriverControllerOutputs(.5, Math.PI/2, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal 50%",
                        DriverGamepadInputs.createForLeftStick(0.5, -0.5),
                        new DriverControllerOutputs(.5*Math.sqrt(2), Math.PI*3/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal 50%",
                        DriverGamepadInputs.createForLeftStick(-0.5, -0.5),
                        new DriverControllerOutputs(.5*Math.sqrt(2), Math.PI/4, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal Reverse 50%",
                        DriverGamepadInputs.createForLeftStick(0.5, 0.5),
                        new DriverControllerOutputs(.5*Math.sqrt(2), Math.PI*5/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal Reverse 50%",
                        DriverGamepadInputs.createForLeftStick(-0.5, 0.5),
                        new DriverControllerOutputs(.5*Math.sqrt(2), Math.PI*7/4, 0)
                ),
                Arguments.of(
                        "Turn Right 50%",
                        DriverGamepadInputs.createForRightStick(0.5),
                        new DriverControllerOutputs(0, Math.PI,.5)
                ),
                Arguments.of(
                        "Turn Left 50%",
                        DriverGamepadInputs.createForRightStick(-0.5),
                        new DriverControllerOutputs(0, Math.PI,-.5)
                ),
                Arguments.of(
                        "Turn Right 100%",
                        DriverGamepadInputs.createForRightStick(1),
                        new DriverControllerOutputs(0, Math.PI,1)
                ),
                Arguments.of(
                        "Turn Left 100%",
                        DriverGamepadInputs.createForRightStick(-1),
                        new DriverControllerOutputs(0, Math.PI,-1)
                )
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForController")
    public void testController(String name, DriverGamepadInputs inputs, DriverControllerOutputs expected ){
        DriverController controller = this.initController();
        this.mockGamepad.left_stick_x = (float) inputs.leftX;
        this.mockGamepad.left_stick_y = (float) inputs.leftY;
        this.mockGamepad.right_stick_x = (float) inputs.rightX;
        this.mockGamepad.left_trigger = (float) inputs.leftTrigger;
        this.mockGamepad.right_trigger = (float) inputs.rightTrigger;
        this.mockGamepad.left_bumper = inputs.leftBumper;
        this.mockGamepad.right_bumper = inputs.rightBumper;
        this.mockGamepad.dpad_down = inputs.dpadDown;
        this.mockGamepad.dpad_up = inputs.dpadUp;
        this.mockGamepad.dpad_right = inputs.dpadRight;
        this.mockGamepad.a = inputs.a;
        this.mockGamepad.x = inputs.x;
        this.mockGamepad.y = inputs.y;
        this.mockGamepad.b = inputs.b;


        controller.update();

        double delta = 0.001;
        assertEquals(expected.driveDirection, controller.getDriveDirection(), delta);
        assertEquals(expected.drivePower, controller.getDrivePower(), delta);
        assertEquals(expected.turnPower,controller.getTurnPower(), delta);
        assertEquals(expected.intakePower, controller.getIntakePower(), delta);
        assertEquals(expected.spinPower,controller.getSpinPower(), delta);
        assertEquals(expected.dropperActions, controller.getDropperAction());

    }

    @Test
    @DisplayName("Null Gamepad")
    public void testNullGamepad() {
        assertThrows(IllegalArgumentException.class, () -> {
            DriverController controller = new DriverController(null);
        });
    }
}
