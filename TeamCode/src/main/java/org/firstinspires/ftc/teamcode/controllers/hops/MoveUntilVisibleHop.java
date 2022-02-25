package org.firstinspires.ftc.teamcode.controllers.hops;

import org.firstinspires.ftc.teamcode.cv.ShippingHubDetectionPipeline;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

public class MoveUntilVisibleHop extends BaseHop {
    private ShippingHubDetectionPipeline pipeline;
    private double drivePower;
    private double target;
    private boolean isFinished;


    public MoveUntilVisibleHop(ShippingHubDetectionPipeline pipeline, double target, double drivePower){
        this.pipeline = pipeline;
        this.target = target;
        this.drivePower = drivePower;
        this.isFinished = false;
    }

    public boolean isFinished() {
        return this.isFinished;
    }

    public void update() {
        this.isFinished = this.pipeline.getAvgValue() > this.target;;
    }

    public double getDriveDirection() {
        return -Math.PI/2;
    }

    public double getDrivePower() {
        return this.drivePower;
    }

    public void start() {
        HardwareManager.getInstance().getCamera().setPipeline(pipeline);
    }
}