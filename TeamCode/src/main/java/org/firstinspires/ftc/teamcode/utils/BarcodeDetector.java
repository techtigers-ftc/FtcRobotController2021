package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.tfod.Recognition;
import org.firstinspires.ftc.teamcode.cv.BarcodeScannerPipeline;
import org.firstinspires.ftc.teamcode.cv.ShippingElementPosition;
import org.firstinspires.ftc.teamcode.utils.TensorFlowObjectDetector;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraRotation;

import java.util.List;

/**
 * Start a pipeline and use of the position detected to
 * determine the level
 */
public class BarcodeDetector {
    BarcodeScannerPipeline pipeline;
    private boolean isRedAlliance;
    private final int SLEEP_DURATION = 500;
    private int level;

    /**
     * Initializes a new barcode detector
     *
     * @param isRedAlliance true if the robot is on the red alliance
     */
    public BarcodeDetector(boolean isRedAlliance) {
        this.isRedAlliance = isRedAlliance;
    }

    /**
     * Starts the pipeline and runs a scan until a reasonable confidence level,
     * determining the level to drop
     */
    public void scanBarcode() {
        ShippingElementPosition position = pipeline.getPosition();
        if (!isRedAlliance) {
            if (position == ShippingElementPosition.LEFT) {
                this.level = 2;
            } else if (position == ShippingElementPosition.RIGHT) {
                this.level = 3;
            } else {
                this.level = 1;
            }
        } else {
            if (position == ShippingElementPosition.LEFT) {
                this.level = 1;
            } else if (position == ShippingElementPosition.RIGHT) {
                this.level = 2;
            } else {
                this.level = 3;
            }
        }
    }

    public void start() {
        OpenCvCamera camera = HardwareManager.getInstance().getCamera();

        this.pipeline = new BarcodeScannerPipeline();
        camera.setPipeline(pipeline);
        camera.startStreaming(640, 480, OpenCvCameraRotation.SIDEWAYS_LEFT);
    }

    public void stop() {
        HardwareManager.getInstance().getCamera().stopStreaming();
    }

    /**
     * @return the level detected by the barcode scanner
     */
    public int getLevel() {
        return this.level;
    }
}
