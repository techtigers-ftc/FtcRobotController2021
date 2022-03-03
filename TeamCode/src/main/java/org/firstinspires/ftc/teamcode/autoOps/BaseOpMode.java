/* Copyright (c) 2017 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.firstinspires.ftc.teamcode.autoOps;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.controllers.AutoController;
import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.hops.IHop;
import org.firstinspires.ftc.teamcode.cv.BarcodeScannerPipeline;
import org.firstinspires.ftc.teamcode.cv.ShippingHubDetectionPipeline;
import org.firstinspires.ftc.teamcode.drivers.IDriver;
import org.firstinspires.ftc.teamcode.drivers.MecanumDriver;
import org.firstinspires.ftc.teamcode.manipulators.DropperManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IntakeManipulator;
import org.firstinspires.ftc.teamcode.manipulators.SpinnerManipulator;
import org.firstinspires.ftc.teamcode.utils.BarcodeDetector;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.Pid;
import org.openftc.easyopencv.OpenCvCameraRotation;

import java.util.concurrent.TimeoutException;


/**
 * This file contains an minimal example of a Linear "OpMode". An OpMode is a 'program' that runs in either
 * the autonomous or the teleop period of an FTC match. The names of OpModes appear on the menu
 * of the FTC Driver Station. When an selection is made from the menu, the corresponding OpMode
 * class is instantiated on the Robot Controller and executed.
 * <p>
 * This particular OpMode just executes a basic Tank Drive Teleop for a two wheeled robot
 * It includes all the skeletal structure that all linear OpModes contain.
 * <p>
 * Use Android Studios to Copy this Class, and Paste it into your team's code folder with a new name.
 * Remove or comment out the @Disabled line to add this opmode to the Driver Station OpMode list
 */

@TeleOp(name = "BASE", group = "Linear Opmode")
@Disabled
public class BaseOpMode extends LinearOpMode {
    protected int multiplier;
    protected BNO055IMU imu;
    protected String side;
    protected ShippingHubDetectionPipeline shippingHubPipeline;

    public BaseOpMode(String side) throws IllegalArgumentException {
        super();
        this.side = side.toLowerCase();

        if (!this.side.equals("red") && !this.side.equals("blue")) {
            throw new IllegalArgumentException("Invalid Side (arg #1)");
        }

        this.multiplier = (side.equals("blue")) ? 1 : -1;
        this.shippingHubPipeline = null;
    }

    protected DropperActions getDropperAction(BarcodeDetector barcodeDetector) {
        barcodeDetector.scanBarcode();
        int level = barcodeDetector.getLevel();

        DropperActions dropperLevel = null;
        if (level == 1) {
            dropperLevel = DropperActions.GOTO_1;
        } else if (level == 2) {
            dropperLevel = DropperActions.GOTO_2;
        } else if (level == 3) {
            dropperLevel = DropperActions.GOTO_3;
        }

        if (dropperLevel == null) {
            return DropperActions.GOTO_3;
        }

        return dropperLevel;
    }

    protected IHop[] createHops(DropperActions dropperLevel, int multiplier) {
        return new IHop[]{};
    }

    protected Pid createTurnPid() {
        return new Pid(0.01, 0.005, 0.005);
    } // 0.05, 0, 2.1
    // 0.1, 0, 10
//    0.01, 0.005, 0.005

    // For turns under 10 degrees
    protected Pid createMiniTurnPid() {
        return new Pid(0.01, 0.064, 0.001);
    }

    // For turns between 20 - 30 degrees
    protected Pid createMidTurnPid() {
        return new Pid(0.01, 0.035, 0.005);
    }

    protected Pid createDrivePid() {
        return new Pid(0.030, 0, 0);
    }

    protected Pid createBackwardDrivePid() {
        return new Pid(-0.030, 0, 0);
    }

    protected Pid createShippingHubPid() {
        return new Pid(0.75, 0, 25);
    }

    @Override
    public void runOpMode() {
        HardwareManager.initialize(hardwareMap, telemetry);
        HardwareManager hwManager = HardwareManager.getInstance();

        IDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());
        IManipulator intake = new IntakeManipulator(hwManager.getIntake(), hwManager.getIntakeMotor());
        IManipulator spinner = new SpinnerManipulator(hwManager.getSpinnerMotor());
        IManipulator dropper = new DropperManipulator(hwManager.getLeftArm(), hwManager.getRightArm(), hwManager.getCage());

        // Set reference to the IMU
        this.imu = hwManager.getImu();

        // Open camera and wait for it to be ready
        hwManager.openCamera();
        this.telemetry.addLine("Waiting for camera");
        this.telemetry.update();
        try {
            hwManager.waitForCamera();
        } catch (TimeoutException e) {
            e.printStackTrace();
        }
        this.telemetry.addLine("Camera opened");
        this.telemetry.update();

        // Start streaming camera and wait for it to be ready
        this.telemetry.addLine("Waiting for stream");
        this.telemetry.update();
        hwManager.getCamera().startStreaming(640, 480, OpenCvCameraRotation.SIDEWAYS_LEFT);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.telemetry.addLine("Camera ready");
        this.telemetry.update();

        // Initialize starting manipulator positions
        hwManager.getIntake().setPosition(0.6);
        hwManager.getLeftArm().setPosition(0.03);
        hwManager.getRightArm().setPosition(0.03);
        hwManager.getCage().setPosition(0.09);

        try {

            // Initialize barcode detector and pipeline
            BarcodeScannerPipeline pipeline = new BarcodeScannerPipeline();
            hwManager.getCamera().setPipeline(pipeline);

            waitForStart();

            BarcodeDetector barcodeDetector = new BarcodeDetector(this.side, pipeline);
            DropperActions level = this.getDropperAction(barcodeDetector);

            // Initialize shipping hub detection pipeline
            this.shippingHubPipeline = new ShippingHubDetectionPipeline(this.side);
            hwManager.getCamera().setPipeline(this.shippingHubPipeline);

            IHop[] steps = this.createHops(level, this.multiplier);
            AutoController controller = new AutoController(steps);

            while (opModeIsActive()) {
                controller.update();

                driver.drive(controller);
                spinner.manipulate(controller);
                dropper.manipulate(controller);
                intake.manipulate(controller);

                telemetry.addData("Level", level);
                telemetry.addData("Avg Whiteness", shippingHubPipeline.getAvgValue());

                telemetry.update();
            }
        } finally {
            telemetry.addLine("Closing camera");
            telemetry.update();
            hwManager.closeCamera();
        }
    }
}
