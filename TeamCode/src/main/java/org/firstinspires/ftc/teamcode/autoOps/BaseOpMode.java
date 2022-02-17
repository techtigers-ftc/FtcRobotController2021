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

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.teamcode.controllers.AutoController;
import org.firstinspires.ftc.teamcode.controllers.DriverController;
import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;
import org.firstinspires.ftc.teamcode.controllers.ManipulatorController;
import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonTurn;
import org.firstinspires.ftc.teamcode.controllers.hops.DropperHop;
import org.firstinspires.ftc.teamcode.controllers.hops.IHop;
import org.firstinspires.ftc.teamcode.controllers.hops.ImuTurn;
import org.firstinspires.ftc.teamcode.controllers.hops.IntakeHop;
import org.firstinspires.ftc.teamcode.controllers.hops.ParallelHop;
import org.firstinspires.ftc.teamcode.controllers.hops.RunSpinner;
import org.firstinspires.ftc.teamcode.drivers.IDriver;
import org.firstinspires.ftc.teamcode.drivers.MecanumDriver;
import org.firstinspires.ftc.teamcode.manipulators.DropperManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IntakeManipulator;
import org.firstinspires.ftc.teamcode.manipulators.SpinnerManipulator;
import org.firstinspires.ftc.teamcode.utils.BarcodeDetector;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.LeftMarkersBarcodeDetector;
import org.firstinspires.ftc.teamcode.utils.Pid;


/**
 * This file contains an minimal example of a Linear "OpMode". An OpMode is a 'program' that runs in either
 * the autonomous or the teleop period of an FTC match. The names of OpModes appear on the menu
 * of the FTC Driver Station. When an selection is made from the menu, the corresponding OpMode
 * class is instantiated on the Robot Controller and executed.
 *
 * This particular OpMode just executes a basic Tank Drive Teleop for a two wheeled robot
 * It includes all the skeletal structure that all linear OpModes contain.
 *
 * Use Android Studios to Copy this Class, and Paste it into your team's code folder with a new name.
 * Remove or comment out the @Disabled line to add this opmode to the Driver Station OpMode list
 */

@TeleOp(name="BASE", group="Linear Opmode")
@Disabled
public class BaseOpMode extends LinearOpMode {
    protected int multiplier;
    protected BNO055IMU imu;

    public BaseOpMode(String side) throws IllegalArgumentException{
        super();
        side = side.toLowerCase();

        if (!side.equals("red") && !side.equals("blue")){
            throw new IllegalArgumentException("Invalid Side (arg #1)");
        }

        this.multiplier = (side.equals("blue"))? 1 : -1;
    }

    protected DropperActions scanBarcode(BarcodeDetector barcodeDetector) throws InterruptedException {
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

    protected IHop[] createHops(DropperActions dropperLevel, int multiplier){
        return new IHop[]{};
    }

    protected Pid createTurnPid(){
        return new Pid(0.1, 0, 8);
    } // 0.05, 0, 2.1
    // 0.1, 0, 10

    protected Pid createDrivePid(){
        return new Pid(0.05, 0, 5);
    }

    protected Pid createBackwardDrivePid(){
        return new Pid(-0.05, 0, -5);
    }

    @Override
    public void runOpMode() throws InterruptedException {
        HardwareManager.initialize(hardwareMap, telemetry);
        HardwareManager hwManager = HardwareManager.getInstance();

        IDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());
        IManipulator intake = new IntakeManipulator(hwManager.getIntake(), hwManager.getIntakeMotor());
        IManipulator spinner = new SpinnerManipulator(hwManager.getSpinnerMotor());
        IManipulator dropper = new DropperManipulator(hwManager.getLeftArm(), hwManager.getRightArm(), hwManager.getCage());

        BarcodeDetector barcodeDetector = null;

        if (this.multiplier == 1) {
            barcodeDetector =  new BarcodeDetector(hwManager.getWebcamName(), hardwareMap);
        } else {
            barcodeDetector =  new LeftMarkersBarcodeDetector(hwManager.getWebcamName(), hardwareMap);
        }


        hwManager.getIntake().setPosition(0.3);
        hwManager.getLeftArm().setPosition(0.03);
        hwManager.getRightArm().setPosition(0.03);
        hwManager.getCage().setPosition(0.09);

        this.imu = hwManager.getImu();

        waitForStart();

        DropperActions level = this.scanBarcode(barcodeDetector);
        IHop[] steps = this.createHops(level, this.multiplier);
        AutoController controller = new AutoController(steps);

        while (opModeIsActive()) {
            controller.update();

            driver.drive(controller);
            spinner.manipulate(controller);
            dropper.manipulate(controller);
            intake.manipulate(controller);

            telemetry.addData("Level", level);

            telemetry.update();
        }
    }
}
