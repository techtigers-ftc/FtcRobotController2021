package org.firstinspires.ftc.teamcode.manipulator;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.manipulators.IManipulator;
import org.firstinspires.ftc.teamcode.manipulators.DropperManipulator;
import org.firstinspires.ftc.teamcode.utils.FakeController;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.AdditionalMatchers;

import java.util.stream.Stream;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class DropperTest {

    private static Stream<Arguments> providesParametersForSlide() {

        return Stream.of(
                Arguments.of("Don't move", DropperActions.NONE, 0.0, 0.0)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForSlide")
    public void testSlide(String title, DropperActions dropperActions, double armPos, double cagePos){
        FakeController controller = FakeController.createControllerForSlide(dropperActions);
        Servo arm = mock(Servo.class);
        Servo cage = mock(Servo.class);

        IManipulator dropper = new DropperManipulator(arm, cage);
        dropper.manipulate(controller);

        double delta = 0.001;
        verify(arm).setPosition(AdditionalMatchers.eq(armPos, delta));
        verify(cage).setPosition(AdditionalMatchers.eq(cagePos, delta));
//        verify(controller).get(AdditionalMatchers.eq(expectedPower, delta));
    }
}
