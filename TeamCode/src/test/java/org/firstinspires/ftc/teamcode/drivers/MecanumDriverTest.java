package org.firstinspires.ftc.teamcode.drivers;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.controllers.DriverController;
import org.firstinspires.ftc.teamcode.controllers.FakeController;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.AdditionalMatchers;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class MotorOutputs {
    public double leftFront;
    public double leftBack;
    public double rightFront;
    public double rightBack;

    public MotorOutputs(double leftFront, double leftBack, double rightFront, double rightBack) {
        this.leftFront = leftFront;
        this.leftBack = leftBack;
        this.rightFront = rightFront;
        this.rightBack = rightBack;
    }
}

public class MecanumDriverTest {
    private DcMotor leftFront;
    private DcMotor leftBack;
    private DcMotor rightFront;
    private DcMotor rightBack;

    public MecanumDriver initDriver() {
        this.leftFront = mock(DcMotor.class);
        this.leftBack = mock(DcMotor.class);
        this.rightFront = mock(DcMotor.class);
        this.rightBack = mock(DcMotor.class);
        return new MecanumDriver(this.leftFront, this.leftBack, this.rightFront, this.rightBack);
    }

    private static Stream<Arguments> providesParametersForDrive() {

        return Stream.of(
                Arguments.of(
                        "Forward Drive 50%",
                        new FakeController(0.5, 90, 0),
                        new MotorOutputs(0.5, 0.5, 0.5, 0.5)
                ),
                Arguments.of(
                        "Forward Drive 100%",
                        new FakeController(1,    90, 0),
                        new MotorOutputs(1, 1, 1, 1)
                ),
                Arguments.of(
                        "Reverse Drive 50%",
                        new FakeController(0.5, 270, 0),
                        new MotorOutputs(-0.5, -0.5, -0.5, -0.5)
                ),
                Arguments.of(
                        "Reverse Drive 100%",
                        new FakeController(1, 270, 0),
                        new MotorOutputs(-1, -1, -1, -1)
                ),
                Arguments.of(
                        "Left Strafe 50%",
                        new FakeController(0.5, 180, 0),
                        new MotorOutputs(0.5, -0.5, -0.5, 0.5)
                ),
                Arguments.of(
                        "Left Strafe 100%",
                        new FakeController(1, 180, 0),
                        new MotorOutputs(1, -1, -1, 1)
                ),
                Arguments.of(
                        "Right Strafe 50%",
                        new FakeController(0.5, 0, 0),
                        new MotorOutputs(-0.5, 0.5, 0.5, -0.5)
                ),
                Arguments.of(
                        "Right Strafe 100%",
                        new FakeController(1, 0, 0),
                        new MotorOutputs(-1, 1, 1, -1)
                ),
                Arguments.of(
                        "Forward-Left Strafe 50%",
                        new FakeController(0.5, 135, 0),
                        new MotorOutputs(0.5, 0, 0, 0.5)
                ),
                Arguments.of(
                        "Forward-Left Strafe 100%",
                        new FakeController(1, 135, 0),
                        new MotorOutputs(1, 0, 0, 1)
                ),
                Arguments.of(
                        "Forward-Right Strafe 50%",
                        new FakeController(0.5, 45, 0),
                        new MotorOutputs(0, 0.5, 0.5, 0)
                ),
                Arguments.of(
                        "Forward-Right Strafe 100%",
                        new FakeController(1, 45, 0),
                        new MotorOutputs(0, 1, 1, 0)
                ),
                Arguments.of(
                        "Reverse-Left Strafe 50%",
                        new FakeController(0.5, 225, 0),
                        new MotorOutputs(0, -0.5, -0.5, 0)
                ),
                Arguments.of(
                        "Reverse-Left Strafe 100%",
                        new FakeController(1, 225, 0),
                        new MotorOutputs(0, -1, -1, 0)
                ),
                Arguments.of(
                        "Reverse-Right Strafe 50%",
                        new FakeController(0.5, 315, 0),
                        new MotorOutputs(-0.5, 0, 0, -0.5)
                ),
                Arguments.of(
                        "Reverse-Right Strafe 100%",
                        new FakeController(1, 315, 0),
                        new MotorOutputs(-1, 0, 0, -1)
                ),
                Arguments.of(
                        "Turn Right 50%",
                        new FakeController(0, 0, 0.5),
                        new MotorOutputs(0.5, 0.5, -0.5, -0.5)
                ),
                Arguments.of(
                        "Turn Right 100%",
                        new FakeController(0, 0, 1),
                        new MotorOutputs(1, 1, -1, -1)
                ),
                Arguments.of(
                        "Turn Left 50%",
                        new FakeController(0, 0, -0.5),
                        new MotorOutputs(-0.5, -0.5, 0.5, 0.5)
                ),
                Arguments.of(
                        "Turn Left 100%",
                        new FakeController(0, 0, -1),
                        new MotorOutputs(-1, -1, 1, 1)
                ),
                Arguments.of(
                        "Drive Forward 50% Turn right 25%",
                        new FakeController(.5, 90, .25),
                        new MotorOutputs(.75, .75, .25, .25)
                ),
                Arguments.of(
                        "Drive Forward 50% Turn left 25%",
                        new FakeController(.5, 90, -.25),
                        new MotorOutputs(.25, .25, .75, .75)
                ),
                Arguments.of(
                        "Drive Forward 100% Turn right 100%",
                        new FakeController(1, 90, 1),
                        new MotorOutputs(1, 1, 0, 0)
                ),
                Arguments.of(
                        "Drive Forward 100% Turn left 100%",
                        new FakeController(1, 90, -1),
                        new MotorOutputs(0, 0, 1, 1)
                ),
                Arguments.of(
                        "Drive Reverse 100% Turn right 100%",
                        new FakeController(-1, 90, 1),
                        new MotorOutputs(-1, -1, 0, 0)
                ),
                Arguments.of(
                        "Drive Reverse 100% Turn left 100%",
                        new FakeController(-1, 90, -1),
                        new MotorOutputs(0, 0, -1, -1)
                ),
                Arguments.of(
                        "Strafe right 100% Turn right 100%",
                        new FakeController(1, 0, 1),
                        new MotorOutputs(-1, 1, 0, 0)
                )
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForDrive")
    public void driveTest(String title, FakeController controller, MotorOutputs expectedPower) {
        MecanumDriver driver = initDriver();

        driver.drive(controller);

        double delta = 0.001;
        verify(this.leftFront).setPower(AdditionalMatchers.eq(expectedPower.leftFront, delta));
        verify(this.leftBack).setPower(AdditionalMatchers.eq(expectedPower.leftBack, delta));
        verify(this.rightFront).setPower(AdditionalMatchers.eq(expectedPower.rightFront, delta));
        verify(this.rightBack).setPower(AdditionalMatchers.eq(expectedPower.rightBack, delta));
    }

    @Test
    @DisplayName("Null Motors")
    public void testNullMotors() {
        assertThrows(IllegalArgumentException.class, () -> {
            MecanumDriver driver = new MecanumDriver( null, this.leftBack, this.rightFront, this.rightBack);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            MecanumDriver driver = new MecanumDriver( this.leftFront, null, this.rightFront, this.rightBack);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            MecanumDriver driver = new MecanumDriver( this.leftFront, this.leftBack, null, this.rightBack);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            MecanumDriver driver = new MecanumDriver( this.leftFront, this.leftBack, this.rightFront, null);
        });
    }
}