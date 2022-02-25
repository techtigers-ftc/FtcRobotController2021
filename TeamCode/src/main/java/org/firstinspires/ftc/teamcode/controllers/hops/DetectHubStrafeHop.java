package org.firstinspires.ftc.teamcode.controllers.hops;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;
import org.firstinspires.ftc.teamcode.cv.ShippingHubDetectionPipeline;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.Pid;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraRotation;

import static java.lang.Math.abs;

public class DetectHubStrafeHop extends BaseHop {
    private ShippingHubDetectionPipeline pipeline;
    private Pid pid;
    private double drivePower;
    private double tolerance;

    private boolean isFinished;
    private boolean isDebouncing;
    private  ElapsedTime debounceTime;


    public DetectHubStrafeHop(ShippingHubDetectionPipeline pipeline, Pid pid, double tolerance){
        this.pipeline = pipeline;
        this.pid = pid;
        this.drivePower = 0;
        this.tolerance = tolerance;

        this.isFinished = false;
        this.isDebouncing = false;
        this.debounceTime = new ElapsedTime();
    }

    public void start() {
        this.pid.resetPid();
    }

    public boolean isFinished() {
        if (isFinished){
            return true;
        }
        return false;
    }

    public void update() {
        double error = this.pipeline.getError();

        this.drivePower = pid.computeDriveAngle(error);
        this.isFinished = isAtTarget(error);
    }

    public double getDriveDirection() {
        return 0;
    }

    public double getDrivePower() {
        return this.drivePower;
    }

    private boolean isAtTarget(double error){
        return Math.abs(error) < tolerance;
    }

}

