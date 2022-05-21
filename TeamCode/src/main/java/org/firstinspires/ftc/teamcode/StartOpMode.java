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

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.robotcore.external.tfod.Recognition;
import org.firstinspires.ftc.teamcode.controllers.DriverController;
import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.ManipulatorController;
import org.firstinspires.ftc.teamcode.drivers.IDriver;
import org.firstinspires.ftc.teamcode.drivers.MecanumDriver;
import org.firstinspires.ftc.teamcode.inputs.IInput;
import org.firstinspires.ftc.teamcode.inputs.State;
import org.firstinspires.ftc.teamcode.inputs.StateUpdater;
import org.firstinspires.ftc.teamcode.manipulators.IManipulator;
import org.firstinspires.ftc.teamcode.manipulators.DropperManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IntakeManipulator;
import org.firstinspires.ftc.teamcode.manipulators.SpinnerManipulator;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.TensorFlowObjectDetector;

import java.util.List;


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

@TeleOp(name="Start Opmode", group="Linear Opmode")
public class StartOpMode extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.initialize(hardwareMap, telemetry);
        HardwareManager hwManager = HardwareManager.getInstance();

        IDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());
        IManipulator intake = new IntakeManipulator(hwManager.getIntake(), hwManager.getIntakeMotor());
        IManipulator spinner = new SpinnerManipulator(hwManager.getSpinnerMotor());
        IManipulator dropper = new DropperManipulator(hwManager.getLeftArm(), hwManager.getRightArm(), hwManager.getCage());

        IController driveController = new DriverController(gamepad1);
        IController manipulatorController = new ManipulatorController(gamepad2);
        IInput[] inputs = new IInput[]{

        };
        State state = new State();
        StateUpdater stateUpdater = new StateUpdater(inputs, state);


        hwManager.getIntake().setPosition(0.04);
        hwManager.getLeftArm().setPosition(0.03);
        hwManager.getRightArm().setPosition(0.03);
        hwManager.getCage().setPosition(0.17);





        // Wait for the game to start (driver presses PLAY)
        waitForStart();

        while (opModeIsActive()) {
            driveController.update();
            manipulatorController.update();
            driver.drive(driveController);

            spinner.manipulate(driveController);
            dropper.manipulate(manipulatorController);
            intake.manipulate(manipulatorController);

            stateUpdater.update();

            telemetry.addData("Left Arm", hwManager.getLeftArm().getPosition());
            telemetry.addData("Right Arm", hwManager.getRightArm().getPosition());
            telemetry.addData("Cage", hwManager.getCage().getPosition());

            telemetry.addData("Right Dpad", gamepad2);
            Orientation imuOrientation = hwManager.getImu().getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES);
            double f = imuOrientation.firstAngle;
            double s = imuOrientation.firstAngle;
            double t = imuOrientation.firstAngle;
            telemetry.addData(f + " : " + s + " : " + t + " : ", null);
            telemetry.addData("Waiting for ", "Start");
            telemetry.update();
            telemetry.update();
        }
    }
}
