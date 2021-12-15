package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.FakeController;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.AdditionalMatchers;

import java.util.stream.Stream;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class IntakeTest {

    private static Stream<Arguments> providesParametersForDropper() {

        return Stream.of(
                Arguments.of("Go to receive position", IntakeActions.RECEIVE, 0.0, 0.0),
                Arguments.of("Go to transfer", IntakeActions.TRANSFER, 0.05, 0.05)

        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForDropper")
    public void testIntake(String title, IntakeActions intakeActions, double intakePos){
        FakeController controller = FakeController.createControllerForIntake(intakeActions);
        Servo servo = mock(Servo.class);

        IManipulator intake = new IntakeManipulator(servo, mock(DcMotor.class));
        intake.manipulate(controller);

        double delta = 0.001;
        verify(servo).setPosition(AdditionalMatchers.eq(intakePos, delta));
    }
}
