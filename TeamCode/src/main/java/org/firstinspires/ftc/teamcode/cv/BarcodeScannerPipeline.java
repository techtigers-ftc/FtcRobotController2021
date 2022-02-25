package org.firstinspires.ftc.teamcode.cv;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.imgproc.Imgproc;
import org.openftc.easyopencv.OpenCvPipeline;

/**
 * This class processes frames from the camera and determines the position
 * of the team shipping element. It tells us the position of the team
 * shipping element by setting its internal value of "position" to
 * the current position
 */
public class BarcodeScannerPipeline extends OpenCvPipeline {
    private ShippingElementPosition position;
    private Mat mat;
    private static final Rect LEFT_ROI = new Rect(
            new Point(64, 60),
            new Point(256, 300));
    private static final Rect RIGHT_ROI = new Rect(
            new Point(384, 60), // 480, 240
            new Point(576, 300));
    private final double PERCENT_COLOR_THRESHOLD = 0.3;

    // Blue
//    private static Scalar LOWER_BOUND = new Scalar(100, 50, 70);
//    private static Scalar UPPER_BOUND = new Scalar(120, 255, 255);

    // Red
//    private static Scalar LOWER_BOUND = new Scalar(0, 50, 70);
//    private static Scalar UPPER_BOUND = new Scalar(20, 255, 255);

    // Green
    private static Scalar LOWER_BOUND = new Scalar(70, 50, 70);
    private static Scalar UPPER_BOUND = new Scalar(90, 255, 255);

    private boolean isReady;

    /**
     * Initializes the barcode pipeline
     */
    public BarcodeScannerPipeline() {
        this.position = ShippingElementPosition.NONE;
        this.mat = new Mat();
        this.isReady = false;
    }

    /**
     * @return the position of the shipping element
     */
    public ShippingElementPosition getPosition() {
        return this.position;
    }

    @Override
    public Mat processFrame(Mat input)
    {
        this.isReady = true;
        // Change given RGB to HSV to simplify color comparison.
        Imgproc.cvtColor(input, mat, Imgproc.COLOR_RGB2HSV);

        // Filter colors not in between bounds for hue.
        Core.inRange(mat, LOWER_BOUND, UPPER_BOUND, mat);

        Imgproc.rectangle(mat, LEFT_ROI, new Scalar(100, 0, 0), 3);
        Imgproc.rectangle(mat, RIGHT_ROI, new Scalar(100, 0, 0), 3);

        // Extract regions of interest, where we expect the shipping hub to be
        Mat left = mat.submat(LEFT_ROI);
        Mat right = mat.submat(RIGHT_ROI);

        // Determine the percentage of pixels that are inside the color bound
        double leftValue = Core.sumElems(left).val[0] / LEFT_ROI.area() / 255;
        double rightValue = Core.sumElems(right).val[0] / RIGHT_ROI.area() / 255;

        // Determine the position of the element
        if (leftValue > PERCENT_COLOR_THRESHOLD) {
            this.position = ShippingElementPosition.LEFT;
        } else if (rightValue > PERCENT_COLOR_THRESHOLD) {
            this.position = ShippingElementPosition.RIGHT;
        } else {
            this.position = ShippingElementPosition.NONE;
        }

        // Release matrices as to not leak memory
        left.release();
        right.release();

        return mat;
    }

    public boolean isReady(){
        return this.isReady;
    }
}

