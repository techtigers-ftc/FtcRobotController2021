package org.firstinspires.ftc.teamcode.controllers.modes;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.teamcode.manipulators.IManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IntakeManipulator;
import org.firstinspires.ftc.teamcode.utils.Pid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.AdditionalMatchers;
import org.mockito.Mock;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ImuTurnTest {


    private static Stream<Arguments> providesParametersForTurn() {

        return Stream.of(
                Arguments.of("Turn 0 to 90", 90,0),
                Arguments.of("Dont turn", 90,90),
                Arguments.of("Turn -90 to 90", 90,-90),
                Arguments.of("Turn 90 to 0", 0,90),
                Arguments.of("Turn 0 to -90", -90,0),
                Arguments.of("Turn 90 to -90", -90,90)
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("providesParametersForTurn")
    public void testTurn(String title, double target, float current){

        BNO055IMU imu = mock(BNO055IMU.class);
        Orientation orientation = mock(Orientation.class);
        when(imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES)).thenReturn(orientation);

        orientation.firstAngle = 0;
        ImuTurn turn = new ImuTurn(imu, new Pid(-0.01,0,-.1), target, 2);

        int tolerance = 1;

        while ( !(current <= target + tolerance && current >= target - tolerance)) {
            orientation.firstAngle = current;
            turn.update();
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            current = (float) (current + turn.getTurnPower()*70);

        }

        orientation.firstAngle = current;
        turn.update();

        assertTrue(turn.isFinished());

    }


    @Test
    public void testTolerance(){
        BNO055IMU imu = mock(BNO055IMU.class);
        Orientation orientation = mock(Orientation.class);
        when(imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES)).thenReturn(orientation);

        orientation.firstAngle = 0;
        int tolerance = 2;
        ImuTurn turn = new ImuTurn(imu, new Pid(0.1,0,-1), 90, tolerance);

        int[] angles = {87, 88, 89, 90, 91, 92, 93, 94};

        for (int angle:angles){
            orientation.firstAngle = angle;
            turn.update();
            if (angle <= 90 + tolerance && angle >= 90 - tolerance){
                assertTrue(turn.isFinished());
            }
            else {
                assertFalse(turn.isFinished());
            }
        }

    }
}
