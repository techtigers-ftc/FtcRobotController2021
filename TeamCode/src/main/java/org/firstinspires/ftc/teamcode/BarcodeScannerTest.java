/*
 * Copyright (c) 2019 OpenFTC Team
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package org.firstinspires.ftc.teamcode;

import android.renderscript.ScriptGroup;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.cv.BarcodeScannerPipeline;
import org.firstinspires.ftc.teamcode.utils.BarcodeDetector;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Scalar;
import org.opencv.core.Rect;
import org.opencv.imgproc.Imgproc;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraFactory;
import org.openftc.easyopencv.OpenCvCameraRotation;
import org.openftc.easyopencv.OpenCvInternalCamera;
import org.openftc.easyopencv.OpenCvPipeline;
import org.openftc.easyopencv.PipelineRecordingParameters;

import java.util.concurrent.TimeoutException;

/*
 * This sample shows use of EOCV's pipeline recording API to start/stop recording
 * when the viewport is tapped. The statistics box will turn red to indicate that
 * recording is active.
 */
@TeleOp
@Disabled
public class BarcodeScannerTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.initialize(hardwareMap, telemetry);
        HardwareManager hwManager = HardwareManager.getInstance();

        hwManager.openCamera();
        telemetry.addLine("Opening camera");
        telemetry.update();

        try {
            hwManager.waitForCamera();
        } catch (TimeoutException e) {
            e.printStackTrace();
        }
        telemetry.addLine("Waiting for Cam Newton to be drafted");
        telemetry.update();


        hwManager.getCamera().startStreaming(640, 480, OpenCvCameraRotation.SIDEWAYS_LEFT);
        telemetry.addLine("Started Stream");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        telemetry.addLine("Waiting for start");
        telemetry.update();


        try {
            BarcodeScannerPipeline pipeline = new BarcodeScannerPipeline();
            hwManager.getCamera().setPipeline(pipeline);
            BarcodeDetector detector = new BarcodeDetector("blue", pipeline);

            waitForStart();

            while (opModeIsActive()) {
                telemetry.addLine("Scanning bar code");
                detector.scanBarcode();

                telemetry.addData("Position", detector.getLevel());
                telemetry.addData("Update---", Math.random());
                telemetry.update();
            }
        } finally {
            telemetry.addLine("Closing camera");
            hwManager.getInstance().closeCamera();
        }
        telemetry.update();
    }
}