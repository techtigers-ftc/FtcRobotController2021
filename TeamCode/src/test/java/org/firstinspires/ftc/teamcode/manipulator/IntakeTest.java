package org.firstinspires.ftc.teamcode.manipulator;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.manipulators.IManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IntakeManipulator;
import org.firstinspires.ftc.teamcode.controllers.FakeController;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.AdditionalMatchers;

import java.util.stream.Stream;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class IntakeTest {

    private static Stream<Arguments> providesParametersForIntake() {

        return Stream.of(
                Arguments.of("Intake power 0", 0.0, 0.0),
                Arguments.of("Intake power 1", 1.0, 1.0),
                Arguments.of("Intake power .5", 0.5, 0.5),
                Arguments.of("Intake power -1", -1.0, -1.0),
                Arguments.of("Intake power -0.5", -0.5, -0.5)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForIntake")
    public void testIntake(String title, double intakePower, double expectedPower){
        FakeController controller = FakeController.createControllerForIntake(intakePower);
        DcMotor motor = mock(DcMotor.class);

        IManipulator intake = new IntakeManipulator(motor);
        intake.manipulate(controller);

        double delta = 0.001;
        verify(motor).setPower(AdditionalMatchers.eq(expectedPower, delta));
    }
}
