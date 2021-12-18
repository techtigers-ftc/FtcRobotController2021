package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gyroscope;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class HardwareManager {
    public final DcMotor leftFront;
    public final DcMotor rightFront;
    public final DcMotor leftBack;
    public final DcMotor rightBack;
    public final DcMotor spinnerMotor;
    public final DcMotor intakeMotor;
    public final Servo leftArm;
    public final Servo rightArm;
    public final Servo cage;
    public final Servo intake;

    public HardwareManager(HardwareMap hardwareMap){
        this.leftFront = hardwareMap.get(DcMotor.class, "left_front");
        this.leftBack = hardwareMap.get(DcMotor.class, "left_back");
        this.rightFront = hardwareMap.get(DcMotor.class, "right_front");
        this.rightBack = hardwareMap.get(DcMotor.class, "right_back");

        this.spinnerMotor = hardwareMap.get(DcMotor.class, "spinner");
        this.intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");

        this.leftArm = hardwareMap.get(Servo.class, "left_arm");
        this.rightArm = hardwareMap.get(Servo.class, "right_arm");
        this.cage = hardwareMap.get(Servo.class, "cage");
        this.intake = hardwareMap.get(Servo.class, "intake_servo");

        this.leftFront.setDirection(DcMotor.Direction.REVERSE);
        this.leftBack.setDirection(DcMotor.Direction.REVERSE);
        this.rightFront.setDirection(DcMotor.Direction.FORWARD);
        this.rightBack.setDirection(DcMotor.Direction.FORWARD);

        this.leftFront.setDirection(DcMotor.Direction.REVERSE);
        this.leftBack.setDirection(DcMotor.Direction.REVERSE);
        this.rightFront.setDirection(DcMotor.Direction.FORWARD);
        this.rightBack.setDirection(DcMotor.Direction.FORWARD);

        this.leftArm.setDirection(Servo.Direction.FORWARD);
        this.rightArm.setDirection(Servo.Direction.REVERSE);

        this.cage.setDirection(Servo.Direction.REVERSE);

        this.intake.setDirection(Servo.Direction.FORWARD);
    }
}

