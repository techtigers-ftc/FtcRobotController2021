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
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Gyroscope;
Mimport com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.controllers.DriverController;
import org.firstinspires.ftc.teamcode.controllers.IController;
import org.firstinspires.ftc.teamcode.controllers.ManipulatorController;
import org.firstinspires.ftc.teamcode.drivers.IDriver;
import org.firstinspires.ftc.teamcode.drivers.MecanumDriver;
import org.firstinspires.ftc.teamcode.manipulators.IManipulator;
import org.firstinspires.ftc.teamcode.manipulators.IntakeManipulator;
import org.firstinspires.ftc.teamcode.manipulators.SlideManipulator;
import org.firstinspires.ftc.teamcode.manipulators.SpinnerManipulator;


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

        DcMotor leftFront = hardwareMap.get(DcMotor.class, "left_front");
        DcMotor leftBack = hardwareMap.get(DcMotor.class, "left_back");
        DcMotor rightFront = hardwareMap.get(DcMotor.class, "right_front");
        DcMotor rightBack = hardwareMap.get(DcMotor.class, "right_back");

        DcMotor spinnerMotor = hardwareMap.get(DcMotor.class, "spinner");
        DcMotor intakeMotor = hardwareMap.get(DcMotor.class, "intake");
        DcMotor slideMotor = hardwareMap.get(DcMotor.class, "slide");

        Servo arm = hardwareMap.get(Servo.class, "arm");
        Servo dropper = hardwareMap.get(Servo.class, "dropper");
        Gyroscope imu;

        leftFront.setDirection(DcMotor.Direction.REVERSE);
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        rightFront.setDirection(DcMotor.Direction.FORWARD);
        rightBack.setDirection(DcMotor.Direction.FORWARD);

        arm.setDirection(Servo.Direction.REVERSE);
        dropper.setDirection(Servo.Direction.REVERSE);

        Gamepad gamepad = gamepad1;

        // IController controller = new DefaultController(gamepad1);

        IController driveController = new DriverController(gamepad1);
        IController manipulatorController = new ManipulatorController(gamepad2);
        IDriver driver = new MecanumDriver(leftFront, leftBack, rightFront, rightBack);
        IManipulator duckySpinner = new SpinnerManipulator(spinnerMotor);
        IManipulator slide = new SlideManipulator(slideMotor, arm, dropper);
        IManipulator intake = new IntakeManipulator(intakeMotor);

        ((SlideManipulator) slide).deleteTelemetry = telemetry;


        telemetry.addData("Waiting for ", "Start");
        telemetry.update();

        // Wait for the game to start (driver presses PLAY)
        waitForStart();

        while (opModeIsActive()) {
            driveController.update();
            manipulatorController.update();
            driver.drive(driveController);

            duckySpinner.manipulate(manipulatorController);
            slide.manipulate(manipulatorController);
            intake.manipulate(manipulatorController);


            telemetry.addData("a", gamepad.a);
            telemetry.addData("b", gamepad.b);
            telemetry.addData("x", gamepad.x);
            telemetry.addData("y", gamepad.y);
            telemetry.addData("Slide Action", manipulatorController.getSlideAction());

            telemetry.update();
        }
    }
}
