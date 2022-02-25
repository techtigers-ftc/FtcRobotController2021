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

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.controllers.AutoController;
import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.hops.DetectHubStrafeHop;
import org.firstinspires.ftc.teamcode.controllers.hops.DropperHop;
import org.firstinspires.ftc.teamcode.controllers.hops.IHop;
import org.firstinspires.ftc.teamcode.controllers.hops.IntakeHop;
import org.firstinspires.ftc.teamcode.controllers.hops.MoveUntilVisibleHop;
import org.firstinspires.ftc.teamcode.cv.ShippingHubDetectionPipeline;
import org.firstinspires.ftc.teamcode.drivers.MecanumDriver;
import org.firstinspires.ftc.teamcode.manipulators.IntakeManipulator;
import org.firstinspires.ftc.teamcode.utils.BarcodeDetector;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.Pid;
import org.openftc.easyopencv.OpenCvCameraRotation;

import java.util.concurrent.TimeoutException;

/*
 * This sample shows use of EOCV's pipeline recording API to start/stop recording
 * when the viewport is tapped. The statistics box will turn red to indicate that
 * recording is active.
 */
@Autonomous
public class ShippingHubDetectorTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.initialize(hardwareMap, telemetry);
        HardwareManager hwManager = HardwareManager.getInstance();

        telemetry.addLine("Opening camera");
        hwManager.openCamera();

        telemetry.addLine("Waiting for Cam Newton to be drafted");
        try {
            hwManager.waitForCamera();
        } catch (TimeoutException e) {
            e.printStackTrace();
        }

        try {

            ShippingHubDetectionPipeline pipeline = new ShippingHubDetectionPipeline("blue");
            hwManager.getCamera().setPipeline(pipeline);
            hwManager.getCamera().startStreaming(640, 480, OpenCvCameraRotation.SIDEWAYS_LEFT);

            IHop[] hops = new IHop[]{
                    new DropperHop(DropperActions.GOTO_3),
                    new MoveUntilVisibleHop(pipeline, 0.65, 20),
                    new DetectHubStrafeHop(pipeline, new Pid(0.75, 0, 25), 0.1)
            };
            AutoController controller = new AutoController(hops);
            MecanumDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                    hwManager.getRightFront(), hwManager.getRightBack());
            IntakeManipulator intake = new IntakeManipulator(hwManager.getIntake(), hwManager.getIntakeMotor());

            for (int i = 0; i < 5; i++) {
                telemetry.addData("Left", pipeline.getLeftValue());
                telemetry.addData("Right", pipeline.getRightValue());
                telemetry.addData("Error", pipeline.getError());
                telemetry.addLine("Waiting for start");
                telemetry.update();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {}
            }
            waitForStart();

            telemetry.addData("Left", pipeline.getLeftValue());
            telemetry.addData("Right", pipeline.getRightValue());
            telemetry.addData("Error", pipeline.getError());
            telemetry.addLine("Waiting for start");
            telemetry.update();

            while (opModeIsActive()) {
                /*
                 * For the purposes of this sample, throttle ourselves to 10Hz loop to avoid burning
                 * excess CPU cycles for no reason. (By default, telemetry is only sent to the DS at 4Hz
                 * anyway). Of course in a real OpMode you will likely not want to do this.
                 */
                controller.update();
                driver.drive(controller);
                intake.manipulate(controller);
                sleep(100);

                telemetry.addData("Left", pipeline.getLeftValue());
                telemetry.addData("Right", pipeline.getRightValue());
                telemetry.addData("Error", pipeline.getError());
                telemetry.addData("Update", Math.random());
                telemetry.update();
            }

        } finally {
            telemetry.addLine("Closing camera");
            HardwareManager.getInstance().getCamera().stopStreaming();
            hwManager.getInstance().closeCamera();
        }
        telemetry.update();
    }
}