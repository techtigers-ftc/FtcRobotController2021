package org.firstinspires.ftc.teamcode.manipulator;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.manipulators.IManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IntakeManipulator;
import org.firstinspires.ftc.teamcode.manipulators.SpinnerManipulator;
import org.firstinspires.ftc.teamcode.utils.FakeController;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.AdditionalMatchers;

import java.util.stream.Stream;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class SpinnerTest {

    private static Stream<Arguments> providesParametersForSpinner() {

        return Stream.of(
                Arguments.of("Spinner power 0", 0.0, 0.0),
                Arguments.of("Spinner power 1", 1.0, 1.0),
                Arguments.of("Spinner power .5", 0.5, 0.5),
                Arguments.of("Spinner power -1", -1.0, -1.0),
                Arguments.of("Spinner power -0.5", -0.5, -0.5)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForSpinner")
    public void testSpinner(String title, double spinPower, double expectedPower){
        FakeController controller = FakeController.createControllerForSpinner(spinPower);
        DcMotor motor = mock(DcMotor.class);

        IManipulator intake = new SpinnerManipulator(motor);
        intake.manipulate(controller);

        double delta = 0.001;
        verify(motor).setPower(AdditionalMatchers.eq(expectedPower, delta));
    }
}
