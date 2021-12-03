package org.firstinspires.ftc.teamcode.controllers.modes;

import com.qualcomm.hardware.bosch.BNO055IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.teamcode.utils.Pid;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ImuTurnTest {

    @Test
    public void testTurnRight() throws InterruptedException {
        BNO055IMU imu = mock(BNO055IMU.class);
        Orientation orientation = mock(Orientation.class);
        when(imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES)).thenReturn(orientation);

        orientation.firstAngle = 0;
        ImuTurn turn = new ImuTurn(imu, new Pid(-0.01,0,-.1), 90, 2);

        float current = 0;
        int tolerance = 1;

        while ( !(current <= 90 + tolerance && current >= 90 - tolerance)) {
            orientation.firstAngle = current;
            turn.update();
            Thread.sleep(10);
            System.out.println(current);
            System.out.println(turn.getTurnPower());

            current = (float) (current + turn.getTurnPower()*70);

        }

        orientation.firstAngle = current;
        turn.update();
        System.out.println(current);

        assertEquals(true, turn.isFinished());

    }
    @Test
    public void testTurnLeft() throws InterruptedException {
        BNO055IMU imu = mock(BNO055IMU.class);
        Orientation orientation = mock(Orientation.class);
        when(imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES)).thenReturn(orientation);

        orientation.firstAngle = 0;

        double angle = -90;
        ImuTurn turn = new ImuTurn(imu, new Pid(-0.01,0,-.1), angle, 2);

        float current = 0;
        int tolerance = 1;

        while ( !(current <= angle + tolerance && current >= angle - tolerance)) {
            orientation.firstAngle = current;
            turn.update();
            Thread.sleep(10);
            System.out.println(current);
            System.out.println(turn.getTurnPower());

            current = (float) (current + turn.getTurnPower()*70);

        }

        orientation.firstAngle = current;
        turn.update();
        System.out.println(current);

        assertEquals(true, turn.isFinished());

    }

    @Test
    public void testDontTurn() throws InterruptedException {
        BNO055IMU imu = mock(BNO055IMU.class);
        Orientation orientation = mock(Orientation.class);
        when(imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES)).thenReturn(orientation);

        orientation.firstAngle = 0;

        double angle = 0;
        ImuTurn turn = new ImuTurn(imu, new Pid(-0.01,0,-.1), angle, 2);

        float current = 0;
        int tolerance = 1;

        while ( !(current <= angle + tolerance && current >= angle - tolerance)) {
            orientation.firstAngle = current;
            turn.update();
            Thread.sleep(10);
            System.out.println(current);
            System.out.println(turn.getTurnPower());

            current = (float) (current + turn.getTurnPower()*70);

        }

        orientation.firstAngle = current;
        turn.update();
        System.out.println(current);

        assertEquals(true, turn.isFinished());

    }
    @Test
    public void testTurn180() throws InterruptedException {
        BNO055IMU imu = mock(BNO055IMU.class);
        Orientation orientation = mock(Orientation.class);
        when(imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES)).thenReturn(orientation);

        orientation.firstAngle = 0;

        double angle = 180;
        ImuTurn turn = new ImuTurn(imu, new Pid(-0.01,0,-.1), angle, 2);

        float current = 0;
        int tolerance = 1;

        while ( !(current <= angle + tolerance && current >= angle - tolerance)) {
            orientation.firstAngle = current;
            turn.update();
            Thread.sleep(10);
            System.out.println(current);
            System.out.println(turn.getTurnPower());

            current = (float) (current + turn.getTurnPower()*70);

        }

        orientation.firstAngle = current;
        turn.update();
        System.out.println(current);

        assertEquals(true, turn.isFinished());

    }
    @Test
    public void testTurnNegative180() throws InterruptedException {
        BNO055IMU imu = mock(BNO055IMU.class);
        Orientation orientation = mock(Orientation.class);
        when(imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES)).thenReturn(orientation);

        orientation.firstAngle = 0;

        double angle = -180;
        ImuTurn turn = new ImuTurn(imu, new Pid(-0.01,0,-.1), angle, 2);

        float current = 0;
        int tolerance = 1;

        while ( !(current <= angle + tolerance && current >= angle - tolerance)) {
            orientation.firstAngle = current;
            turn.update();
            Thread.sleep(10);
            System.out.println(current);
            System.out.println(turn.getTurnPower());

            current = (float) (current + turn.getTurnPower()*70);

        }

        orientation.firstAngle = current;
        turn.update();
        System.out.println(current);

        assertEquals(true, turn.isFinished());

    }
    @Test
    public void testTurn90toNeg90() throws InterruptedException {
        BNO055IMU imu = mock(BNO055IMU.class);
        Orientation orientation = mock(Orientation.class);
        when(imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES)).thenReturn(orientation);

        orientation.firstAngle = 90;

        double angle = -90;
        ImuTurn turn = new ImuTurn(imu, new Pid(-0.01,0,-.1), angle, 2);

        float current = 0;
        int tolerance = 1;

        while ( !(current <= angle + tolerance && current >= angle - tolerance)) {
            orientation.firstAngle = current;
            turn.update();
            Thread.sleep(10);
            System.out.println(current);
            System.out.println(turn.getTurnPower());

            current = (float) (current + turn.getTurnPower()*70);

        }

        orientation.firstAngle = current;
        turn.update();
        System.out.println(current);

        assertEquals(true, turn.isFinished());

    }

    @Test
    public void testTurnNeg90to90() throws InterruptedException {
        BNO055IMU imu = mock(BNO055IMU.class);
        Orientation orientation = mock(Orientation.class);
        when(imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES)).thenReturn(orientation);

        orientation.firstAngle = -90;

        double angle = 90;
        ImuTurn turn = new ImuTurn(imu, new Pid(-0.01,0,-.1), angle, 2);

        float current = 0;
        int tolerance = 1;

        while ( !(current <= angle + tolerance && current >= angle - tolerance)) {
            orientation.firstAngle = current;
            turn.update();
            Thread.sleep(10);
            System.out.println(current);
            System.out.println(turn.getTurnPower());

            current = (float) (current + turn.getTurnPower()*70);

        }

        orientation.firstAngle = current;
        turn.update();
        System.out.println(current);

        assertEquals(true, turn.isFinished());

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
                assertEquals(true, turn.isFinished());
            }
            else {
                assertEquals(false, turn.isFinished());
            }
        }

    }
}
