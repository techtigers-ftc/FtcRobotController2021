package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.hardware.bosch.JustLoggingAccelerationIntegrator;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.CameraName;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.teamcode.cv.ShippingHubDetectionPipeline;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraFactory;
import org.openftc.easyopencv.OpenCvInternalCamera;
import org.openftc.easyopencv.OpenCvPipeline;

import java.util.concurrent.TimeoutException;

/**
 * Is a manager for all of our physical devices that we connect to the robot
 */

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
    private BNO055IMU imu;
    private DistanceSensor color;
    private OpenCvCamera camera;
    private boolean isCameraReady;

    private static HardwareManager instance;

    /**
     * Initializes hardware
     *
     * @param hardwareMap The Hardware map to the robot's ports
     * @param telemetry   The telemetry for debugging
     */
    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry) {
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

        this.color = hardwareMap.get(DistanceSensor.class, "color");

        BNO055IMU.Parameters parameters = new BNO055IMU.Parameters();
        parameters.angleUnit = BNO055IMU.AngleUnit.DEGREES;
        parameters.accelUnit = BNO055IMU.AccelUnit.METERS_PERSEC_PERSEC;
        parameters.calibrationDataFile = "AdafruitIMUCalibration.json";
        parameters.loggingEnabled = true;
        parameters.loggingTag = "IMU";
        imu = hardwareMap.get(BNO055IMU.class, "imu");
        imu.initialize(parameters);
        this.imu = hardwareMap.get(BNO055IMU.class, "imu");

        this.telemetry = telemetry;

        this.leftFront.setDirection(DcMotor.Direction.REVERSE);
        this.leftBack.setDirection(DcMotor.Direction.REVERSE);
        this.rightFront.setDirection(DcMotor.Direction.FORWARD);
        this.rightBack.setDirection(DcMotor.Direction.FORWARD);


        this.leftArm.setDirection(Servo.Direction.FORWARD);
        this.rightArm.setDirection(Servo.Direction.REVERSE);

        this.cage.setDirection(Servo.Direction.REVERSE);

        this.intake.setDirection(Servo.Direction.FORWARD);

        int cameraMonitorViewId = hardwareMap.appContext.getResources()
                .getIdentifier("cameraMonitorViewId", "id", hardwareMap.appContext.getPackageName());
        this.camera = OpenCvCameraFactory.getInstance()
                .createInternalCamera(OpenCvInternalCamera.CameraDirection.BACK, cameraMonitorViewId);

        this.isCameraReady = false;
    }

    public static void initialize(HardwareMap hardwareMap, Telemetry telemetry) {
        instance = new HardwareManager(hardwareMap, telemetry);
    }

    public static HardwareManager getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Hardware Manager has not been initialized");
        }
        return instance;
    }

    public void openCamera() {
        this.camera.openCameraDeviceAsync(new OpenCvCamera.AsyncCameraOpenListener() {
            @Override
            public void onOpened() {
                telemetry.addLine("Cam Newton Opened");
                HardwareManager.getInstance().isCameraReady = true;
            }

            @Override
            public void onError(int errorCode) {
                telemetry.addLine("ERROR: Opening camera failed");
            }
        });
    }

    public void closeCamera() {
        this.camera.closeCameraDeviceAsync(() -> telemetry.addLine("Cam Newton Closed"));
    }

    public void waitForCamera() throws TimeoutException {
        for (int i = 0; i < 10; i++){
            if (isCameraReady) {
                return;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e){
                e.printStackTrace();
            }

        }
        throw new TimeoutException("Cam Newton Retired AKA Camera was not initialized");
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

    public OpenCvCamera getCamera() {
        return camera;
    }

    public BNO055IMU getImu() {
        return imu;
    }

    public DistanceSensor getColorSensor() {
        return color;
    }
}

