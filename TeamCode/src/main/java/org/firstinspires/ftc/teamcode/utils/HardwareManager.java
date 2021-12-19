package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class HardwareManager {
    private DcMotor leftFront;
    private DcMotor rightFront;
    private DcMotor leftBack;
    private DcMotor rightBack;
    private DcMotor spinnerMotor;
    private DcMotor intakeMotor;
    private Servo leftArm;
    private Servo rightArm;
    private Servo cage;
    private Servo intake;
    private Telemetry telemetry;

    private static HardwareManager instance;

    private HardwareManager(){}

    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry){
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

        this.telemetry = telemetry;

        this.getLeftFront().setDirection(DcMotor.Direction.REVERSE);
        this.getLeftBack().setDirection(DcMotor.Direction.REVERSE);
        this.getRightFront().setDirection(DcMotor.Direction.FORWARD);
        this.getRightBack().setDirection(DcMotor.Direction.FORWARD);

        this.getLeftFront().setDirection(DcMotor.Direction.REVERSE);
        this.getLeftBack().setDirection(DcMotor.Direction.REVERSE);
        this.getRightFront().setDirection(DcMotor.Direction.FORWARD);
        this.getRightBack().setDirection(DcMotor.Direction.FORWARD);

        this.getLeftArm().setDirection(Servo.Direction.FORWARD);
        this.getRightArm().setDirection(Servo.Direction.REVERSE);

        this.getCage().setDirection(Servo.Direction.REVERSE);

        this.getIntake().setDirection(Servo.Direction.FORWARD);
    }

    public static void initialize(HardwareMap hardwareMap, Telemetry telemetry){
        if (instance == null) {
            instance = new HardwareManager(hardwareMap, telemetry);
        }
    }

    public static HardwareManager getInstance(){
        if (instance == null){
            throw new IllegalStateException("Hardware Manager has not been initialized");
        }
        return instance;
    }

    public DcMotor getLeftFront() {
        return leftFront;
    }

    public DcMotor getRightFront() {
        return rightFront;
    }

    public DcMotor getLeftBack() {
        return leftBack;
    }

    public DcMotor getRightBack() {
        return rightBack;
    }

    public DcMotor getSpinnerMotor() {
        return spinnerMotor;
    }

    public DcMotor getIntakeMotor() {
        return intakeMotor;
    }

    public Servo getLeftArm() {
        return leftArm;
    }

    public Servo getRightArm() {
        return rightArm;
    }

    public Servo getCage() {
        return cage;
    }

    public Servo getIntake() {
        return intake;
    }

    public Telemetry getTelemetry() {
        return telemetry;
    }
}

