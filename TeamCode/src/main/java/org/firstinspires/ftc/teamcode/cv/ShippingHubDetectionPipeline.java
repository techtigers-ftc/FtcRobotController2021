package org.firstinspires.ftc.teamcode.cv;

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
public class ShippingHubDetectionPipeline extends OpenCvPipeline {
    private double error;
    private Mat mat;
    private static final Rect LEFT_ROI = new Rect(
            new Point(0, 0),
            new Point(320, 96));
    private static final Rect RIGHT_ROI = new Rect(
            new Point(320, 0),
            new Point(640, 96));

    private Scalar LOWER_BOUND;
    private Scalar UPPER_BOUND;

    private double leftValue;
    private double rightValue;
    private double avgValue;

    /**
     * Initializes the barcode pipeline
     */
    public ShippingHubDetectionPipeline(String side) {
        this.error = 0;
        this.mat = new Mat();

        if (side.toLowerCase() == "blue"){
            this.LOWER_BOUND = new Scalar(100, 50, 70);
            this.UPPER_BOUND = new Scalar(120, 255, 255);
        } else {
            this.LOWER_BOUND = new Scalar(0, 50, 70);
            this.UPPER_BOUND = new Scalar(20, 255, 255);
        }
    }

    /**
     * @return the error of the robot from the shipping hub
     */
    public double getError() {
        return this.error;
    }

    public double getLeftValue() {
        return this.leftValue;
    }

    public double getRightValue() {
            return this.rightValue;
    }

    public double getAvgValue() {
        return this.avgValue;
    }

    @Override
    public Mat processFrame(Mat input)
    {
        // Change given RGB to HSV to simplify color comparison.
        Imgproc.cvtColor(input, mat, Imgproc.COLOR_RGB2HSV);

        // Filter colors not in between bounds for hue.
        Core.inRange(mat, this.LOWER_BOUND, this.UPPER_BOUND, mat);

        Imgproc.rectangle(mat, LEFT_ROI, new Scalar(100, 0, 0), 3);
        Imgproc.rectangle(mat, RIGHT_ROI, new Scalar(100, 0, 0), 3);

        // Extract regions of interest, where we expect the shipping element to be
        Mat left = mat.submat(LEFT_ROI);
        Mat right = mat.submat(RIGHT_ROI);

        // Determine the percentage of pixels that are inside the color bound
        double leftValue = Core.sumElems(left).val[0] / LEFT_ROI.area() / 255;
        double rightValue = Core.sumElems(right).val[0] / RIGHT_ROI.area() / 255;
        double avgValue = (leftValue+rightValue)/2;

        // Determine the error of the robot from the hub

        this.leftValue = leftValue;
        this.rightValue = rightValue;
        this.avgValue = avgValue;

        if (avgValue > 0.15){
            this.error = rightValue - leftValue;
        } else {
            this.error = (leftValue > rightValue) ? -1 : 1;
        }

        // Release matrices as to not leak memory
        left.release();
        right.release();

        return mat;
    }
}

