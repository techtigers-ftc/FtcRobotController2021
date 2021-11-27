package org.firstinspires.ftc.teamcode.manipulator;

import com.qualcomm.robotcore.hardware.DcMotor;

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

public class SlideTest {

    private static Stream<Arguments> providesParametersForSlide() {

        return Stream.of(
                Arguments.of("Don't move", DropperActions.NONE, 0.0)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForSlide")
    public void testSlide(String title, DropperActions dropperActions, double expectedPower){
        FakeController controller = FakeController.createControllerForSlide(dropperActions);
        DcMotor motor = mock(DcMotor.class);

        IManipulator slide = new DropperManipulator(motor, null, null);
        slide.manipulate(controller);

        double delta = 0.001;
        verify(motor).setPower(AdditionalMatchers.eq(expectedPower, delta));
//        verify(controller).get(AdditionalMatchers.eq(expectedPower, delta));
    }
}
