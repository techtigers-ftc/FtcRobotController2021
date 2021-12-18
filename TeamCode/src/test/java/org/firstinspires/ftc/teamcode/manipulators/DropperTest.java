package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.FakeController;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.AdditionalMatchers;

import java.util.stream.Stream;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class DropperTest {

    private static Stream<Arguments> providesParametersForDropper() {

        return Stream.of(
                Arguments.of("Go to receive position", DropperActions.RECEIVE, 0.0, 0.0),
                Arguments.of("Go to 1 position", DropperActions.GOTO_1, 0.05, 0.05),
                Arguments.of("Go to 2 position", DropperActions.GOTO_2, 0.1, 0.1),
                Arguments.of("Go to 3 position", DropperActions.GOTO_3, 0.15, 0.15),
                Arguments.of("Go to drop position", DropperActions.DROP, .2, .2)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForDropper")
    public void testDropper(String title, DropperActions dropperActions, double armPos, double cagePos) throws InterruptedException {
        FakeController controller = FakeController.createControllerForDropper(dropperActions);
        Servo leftArm = mock(Servo.class);
        Servo rightArm = mock(Servo.class);
        Servo cage = mock(Servo.class);

        IManipulator dropper = new DropperManipulator(leftArm, rightArm, cage);
        dropper.manipulate(controller);
        Thread.sleep(1010);

        double delta = 0.001;
        if (dropperActions != DropperActions.DROP){
            verify(leftArm).setPosition(AdditionalMatchers.eq(armPos, delta));
            verify(rightArm).setPosition(AdditionalMatchers.eq(armPos, delta));
        }

        verify(cage).setPosition(AdditionalMatchers.eq(cagePos, delta));
    }
}