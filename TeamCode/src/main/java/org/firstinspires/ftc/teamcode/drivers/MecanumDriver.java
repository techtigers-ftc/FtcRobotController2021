












package org.firstinspires.ftc.teamcode.drivers;


import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.utils.Pid;

/**
 * Implementation of driver interface for Mecanum drive
 */
public class MecanumDriver implements IDriver {
    private DcMotor leftFrontDrive;
    private DcMotor leftBackDrive;
    private DcMotor rightFrontDrive;
    private DcMotor rightBackDrive;
    private boolean useImu;
    private BNO055IMU imu;
    private float targetAngle;
    private Pid[] pids;

    /**
     * Initializes a mecanum driver object given the 4 motors
     * @param leftFront The left front motor
     * @param leftBack The left back motor
     * @param rightFront The right front motor
     * @param rightBack The right back motor
     */
    public MecanumDriver(DcMotor leftFront, DcMotor leftBack, DcMotor rightFront, DcMotor rightBack) {
        this.leftFrontDrive = leftFront;
        this.leftBackDrive = leftBack;
        this.rightFrontDrive = rightFront;
        this.rightBackDrive = rightBack;
        this.useImu = false;
        this.imu = null;
        this.targetAngle=0;
    }

    public MecanumDriver(DcMotor leftFront, DcMotor leftBack, DcMotor rightFront, DcMotor rightBack, BNO055IMU imu){

        this.leftFrontDrive = leftFront;
        this.leftBackDrive = leftBack;
        this.rightFrontDrive = rightFront;
        this.rightBackDrive = rightBack;
        this.useImu = true;
        this.imu = imu;
        this.targetAngle=0;
        this.pids = new Pid[]{
                new Pid(0.1, 0, -1)
        };


    }
    private double[] computeDrive(double driveDirection, double drivePower){
        double sinDirection = Math.sin(driveDirection);
        double cosDirection = Math.cos(driveDirection);

        double[] rawValues = new double[] {
                sinDirection - cosDirection,
                sinDirection + cosDirection,
                sinDirection + cosDirection,
                sinDirection - cosDirection
        };

        double absMax = Math.abs(rawValues[0]);

        for(double value: rawValues){
            absMax = Math.max(Math.abs(value), absMax );
        }

        double[] driveValues = new double [rawValues.length];
        for (int index = 0; index < rawValues.length; index++) {
            driveValues[index] = (rawValues[index]*drivePower)/absMax;
        }

        return driveValues;
    }

    private double[] computeTurn(double[] motorPowers, double turnPower) {
        double[] turnValues = new double[motorPowers.length];

        for (int index = 0; index < motorPowers.length; index++) {
            double motorPower = motorPowers[index];
            int sign = (motorPower == 0)? 1: (int) Math.signum(motorPower);

            // The last two array values are the right wheels, so they must be turned in the
            // opposite direction.
            if (index > 1) {
                sign *= -1;
            }
            turnValues[index] = Range.clip(motorPower + (sign * turnPower), -1, 1);
        }

        return turnValues;
    }

    public double findAngle(double drivePower, Orientation imuOrientation){

        if (drivePower == 0){
            this.targetAngle = imuOrientation.firstAngle;
        }

        return imuOrientation.firstAngle;
    }

    public double findError(double drivePower){
        Orientation  imuOrientation = this.imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES);

        return findAngle(drivePower, imuOrientation) - imuOrientation.firstAngle;

    }

    @Override
    public void drive(IController controller) {
        // Doing this to compensate for controller treating forward as 0, but we treat it like 90


        double adjDirection = controller.getDriveDirection();

        double drivePower = controller.getDrivePower();
        double turnPower = controller.getTurnPower();

        if (drivePower == 0) {
            turnPower = 0;

        } else if(imu != null && this.useImu) {
            turnPower = pids[0].computeDriveAngle(findError(drivePower));;
        }


        double[] motorPowers = this.computeDrive(adjDirection, drivePower);

        motorPowers = this.computeTurn(motorPowers, turnPower);

        this.leftFrontDrive.setPower(motorPowers[0]);
        this.leftBackDrive.setPower(motorPowers[1]);
        this.rightFrontDrive.setPower(motorPowers[2]);
        this.rightBackDrive.setPower(motorPowers[3]);
    }
}
