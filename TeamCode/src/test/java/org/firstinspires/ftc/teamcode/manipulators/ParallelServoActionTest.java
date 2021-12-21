package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.Servo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class ParallelServoActionTest {

    @Test
    @DisplayName("Null servo list test")
    public void testConstructor() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new ParallelServoAction(null);
        });

        String expectedMessage = "Invalid actions (arg #1)";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    @DisplayName("Null servo in list test")
    public void testArrayOfNulls() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new ParallelServoAction(new IServoAction[]{null, null, null});
        });

        String expectedMessage = "Invalid";
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(expectedMessage));
    }


    @Test
    @DisplayName("Check parallel servo actions for start call")
    public void testParallelServoActionStart() throws InterruptedException {
        Servo servo1 = mock(Servo.class);

        ServoAction action4 = new ServoAction(servo1, 1, 1000);
        ServoAction action5 = new ServoAction(servo1, 1, 1000);
        ServoAction action6 = new ServoAction(servo1, 1, 1000);

        ServoAction action1 = mock(ServoAction.class);
        ServoAction action2 = mock(ServoAction.class);
        ServoAction action3 = mock(ServoAction.class);

        ParallelServoAction servoAction = new ParallelServoAction(new IServoAction[]{action1, action2, action3});
        ParallelServoAction servoAction2 = new ParallelServoAction(new IServoAction[]{action4, action5, action6});

        servoAction.start();
        servoAction2.start();

        verify(action1).start();
        verify(action2).start();
        verify(action3).start();
    }

    @Test
    @DisplayName("Check parallel servo actions for update call")
    public void testParallelServoActionUpdate() throws InterruptedException {
        Servo servo1 = mock(Servo.class);

        ServoAction action4 = new ServoAction(servo1, 1, 1000);
        ServoAction action5 = new ServoAction(servo1, 1, 1000);
        ServoAction action6 = new ServoAction(servo1, 1, 1000);

        ServoAction action1 = mock(ServoAction.class);
        ServoAction action2 = mock(ServoAction.class);
        ServoAction action3 = mock(ServoAction.class);

        ParallelServoAction servoAction = new ParallelServoAction(new IServoAction[]{action1, action2, action3});
        ParallelServoAction servoAction2 = new ParallelServoAction(new IServoAction[]{action4, action5, action6});

        servoAction.update();
        servoAction2.update();

        verify(action1).update();
        verify(action2).update();
        verify(action3).update();

        Thread.sleep(2000);

        servoAction2.update();
        servoAction.update();
        assertTrue(servoAction2.isFinished());
    }
}