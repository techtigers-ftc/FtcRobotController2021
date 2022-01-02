package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.controllers.FakeController;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.sun.tools.doclint.Entity.delta;
import static com.sun.tools.doclint.Entity.times;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.AdditionalMatchers;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Captor;

import java.util.List;
import java.util.stream.Stream;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


public class ServoActionTest {

    @Test
    @DisplayName("Null servo test")
    public void testConstructor(){
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
             new ServoAction(null,0,0);
        });

        String expectedMessage = "Invalid servo (arg #1)";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    @DisplayName("Negative duration test")
    public void testNegativeDuration(){
        Servo servo = mock(Servo.class);
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new ServoAction( servo, 0, -1);
        });

        String expectedMessage = "Invalid duration (arg #3)";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, 2.0, 1.1, -0.1, 15.0})
    @DisplayName("Invalid pos test")
    public void testInvalidPos(double position){
        Servo servo = mock(Servo.class);
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new ServoAction( servo, position, 1);
        });

        String expectedMessage = "Invalid position (arg #2)";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    private static Stream<Arguments> providesParametersForTest() {

        return Stream.of(
                Arguments.of("Servo 0 to 1", 0, 1, 1000),
                Arguments.of("Servo 0 to .5", 0, .5,1000),
                Arguments.of("Servo 0 to .5",0, .5,1100),
                Arguments.of("Servo 0 to .5",0, 1,1090),
                Arguments.of("Servo 0 to .5",0, .5,1934),
                Arguments.of("Servo .5 to 1",.5, 1,1000),
                Arguments.of("Servo .5 to 0",.5, 0,1000),
                Arguments.of("Servo .3 to 0",.3, 0,1000),
                Arguments.of("Servo 1 to 0",1, 0,1000),
                Arguments.of("Servo .5 to .6",.5, .6,1000)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForTest")
    public void testServoPositions(String title, double initialPos, double targetPos, double time) throws InterruptedException {
        long interval = 25;

        int stepCount = (int) (time / interval);
        double servoStep = (targetPos - initialPos)/stepCount;

        Servo servo = mock(Servo.class);
        when(servo.getPosition()).thenReturn(initialPos);
        ServoAction servoAction = new ServoAction(servo, targetPos, (long) time);

        ElapsedTime timer = new ElapsedTime();
        timer.reset();
        servoAction.start();

        for (int index = 0; index < stepCount; ) {
            if(timer.milliseconds() >= index*interval) {
                servoAction.update();
                index++;
            }
            if (index <stepCount-1) {
                assertFalse(servoAction.isFinished());
            }
        }

        Thread.sleep((long) (time + 10));
        servoAction.update();
        assertTrue(servoAction.isFinished());

        ArgumentCaptor<Double> servoPosCaptor = ArgumentCaptor.forClass(Double.class);
        List<Double> positions = servoPosCaptor.getAllValues();

        double currentServoPos = initialPos;
        double delta = 0.01;

        for (double pos: positions) {
            System.out.printf("%f %f, %f\n", pos, servoStep, currentServoPos);
            currentServoPos = currentServoPos + servoStep;
            assertEquals(currentServoPos, pos, delta);
        }
    }
}
