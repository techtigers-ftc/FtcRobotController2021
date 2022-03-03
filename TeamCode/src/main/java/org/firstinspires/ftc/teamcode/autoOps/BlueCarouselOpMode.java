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

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.DetectHubStrafeHop;
import org.firstinspires.ftc.teamcode.controllers.hops.DriveAndIntakeBlockHop;
import org.firstinspires.ftc.teamcode.controllers.hops.DropperHop;
import org.firstinspires.ftc.teamcode.controllers.hops.IHop;
import org.firstinspires.ftc.teamcode.controllers.hops.ImuDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.ImuTurn;
import org.firstinspires.ftc.teamcode.controllers.hops.MoveUntilVisibleHop;
import org.firstinspires.ftc.teamcode.controllers.hops.NothingHop;
import org.firstinspires.ftc.teamcode.controllers.hops.ParallelHop;
import org.firstinspires.ftc.teamcode.controllers.hops.RunSpinner;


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

@Autonomous(name="BLUE Carousel Park Square 2.0", group="BlueCarouselNew")
public class BlueCarouselOpMode extends BaseOpMode {
    public BlueCarouselOpMode() throws IllegalArgumentException {
        super("blue");
    }

    @Override
    protected IHop[] createHops(DropperActions dropperLevel, int multiplier){
//        HopBuilder builder = new HopBuilder();
//        return builder.add(new MoveUntilVisibleHop(this.shippingHubPipeline, 0.2, 0.25))
//                .add(new DetectHubStrafeHop(this.shippingHubPipeline, createShippingHubPid(), 0.1))
//                .build();

        MoveUntilVisibleHop moveHop = new MoveUntilVisibleHop(this.shippingHubPipeline,
                (multiplier == 1)? 0.15: 0.15, 0.25);

        return new IHop[]{
                new ImuDrive(imu, this.createBackwardDrivePid(), 0.25, -Math.PI/2,
                        0, 400, 2),
                new ImuTurn(imu, createMiniTurnPid(), 0, 2),
                new DeadReckonDrive(multiplier * 0.5, 0, 800),
                new ImuTurn(imu, createMiniTurnPid(), 0, 2),
                new DeadReckonDrive(multiplier * 0.25, 0, 800),
                new RunSpinner(multiplier * 0.6, 2200),

                new ImuDrive(imu, this.createBackwardDrivePid(), 0.3, -Math.PI/2,
                        0, 2500, 2),
                new ImuTurn(imu, this.createTurnPid(), multiplier * 90, 2),
                moveHop,
                new DetectHubStrafeHop(this.shippingHubPipeline, createShippingHubPid(), 0.15),

                new ImuDrive(imu, this.createDrivePid(), multiplier * 0.25, Math.PI/2,
                        90, 100, 2),
                new DropperHop(dropperLevel, 500),
                new ImuDrive(imu, this.createBackwardDrivePid(), multiplier * 0.25, -Math.PI/2,
                        90, 200, 2),
                new DropperHop(DropperActions.DROP),

                new ImuDrive(imu, this.createDrivePid(), multiplier * 0.4, Math.PI/2,
                        90, 1000, 2),
                new DropperHop(DropperActions.RECEIVE, 500),
                new ImuTurn(imu, createTurnPid(), multiplier * -90, 2),
                new DeadReckonDrive(multiplier * 0.4, 0, 1000),
                new ImuDrive(imu, this.createBackwardDrivePid(), multiplier * 0.25, -Math.PI/2,
                        -90, 1200, 2),
        };

    }
}
