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


    public static GamepadInputs createNoInputs(){
        return new GamepadInputs();
    }

    public static GamepadInputs createForLeftStick(double x, double y){
        GamepadInputs inputs = new GamepadInputs();
        inputs.leftX = x;
        inputs.leftY = y;
        return inputs;
    }

    public static GamepadInputs createForRightStick(double x){
        GamepadInputs inputs = new GamepadInputs();
        inputs.rightX = x;
        return inputs;
    }

    public static GamepadInputs createForTriggers(double left, double right){
        GamepadInputs inputs = new GamepadInputs();
        inputs.leftTrigger = left;
        inputs.rightTrigger = right;
        return inputs;
    }

    public static GamepadInputs createForLeftStickAndTriggers(double leftX, double leftY, double leftTrigger, double rightTrigger){
        GamepadInputs inputs = new GamepadInputs();
        inputs.leftX = leftX;
        inputs.leftY = leftY;
        inputs.leftTrigger = leftTrigger;
        inputs.rightTrigger = rightTrigger;
        return inputs;
    }

    public static GamepadInputs createForRightStickAndTriggers(double rightX, double leftTrigger, double rightTrigger){
        GamepadInputs inputs = new GamepadInputs();
        inputs.rightX = rightX;
        inputs.leftTrigger = leftTrigger;
        inputs.rightTrigger = rightTrigger;
        return inputs;
    }

    public static GamepadInputs createForBumpers(boolean left, boolean right){
        GamepadInputs inputs = new GamepadInputs();
        inputs.leftBumper = left;
        inputs.rightBumper = right;
        return inputs;
    }

    public static GamepadInputs createForTriggersAndBumpers(double leftTrigger, double rightTrigger,
                                                            boolean leftBumper, boolean rightBumper){
        GamepadInputs inputs = new GamepadInputs();
        inputs.leftTrigger = leftTrigger;
        inputs.rightTrigger = rightTrigger;
        inputs.leftBumper = leftBumper;
        inputs.rightBumper = rightBumper;
        return inputs;
    }

    public static GamepadInputs createForLeftStickAndBumpers(double leftX, double leftY,
                                                            boolean leftBumper, boolean rightBumper){
        GamepadInputs inputs = new GamepadInputs();
        inputs.leftX = leftX;
        inputs.leftY = leftY;
        inputs.leftBumper = leftBumper;
        inputs.rightBumper = rightBumper;
        return inputs;
    }

    public static GamepadInputs createForRightStickAndBumpers(double rightX, boolean leftBumper,
                                                              boolean rightBumper){
        GamepadInputs inputs = new GamepadInputs();
        inputs.rightX = rightX;
        inputs.leftBumper = leftBumper;
        inputs.rightBumper = rightBumper;
        return inputs;
    }

    public static GamepadInputs createForLeftStickRightStickTriggersAndBumpers(double leftX, double leftY,
                                                                               double rightX, double leftTrigger,
                                                                               double rightTrigger, boolean leftBumper,
                                                                               boolean rightBumper){
        GamepadInputs inputs = new GamepadInputs();
        inputs.leftX = leftX;
        inputs.leftY = leftY;
        inputs.rightX = rightX;
        inputs.leftTrigger = leftTrigger;
        inputs.rightTrigger = rightTrigger;
        inputs.leftBumper = leftBumper;
        inputs.rightBumper = rightBumper;
        return inputs;
    }

    public static GamepadInputs createForDpad(boolean dpadUp, boolean dpadDown, boolean dpadRight){
        GamepadInputs inputs = new GamepadInputs();
        inputs.dpadUp = dpadUp;
        inputs.dpadDown = dpadDown;
        inputs.dpadRight = dpadRight;
        return inputs;
    }

    public static GamepadInputs createForABXY(boolean a, boolean b, boolean x, boolean y){
        GamepadInputs inputs = new GamepadInputs();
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
    public SlideActions slideActions;

    public ControllerOutputs(double drivePower, double driveDirection, double turnPower,
                             double intakePower, double spinPower, SlideActions slideActions){

        this.driveDirection = driveDirection;
        this.drivePower = drivePower;
        this.turnPower = turnPower;
        this.intakePower = intakePower;
        this.spinPower = spinPower;
        this.slideActions = slideActions;
    }

    public ControllerOutputs(double drivePower, double driveDirection, double turnPower, double intakePower,double spinPower){
        this(drivePower, driveDirection, turnPower, intakePower, spinPower, null);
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
                        GamepadInputs.createNoInputs(),
                        new ControllerOutputs(0, 0, 0)
                ),
                Arguments.of(
                        "Strafe Left",
                        GamepadInputs.createForLeftStick(-1, 0),
                        new ControllerOutputs(1, Math.PI, 0)
                ),
                Arguments.of(
                        "Strafe Right",
                        GamepadInputs.createForLeftStick(1, 0),
                        new ControllerOutputs(1, 0, 0)
                ),
                Arguments.of(
                        "Drive Reverse",
                        GamepadInputs.createForLeftStick(0, 1),
                        new ControllerOutputs(1, Math.PI*1.5, 0)
                ),
                Arguments.of(
                        "Drive Forward",
                        GamepadInputs.createForLeftStick(0, -1),
                        new ControllerOutputs(1, Math.PI/2, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal",
                        GamepadInputs.createForLeftStick(1, -1),
                        new ControllerOutputs(1, Math.PI/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal",
                        GamepadInputs.createForLeftStick(-1, -1),
                        new ControllerOutputs(1, Math.PI*3/4, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal Reverse",
                        GamepadInputs.createForLeftStick(1, 1),
                        new ControllerOutputs(1, Math.PI*7/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal Reverse",
                        GamepadInputs.createForLeftStick(-1, 1),
                        new ControllerOutputs(1, Math.PI*5/4, 0)
                ),


                Arguments.of(
                        "Strafe Left 50%",
                        GamepadInputs.createForLeftStick(-0.5, 0),
                        new ControllerOutputs(.5, Math.PI, 0)
                ),
                Arguments.of(
                        "Strafe Right 50%",
                        GamepadInputs.createForLeftStick(0.5, 0),
                        new ControllerOutputs(.5, 0, 0)
                ),
                Arguments.of(
                        "Drive Reverse 50%",
                        GamepadInputs.createForLeftStick(0, 0.5),
                        new ControllerOutputs(.5, Math.PI*1.5, 0)
                ),
                Arguments.of(
                        "Drive Forward 50%",
                        GamepadInputs.createForLeftStick(0, -0.5),
                        new ControllerOutputs(.5, Math.PI/2, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal 50%",
                        GamepadInputs.createForLeftStick(0.5, -0.5),
                        new ControllerOutputs(.5*Math.sqrt(2), Math.PI/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal 50%",
                        GamepadInputs.createForLeftStick(-0.5, -0.5),
                        new ControllerOutputs(.5*Math.sqrt(2), Math.PI*3/4, 0)
                ),
                Arguments.of(
                        "Strafe Right Diagonal Reverse 50%",
                        GamepadInputs.createForLeftStick(0.5, 0.5),
                        new ControllerOutputs(.5*Math.sqrt(2), Math.PI*7/4, 0)
                ),
                Arguments.of(
                        "Strafe Left Diagonal Reverse 50%",
                        GamepadInputs.createForLeftStick(-0.5, 0.5),
                        new ControllerOutputs(.5*Math.sqrt(2), Math.PI*5/4, 0)
                ),
                Arguments.of(
                        "Turn Right 50%",
                        GamepadInputs.createForRightStick(0.5),
                        new ControllerOutputs(0, 0,.5)
                ),
                Arguments.of(
                        "Turn Left 50%",
                        GamepadInputs.createForRightStick(-0.5),
                        new ControllerOutputs(0, 0,-.5)
                ),
                Arguments.of(
                        "Turn Right 100%",
                        GamepadInputs.createForRightStick(1),
                        new ControllerOutputs(0, 0,1)
                ),
                Arguments.of(
                        "Turn Left 100%",
                        GamepadInputs.createForRightStick(-1),
                        new ControllerOutputs(0, 0,-1)
                ),
                Arguments.of(
                        "Intake Forward 100%",
                        GamepadInputs.createForTriggers(0, 1),
                        new ControllerOutputs(0, 0,0, 1, 0)
                ),
                Arguments.of(
                        "Intake Forward 50%",
                        GamepadInputs.createForTriggers(0, 0.5),
                        new ControllerOutputs(0, 0,0, 0.5, 0)
                ),
                Arguments.of(
                        "Intake Reverse 100%",
                        GamepadInputs.createForTriggers(1, 0),
                        new ControllerOutputs(0, 0,0, -1, 0)
                ),
                Arguments.of(
                        "Intake Reverse 50%",
                        GamepadInputs.createForTriggers(0.5, 0),
                        new ControllerOutputs(0, 0,0, -0.5, 0)
                ),
                Arguments.of(
                        "Intake Both Triggers 100%",
                        GamepadInputs.createForTriggers(1, 1),
                        new ControllerOutputs(0, 0,0, 0, 0)
                ),
                Arguments.of(
                        "Intake Both Triggers 50%",
                        GamepadInputs.createForTriggers(0.5, 0.5),
                        new ControllerOutputs(0, 0,0, 0, 0)
                ),
                Arguments.of(
                        "Intake LT 100% RT 50%",
                        GamepadInputs.createForTriggers(1, 0.5),
                        new ControllerOutputs(0, 0,0, -0.5, 0)
                ),
                Arguments.of(
                        "Intake LT 50% RT 100%",
                        GamepadInputs.createForTriggers(0.5, 1),
                        new ControllerOutputs(0, 0,0, 0.5, 0)
                ),
                Arguments.of(
                        "Drive Forward 100% Intake Forward 100%",
                        GamepadInputs.createForLeftStickAndTriggers(0, -1, 0, 1),
                        new ControllerOutputs(1, Math.PI/2,0, 1, 0)
                ),
                Arguments.of(
                        "Drive Forward 50% Intake Forward 100%",
                        GamepadInputs.createForLeftStickAndTriggers(0, -0.5, 0, 1),
                        new ControllerOutputs(0.5, Math.PI/2,0, 1, 0)
                ),
                Arguments.of(
                        "Drive Reverse 100% Intake Forward 100%",
                        GamepadInputs.createForLeftStickAndTriggers(0, 1, 0, 1),
                        new ControllerOutputs(1, Math.PI*1.5,0, 1, 0)
                ),
                Arguments.of(
                        "Drive Reverse 50% Intake Forward 100%",
                        GamepadInputs.createForLeftStickAndTriggers(0, 0.5, 0, 1),
                        new ControllerOutputs(0.5, Math.PI*1.5,0, 1, 0)
                ),
                Arguments.of(
                        "Turn Right 100% Intake Forward 100%",
                        GamepadInputs.createForRightStickAndTriggers(1, 0, 1),
                        new ControllerOutputs(0, 0,1, 1, 0)
                ),
                Arguments.of(
                        "Turn Right 50% Intake Forward 100%",
                        GamepadInputs.createForRightStickAndTriggers(0.5, 0, 1),
                        new ControllerOutputs(0, 0,0.5, 1, 0)
                ),
                Arguments.of(
                        "Turn Left 100% Intake Forward 100%",
                        GamepadInputs.createForRightStickAndTriggers(-1, 0, 1),
                        new ControllerOutputs(0, 0,-1, 1, 0)
                ),
                Arguments.of(
                        "Turn Left 50% Intake Forward 100%",
                        GamepadInputs.createForRightStickAndTriggers(-0.5, 0, 1),
                        new ControllerOutputs(0, 0,-0.5, 1, 0)
                ),
                Arguments.of(
                        "Spin Forward",
                        GamepadInputs.createForBumpers(false, true),
                        new ControllerOutputs(0, 0,0, 0, 1)
                ),
                Arguments.of(
                        "Spin Backward",
                        GamepadInputs.createForBumpers(true, false),
                        new ControllerOutputs(0, 0,0, 0, -1)
                ),
                Arguments.of(
                        "Both Bumpers",
                        GamepadInputs.createForBumpers(true, true),
                        new ControllerOutputs(0, 0,0, 0, 0)
                ),
                Arguments.of(
                        "Spin Forward Intake Forward 100%",
                        GamepadInputs.createForTriggersAndBumpers(0, 1, false, true),
                        new ControllerOutputs(0, 0,0, 1, 1)
                ),
                Arguments.of(
                        "Spin Forward Intake Forward 50%",
                        GamepadInputs.createForTriggersAndBumpers(0, 0.5, false, true),
                        new ControllerOutputs(0, 0,0, 0.5, 1)
                ),
                Arguments.of(
                        "Spin Reverse Intake Forward 100%",
                        GamepadInputs.createForTriggersAndBumpers(0, 1, true, false),
                        new ControllerOutputs(0, 0,0, 1, -1)
                ),
                Arguments.of(
                        "Spin Reverse Intake Forward 50%",
                        GamepadInputs.createForTriggersAndBumpers(0, 0.5, true, false),
                        new ControllerOutputs(0, 0,0, 0.5, -1)
                ),
                Arguments.of(
                        "Spin Forward Drive Forward 100%",
                        GamepadInputs.createForLeftStickAndBumpers(0, -1, false, true),
                        new ControllerOutputs(1, Math.PI/2,0, 0, 1)
                ),
                Arguments.of(
                        "Spin Forward Turn Right 100%",
                        GamepadInputs.createForRightStickAndBumpers(1,false, true),
                        new ControllerOutputs(0, 0,1, 0, 1)
                ),
                Arguments.of(
                        "Spin Forward Intake Forward 100% Drive Forward 100% Turn Right 100%",
                        GamepadInputs.createForLeftStickRightStickTriggersAndBumpers(0, -1,
                                1, 0, 1, false, true),
                        new ControllerOutputs(1, Math.PI/2,1, 1, 1)
                ),
                Arguments.of(
                        "Go up",
                        GamepadInputs.createForDpad(true, false, false),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.MOVE_UP)
                ),
                Arguments.of(
                        "Go down",
                        GamepadInputs.createForDpad(false, true, false),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.MOVE_DOWN)
                ),
                Arguments.of(
                        "Drop block",
                        GamepadInputs.createForDpad(false, false, true),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.DROP)
                ),
                Arguments.of(
                        "Go to 0",
                        GamepadInputs.createForABXY(false, true, false, false),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.GOTO_0)
                ),
                Arguments.of(
                        "Go to 1",
                        GamepadInputs.createForABXY(true, false, false, false),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.GOTO_1)
                ),
                Arguments.of(
                        "Go to 2",
                        GamepadInputs.createForABXY(false, false, true, false),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.GOTO_2)
                ),
                Arguments.of(
                        "Go to 3",
                        GamepadInputs.createForABXY(false, false, false, true),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.GOTO_3)
                ),
                Arguments.of(
                        "Level 1 and 2 pressed at same time",
                        GamepadInputs.createForABXY(true, false, true, false),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.GOTO_2)
                ),
                Arguments.of(
                        "Level 2 and 3 pressed at same time",
                        GamepadInputs.createForABXY(false, false, true, true),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.GOTO_3)
                ),
                Arguments.of(
                        "Level 1 and 3 pressed at same time",
                        GamepadInputs.createForABXY(true, false, false, true),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.GOTO_3)
                ),
                Arguments.of(
                        "Level 0 and 3 pressed at same time",
                        GamepadInputs.createForABXY(false, true, false, true),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.GOTO_0)
                ),
                Arguments.of(
                        "All 4 buttons pressed at same time",
                        GamepadInputs.createForABXY(true, true, true, true),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.GOTO_0)
                ),
                Arguments.of(
                        "Right and down pressed at same time",
                        GamepadInputs.createForDpad(false, true, true),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.MOVE_DOWN)
                ),
                Arguments.of(
                        "Right and up pressed at same time",
                        GamepadInputs.createForDpad(true, false, true),
                        new ControllerOutputs(0, 0,0, 0, 0, SlideActions.MOVE_UP)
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
        assertEquals(expected.slideActions, controller.getSlideAction());

    }
}
