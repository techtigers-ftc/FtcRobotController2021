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

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.teamcode.controllers.PIDDriveTestController;
import org.firstinspires.ftc.teamcode.controllers.PIDTestController;
import org.firstinspires.ftc.teamcode.drivers.IDriver;
import org.firstinspires.ftc.teamcode.drivers.MecanumDriver;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import java.text.DecimalFormat;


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

@TeleOp(name="PID test", group="Linear Opmode")
public class PIDTestOpMode extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.initialize(hardwareMap, telemetry);
        HardwareManager hwManager = HardwareManager.getInstance();

        hwManager.getIntake().setPosition(0.6);
        hwManager.getLeftArm().setPosition(0.03);
        hwManager.getRightArm().setPosition(0.03);
        hwManager.getCage().setPosition(0.17);

        IDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());
        PIDTestController driveController = new PIDTestController(gamepad1);
//        PIDDriveTestController driveController = new PIDDriveTestController(gamepad1);

        waitForStart();

        while (opModeIsActive()) {
            driveController.update();
            driver.drive(driveController);

            Orientation imuOrientation = hwManager.getImu().getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES);

            DecimalFormat round = new DecimalFormat("0.000");
            telemetry.addData("", driveController.getSelector());
            telemetry.addData("Kp    : ", round.format(driveController.getKp()));
            telemetry.addData("Ki    : ", round.format(driveController.getKi()));
            telemetry.addData("Kd    : ", round.format(driveController.getKd()));
            telemetry.addData("Angle : ", round.format(driveController.getTargetAngle()));
            telemetry.addData("---------------------", null);
            telemetry.addData("Current Angle: ", imuOrientation.firstAngle);
            telemetry.addData( "Is Running  : ", driveController.isTurning());
            telemetry.update();
        }
    }
}
