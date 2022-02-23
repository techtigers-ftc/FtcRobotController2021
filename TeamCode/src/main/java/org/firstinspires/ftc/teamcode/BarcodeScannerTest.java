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

/*
 * This sample shows use of EOCV's pipeline recording API to start/stop recording
 * when the viewport is tapped. The statistics box will turn red to indicate that
 * recording is active.
 */
@TeleOp
public class BarcodeScannerTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.initialize(hardwareMap, telemetry);
        HardwareManager hwManager = HardwareManager.getInstance();

        telemetry.addLine("Opening camera");
        openCamera(hwManager);

        BarcodeScannerPipeline pipeline = new BarcodeScannerPipeline();
        hwManager.getCamera().setPipeline(pipeline);

        hwManager.getCamera().startStreaming(640, 480, OpenCvCameraRotation.SIDEWAYS_LEFT);

        telemetry.addLine("Waiting for start");
        telemetry.update();

        /*
         * Wait for the user to press start on the Driver Station
         */
        waitForStart();

        try {
            BarcodeDetector detector = new BarcodeDetector(pipeline, false);

            while (opModeIsActive()) {
                /*
                 * For the purposes of this sample, throttle ourselves to 10Hz loop to avoid burning
                 * excess CPU cycles for no reason. (By default, telemetry is only sent to the DS at 4Hz
                 * anyway). Of course in a real OpMode you will likely not want to do this.
                 */
                sleep(100);

                telemetry.addLine("Scanning bar code");
                detector.scanBarcode();

                telemetry.addData("Position", detector.getLevel());
                telemetry.addData("Update---", Math.random());
                telemetry.update();
            }
//        } catch (InterruptedException ex) {
//            telemetry.addLine("Interrupted exception caught");
        } finally {
            telemetry.addLine("Closing camera");
            hwManager.getCamera().stopStreaming();
            closeCamera(hwManager);
        }
        telemetry.update();
    }

    private static void openCamera(HardwareManager hwManager) {
        Telemetry telemetry = hwManager.getTelemetry();
        hwManager.getCamera().openCameraDeviceAsync(new OpenCvCamera.AsyncCameraOpenListener() {
            @Override
            public void onOpened() {
                telemetry.addLine("Cam Newton Opened");
            }

            @Override
            public void onError(int errorCode) {
                telemetry.addLine("ERROR");
            }
        });
    }

    private static void closeCamera(HardwareManager hwManager) {
        Telemetry telemetry = hwManager.getTelemetry();
        hwManager.getCamera().closeCameraDeviceAsync(new OpenCvCamera.AsyncCameraCloseListener() {
            @Override
            public void onClose() {
                telemetry.addLine("Cam Newton Closed");
            }
        });
    }
}