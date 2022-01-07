package org.firstinspires.ftc.teamcode.manipulators.servoActions;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.manipulators.servoActions.MotorAction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.AdditionalMatchers;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


public class MotorActionTest {

    @Test
    @DisplayName("Null motor test")
    public void testConstructor(){
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
             new MotorAction(null,0,0);
        });

        String expectedMessage = "Invalid motor (arg #1)";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    @DisplayName("Negative duration test")
    public void testNegativeDuration(){
        DcMotor motor = mock(DcMotor.class);
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new MotorAction(motor, 0, -1);
        });

        String expectedMessage = "Invalid duration (arg #3)";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.1, 2.0, 1.1, -11.1, 15.0})
    @DisplayName("Invalid speed test")
    public void testInvalidPos(double speed){
        DcMotor motor = mock(DcMotor.class);
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new MotorAction(motor, speed, 1);
        });

        String expectedMessage = "Invalid speed (arg #2)";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    private static Stream<Arguments> providesParametersForTest() {

        return Stream.of(
                Arguments.of("Motor speed 1 for 1 second", 1, 1000),
                Arguments.of("Motor speed 0.5 for 1 second", 0.5, 1000),
                Arguments.of("Motor speed -1 for 1 second", -1, 1000),
                Arguments.of("Motor speed -0.5 for 1 second", -0.5, 1000),
                Arguments.of("Motor speed 1 for 3 seconds", 1, 3000),
                Arguments.of("Motor speed -1 for 3 seconds", -1, 3000)

        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForTest")
    public void testMotorSpeeds(String title, double speed, long time) throws InterruptedException {
        DcMotor motor = mock(DcMotor.class);
        MotorAction motorAction = new MotorAction(motor, speed, (long) time);

        ElapsedTime timer = new ElapsedTime();
        timer.reset();
        motorAction.start();
        motorAction.update();

        double delta = 0.001;
        verify(motor).setPower(AdditionalMatchers.eq(speed, delta));

        Thread.sleep(time + 100);

        assertTrue(motorAction.isFinished());
    }
}
