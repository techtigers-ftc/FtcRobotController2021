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

package org.firstinspires.ftc.teamcode.autoOps.blue;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.autoOps.BaseOpMode;
import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonTurn;
import org.firstinspires.ftc.teamcode.controllers.hops.DropperHop;
import org.firstinspires.ftc.teamcode.controllers.hops.IHop;
import org.firstinspires.ftc.teamcode.controllers.hops.ImuDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.ImuTurn;
import org.firstinspires.ftc.teamcode.controllers.hops.ParallelHop;
import org.firstinspires.ftc.teamcode.controllers.hops.RunSpinner;
import org.firstinspires.ftc.teamcode.utils.BarcodeDetector;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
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

@Autonomous(name="BLUE Carousel Fail-safe", group="zFail-Safe")
@Disabled
public class BlueCarouselFailSafeOpMode extends BaseOpMode {
    public BlueCarouselFailSafeOpMode() throws IllegalArgumentException {
        super("blue");
    }


    @Override
    protected DropperActions getDropperAction(BarcodeDetector barcodeDetector) {
        return DropperActions.GOTO_3;
    }

    @Override
    protected IHop[] createHops(DropperActions dropperLevel, int multiplier){
        return new IHop[]{
                // Drive to Carousel
                new ImuDrive(imu, createBackwardDrivePid(), 0.25, -Math.PI/2,
                        0, 200, 2),

                new DeadReckonDrive(multiplier * 0.5, 0, 900 + (-200 * multiplier)), // 700 blue, 1100 red
                new DeadReckonDrive(multiplier * 0.25, 0, 800),

                // Spin Carousel
                new RunSpinner(multiplier * 0.5, 3000),

                // Drive back and back into wall
                new ImuDrive(imu, createBackwardDrivePid(), 0.5, -Math.PI/2,
                        0, 300, 2),
                new ImuTurn(imu, this.createTurnPid(), multiplier * -90, 2),
                new ImuDrive(imu, createBackwardDrivePid(), 0.25, -Math.PI/2,
                        multiplier * -90, 1000, 2),

                // Go into square and forward a little bit
                new DeadReckonDrive(multiplier * 0.5, Math.PI, 800),
                new ImuDrive(imu, createDrivePid(), 0.5, Math.PI/2,
                        multiplier * -90, 100, 2)
        };
    }
}
