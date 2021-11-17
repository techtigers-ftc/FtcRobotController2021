package org.firstinspires.ftc.teamcode.manipulator;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.controllers.SlideActions;
import org.firstinspires.ftc.teamcode.manipulators.IManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IntakeManipulator;
import org.firstinspires.ftc.teamcode.manipulators.SlideManipulator;
import org.firstinspires.ftc.teamcode.utils.FakeController;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.AdditionalMatchers;

import java.util.stream.Stream;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class SlideTest {

    private static Stream<Arguments> providesParametersForSlide() {

        return Stream.of(
                Arguments.of("Don't move", SlideActions.NONE, 0.0),
                Arguments.of("Move up", SlideActions.MOVE_UP, .5),
                Arguments.of("Move down", SlideActions.MOVE_DOWN, -0.5)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForSlide")
    public void testSlide(String title, SlideActions slideActions, double expectedPower){
        FakeController controller = FakeController.createControllerForSlide(slideActions);
        DcMotor motor = mock(DcMotor.class);

        IManipulator slide = new SlideManipulator(motor, null, null);
        slide.manipulate(controller);

        double delta = 0.001;
        verify(motor).setPower(AdditionalMatchers.eq(expectedPower, delta));
//        verify(controller).get(AdditionalMatchers.eq(expectedPower, delta));
    }
}
