package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

class GamepadInputs {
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

    public GamepadInputs(){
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


    public GamepadInputs(double leftX, double leftY, double rightX, double leftTrigger,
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
    public GamepadInputs(double leftX, double leftY, double rightX, double leftTrigger,
                         double rightTrigger, boolean leftBumper, boolean rightBumper) {
        this(leftX,leftY,rightX,leftTrigger,rightTrigger,leftBumper,rightBumper,false,false,false, false, false, false, false);

    }

    public GamepadInputs(double leftX, double leftY, double rightX, double leftTrigger,
                         double rightTrigger) {
        this(leftX, leftY, rightX, leftTrigger, rightTrigger, false, false);
    }

    public GamepadInputs(double leftX, double leftY, double rightX) {
        this(leftX, leftY, rightX, 0.0, 0.0);
    }

    public GamepadInputs(boolean dpadUp, boolean dpadDown, boolean dpadRight, boolean a,boolean x,boolean y, boolean b){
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

class ControllerOutputs{

    public double drivePower;
    public double driveDirection;
    public double turnPower;
    public double intakePower;
    public double spinPower;
    public DropperActions dropperActions;

    public ControllerOutputs(double drivePower, double driveDirection, double turnPower,
                             double intakePower, double spinPower, DropperActions dropperActions){

        this.driveDirection = driveDirection;
        this.drivePower = drivePower;
        this.turnPower = turnPower;
        this.intakePower = intakePower;
        this.spinPower = spinPower;
        this.dropperActions = dropperActions;
    }

    public ControllerOutputs(double drivePower, double driveDirection, double turnPower, double intakePower,double spinPower){
        this(drivePower, driveDirection, turnPower, intakePower, spinPower, DropperActions.NONE);
    }
    public ControllerOutputs(double drivePower, double driveDirection, double turnPower){
        this(drivePower, driveDirection, turnPower, 0.0, 0.0);
    }
}
public class DefaultControllerTest {

    private Gamepad mockGamepad;

    private DefaultController initController(){
        mockGamepad = mock(Gamepad.class);
        return new DefaultController(mockGamepad);
    }

    private static Stream<Arguments> providesParametersForController() {

        return Stream.of(
                Arguments.of(
                        "No inputs",
                        DriverGamepadInputs.createNoInputs(),
                        new DriverControllerOutputs(0, 0, 0)
                ),
                Arguments.of(
                        "Strafe Left",
                        DriverGamepadInputs.createForLeftStick(-1, 0),
                        new DriverControllerOutputs(1, Math.PI, 0)
                ),
                Arguments.of(
                        "Strafe Right",
                        DriverGamepadInputs.createForLeftStick(1, 0),
                        new DriverControllerOutputs(1, 0, 0)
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
                        new DriverControllerOutputs(1, Math.PI/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal",
                        DriverGamepadInputs.createForLeftStick(-1, -1),
                        new DriverControllerOutputs(1, Math.PI*3/4, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal Reverse",
                        DriverGamepadInputs.createForLeftStick(1, 1),
                        new DriverControllerOutputs(1, Math.PI*7/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal Reverse",
                        DriverGamepadInputs.createForLeftStick(-1, 1),
                        new DriverControllerOutputs(1, Math.PI*5/4, 0)
                ),


                Arguments.of(
                        "Strafe Left 50%",
                        DriverGamepadInputs.createForLeftStick(-0.5, 0),
                        new DriverControllerOutputs(.5, Math.PI, 0)
                ),
                Arguments.of(
                        "Strafe Right 50%",
                        DriverGamepadInputs.createForLeftStick(0.5, 0),
                        new DriverControllerOutputs(.5, 0, 0)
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
                        new DriverControllerOutputs(.5*Math.sqrt(2), Math.PI/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal 50%",
                        DriverGamepadInputs.createForLeftStick(-0.5, -0.5),
                        new DriverControllerOutputs(.5*Math.sqrt(2), Math.PI*3/4, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal Reverse 50%",
                        DriverGamepadInputs.createForLeftStick(0.5, 0.5),
                        new DriverControllerOutputs(.5*Math.sqrt(2), Math.PI*7/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal Reverse 50%",
                        DriverGamepadInputs.createForLeftStick(-0.5, 0.5),
                        new DriverControllerOutputs(.5*Math.sqrt(2), Math.PI*5/4, 0)
                ),
                Arguments.of(
                        "Turn Right 50%",
                        DriverGamepadInputs.createForRightStick(0.5),
                        new DriverControllerOutputs(0, 0,.5)
                ),
                Arguments.of(
                        "Turn Left 50%",
                        DriverGamepadInputs.createForRightStick(-0.5),
                        new DriverControllerOutputs(0, 0,-.5)
                ),
                Arguments.of(
                        "Turn Right 100%",
                        DriverGamepadInputs.createForRightStick(1),
                        new DriverControllerOutputs(0, 0,1)
                ),
                Arguments.of(
                        "Turn Left 100%",
                        DriverGamepadInputs.createForRightStick(-1),
                        new DriverControllerOutputs(0, 0,-1)
                ),
                Arguments.of(
                        "Intake Forward 100%",
                        DriverGamepadInputs.createForTriggers(0, 1),
                        new DriverControllerOutputs(0, 0,0, 1, 0)
                ),
                Arguments.of(
                        "Intake Forward 50%",
                        DriverGamepadInputs.createForTriggers(0, 0.5),
                        new DriverControllerOutputs(0, 0,0, 0.5, 0)
                ),
                Arguments.of(
                        "Intake Reverse 100%",
                        DriverGamepadInputs.createForTriggers(1, 0),
                        new DriverControllerOutputs(0, 0,0, -1, 0)
                ),
                Arguments.of(
                        "Intake Reverse 50%",
                        DriverGamepadInputs.createForTriggers(0.5, 0),
                        new DriverControllerOutputs(0, 0,0, -0.5, 0)
                ),
                Arguments.of(
                        "Intake Both Triggers 100%",
                        DriverGamepadInputs.createForTriggers(1, 1),
                        new DriverControllerOutputs(0, 0,0, 0, 0)
                ),
                Arguments.of(
                        "Intake Both Triggers 50%",
                        DriverGamepadInputs.createForTriggers(0.5, 0.5),
                        new DriverControllerOutputs(0, 0,0, 0, 0)
                ),
                Arguments.of(
                        "Intake LT 100% RT 50%",
                        DriverGamepadInputs.createForTriggers(1, 0.5),
                        new DriverControllerOutputs(0, 0,0, -0.5, 0)
                ),
                Arguments.of(
                        "Intake LT 50% RT 100%",
                        DriverGamepadInputs.createForTriggers(0.5, 1),
                        new DriverControllerOutputs(0, 0,0, 0.5, 0)
                ),
                Arguments.of(
                        "Drive Forward 100% Intake Forward 100%",
                        DriverGamepadInputs.createForLeftStickAndTriggers(0, -1, 0, 1),
                        new DriverControllerOutputs(1, Math.PI/2,0, 1, 0)
                ),
                Arguments.of(
                        "Drive Forward 50% Intake Forward 100%",
                        DriverGamepadInputs.createForLeftStickAndTriggers(0, -0.5, 0, 1),
                        new DriverControllerOutputs(0.5, Math.PI/2,0, 1, 0)
                ),
                Arguments.of(
                        "Drive Reverse 100% Intake Forward 100%",
                        DriverGamepadInputs.createForLeftStickAndTriggers(0, 1, 0, 1),
                        new DriverControllerOutputs(1, Math.PI*1.5,0, 1, 0)
                ),
                Arguments.of(
                        "Drive Reverse 50% Intake Forward 100%",
                        DriverGamepadInputs.createForLeftStickAndTriggers(0, 0.5, 0, 1),
                        new DriverControllerOutputs(0.5, Math.PI*1.5,0, 1, 0)
                ),
                Arguments.of(
                        "Turn Right 100% Intake Forward 100%",
                        DriverGamepadInputs.createForRightStickAndTriggers(1, 0, 1),
                        new DriverControllerOutputs(0, 0,1, 1, 0)
                ),
                Arguments.of(
                        "Turn Right 50% Intake Forward 100%",
                        DriverGamepadInputs.createForRightStickAndTriggers(0.5, 0, 1),
                        new DriverControllerOutputs(0, 0,0.5, 1, 0)
                ),
                Arguments.of(
                        "Turn Left 100% Intake Forward 100%",
                        DriverGamepadInputs.createForRightStickAndTriggers(-1, 0, 1),
                        new DriverControllerOutputs(0, 0,-1, 1, 0)
                ),
                Arguments.of(
                        "Turn Left 50% Intake Forward 100%",
                        DriverGamepadInputs.createForRightStickAndTriggers(-0.5, 0, 1),
                        new DriverControllerOutputs(0, 0,-0.5, 1, 0)
                ),
                Arguments.of(
                        "Spin Forward",
                        DriverGamepadInputs.createForBumpers(false, true),
                        new DriverControllerOutputs(0, 0,0, 0, 1)
                ),
                Arguments.of(
                        "Spin Backward",
                        DriverGamepadInputs.createForBumpers(true, false),
                        new DriverControllerOutputs(0, 0,0, 0, -1)
                ),
                Arguments.of(
                        "Both Bumpers",
                        DriverGamepadInputs.createForBumpers(true, true),
                        new DriverControllerOutputs(0, 0,0, 0, 0)
                ),
                Arguments.of(
                        "Spin Forward Intake Forward 100%",
                        DriverGamepadInputs.createForTriggersAndBumpers(0, 1, false, true),
                        new DriverControllerOutputs(0, 0,0, 1, 1)
                ),
                Arguments.of(
                        "Spin Forward Intake Forward 50%",
                        DriverGamepadInputs.createForTriggersAndBumpers(0, 0.5, false, true),
                        new DriverControllerOutputs(0, 0,0, 0.5, 1)
                ),
                Arguments.of(
                        "Spin Reverse Intake Forward 100%",
                        DriverGamepadInputs.createForTriggersAndBumpers(0, 1, true, false),
                        new DriverControllerOutputs(0, 0,0, 1, -1)
                ),
                Arguments.of(
                        "Spin Reverse Intake Forward 50%",
                        DriverGamepadInputs.createForTriggersAndBumpers(0, 0.5, true, false),
                        new DriverControllerOutputs(0, 0,0, 0.5, -1)
                ),
                Arguments.of(
                        "Spin Forward Drive Forward 100%",
                        DriverGamepadInputs.createForLeftStickAndBumpers(0, -1, false, true),
                        new DriverControllerOutputs(1, Math.PI/2,0, 0, 1)
                ),
                Arguments.of(
                        "Spin Forward Turn Right 100%",
                        DriverGamepadInputs.createForRightStickAndBumpers(1,false, true),
                        new DriverControllerOutputs(0, 0,1, 0, 1)
                ),
                Arguments.of(
                        "Spin Forward Intake Forward 100% Drive Forward 100% Turn Right 100%",
                        DriverGamepadInputs.createForLeftStickRightStickTriggersAndBumpers(0, -1,
                                1, 0, 1, false, true),
                        new DriverControllerOutputs(1, Math.PI/2,1, 1, 1)
                ),
// TODO: review and fix
//                Arguments.of(
//                        "Go up",
//                        DriverGamepadInputs.createForDpad(true, false, false),
//                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.MOVE_UP)
//                ),
//                Arguments.of(
//                        "Go down",
//                        DriverGamepadInputs.createForDpad(false, true, false),
//                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.MOVE_DOWN)
//                ),
                Arguments.of(
                        "Drop block",
                        DriverGamepadInputs.createForDpad(false, false, true),
                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.DROP)
                ),
// TODO: review and fix
//                Arguments.of(
//                        "Go to 0",
//                        DriverGamepadInputs.createForABXY(false, true, false, false),
//                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.GOTO_0)
//                ),
                Arguments.of(
                        "Go to 1",
                        DriverGamepadInputs.createForABXY(true, false, false, false),
                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.GOTO_1)
                ),
                Arguments.of(
                        "Go to 2",
                        DriverGamepadInputs.createForABXY(false, false, true, false),
                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.GOTO_2)
                ),
                Arguments.of(
                        "Go to 3",
                        DriverGamepadInputs.createForABXY(false, false, false, true),
                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.GOTO_3)
                ),
                Arguments.of(
                        "Level 1 and 2 pressed at same time",
                        DriverGamepadInputs.createForABXY(true, false, true, false),
                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.GOTO_2)
                ),
                Arguments.of(
                        "Level 2 and 3 pressed at same time",
                        DriverGamepadInputs.createForABXY(false, false, true, true),
                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.GOTO_3)
                ),
                Arguments.of(
                        "Level 1 and 3 pressed at same time",
                        DriverGamepadInputs.createForABXY(true, false, false, true),
                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.GOTO_3)
                )
                // TODO: review and fix
//                Arguments.of(
//                        "Level 0 and 3 pressed at same time",
//                        DriverGamepadInputs.createForABXY(false, true, false, true),
//                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.GOTO_0)
//                ),
//                Arguments.of(
//                        "All 4 buttons pressed at same time",
//                        DriverGamepadInputs.createForABXY(true, true, true, true),
//                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.GOTO_0)
//                ),
//                Arguments.of(
//                        "Right and down pressed at same time",
//                        DriverGamepadInputs.createForDpad(false, true, true),
//                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.MOVE_DOWN)
//                ),
//                Arguments.of(
//                        "Right and up pressed at same time",
//                        DriverGamepadInputs.createForDpad(true, false, true),
//                        new DriverControllerOutputs(0, 0,0, 0, 0, DropperActions.MOVE_UP)
//                )
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForController")
    public void testController(String name, DriverGamepadInputs inputs, DriverControllerOutputs expected ){
        DefaultController controller = this.initController();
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
}
