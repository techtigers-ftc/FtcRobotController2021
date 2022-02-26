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

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.autoOps.BaseOpMode;
import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;
import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.DropperHop;
import org.firstinspires.ftc.teamcode.controllers.hops.IHop;
import org.firstinspires.ftc.teamcode.controllers.hops.ImuDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.ImuTurn;
import org.firstinspires.ftc.teamcode.controllers.hops.IntakeHop;
import org.firstinspires.ftc.teamcode.controllers.hops.ParallelHop;
import org.firstinspires.ftc.teamcode.controllers.hops.RunSpinner;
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

@Autonomous(name="BLUE Warehouse Multi-Block", group="BlueWarehouse")
@Disabled
public class BlueWarehouseIdealOpMode extends BaseOpMode {
    public BlueWarehouseIdealOpMode() throws IllegalArgumentException {
        super("blue");
    }

    @Override
    protected IHop[] createHops(DropperActions dropperLevel, int multiplier){
        return new IHop[]{
                // Strafe and align with shipping hub
                new ParallelHop(new IHop[]{
                        new DeadReckonDrive(multiplier * 0.5, 0, 1250),
                        new DropperHop(dropperLevel, 500)
                }),

                // Back up and drop block
                new ImuDrive(imu, createBackwardDrivePid(), 0.5, -Math.PI/2,
                        0, 450, 2),
                new DropperHop(DropperActions.DROP, 800),

                // Go forward and turn towards warehouse
                new ImuDrive(imu, createDrivePid(), 0.5, Math.PI/2,
                        0, 350, 2),
                new ImuTurn(imu, createTurnPid(), multiplier * -90, 10),

                // Strafe into wall
                new DeadReckonDrive(multiplier * 0.5, 0, 1000),

                // First Block

                // Drive into warehouse and intake freight
                new ParallelHop(new IHop[] {
                        new ImuDrive(imu, createDrivePid(), 0.75, Math.PI/2,
                                multiplier * -86, 1350, 2),
                        new DropperHop(DropperActions.RECEIVE, 600),
                        new IntakeHop(IntakeActions.RECEIVE, 600),
                }),
                new ImuDrive(imu, createDrivePid(), 0.25, Math.PI/2,
                        multiplier * -86, 1400, 2),

                // Back up and strafe to wall
                new DeadReckonDrive(1, -Math.PI/2, 250),
                new DeadReckonDrive(multiplier, 0, 200),

                // Back out of warehouse, strafe away from wall and turn towards shipping hub
                new ImuDrive(imu, createBackwardDrivePid(), 0.75, -Math.PI/2,
                        multiplier * -86, 1150, 2),
                new DeadReckonDrive(multiplier * 0.5, Math.PI, 400),
                new DropperHop(DropperActions.GOTO_3, 200),
                new ImuTurn(imu, this.createTurnPid(), 0, 2),

                // Back up and drop freight
                new ImuDrive(imu, createBackwardDrivePid(), 0.5, -Math.PI/2,
                        0, 200, 2),
                new DropperHop(DropperActions.DROP, 800),

                // Back out and turn towards warehouse
                new ImuDrive(imu, createDrivePid(), 0.5, Math.PI/2,
                        0, 350, 2),
                new ImuTurn(imu, createTurnPid(), multiplier * -90, 5),

                // Strafe into wall
                new DeadReckonDrive(multiplier * 0.5, 0, 1500),

                // Second Block

                // Drive into warehouse and intake freight
                new ParallelHop(new IHop[] {
                        new ImuDrive(imu, createDrivePid(), 0.75, Math.PI/2,
                                multiplier * -86, 1350, 2),
                        new DropperHop(DropperActions.RECEIVE, 600),
                        new IntakeHop(IntakeActions.RECEIVE, 600),
                }),
                new ImuDrive(imu, createDrivePid(), 0.25, Math.PI/2,
                        multiplier * -86, 1400, 2),

                // Back up and strafe to wall
                new DeadReckonDrive(1, -Math.PI/2, 250),
                new DeadReckonDrive(multiplier, 0, 200),

                // Back out of warehouse, strafe away from wall and turn towards shipping hub
                new ImuDrive(imu, createBackwardDrivePid(), 0.75, -Math.PI/2,
                        multiplier * -86, 1150, 2),
                new DeadReckonDrive(multiplier * 0.5, Math.PI, 400),
                new DropperHop(DropperActions.GOTO_3, 200),
                new ImuTurn(imu, this.createTurnPid(), 0, 2),

                // Back up and drop freight
                new ImuDrive(imu, createBackwardDrivePid(), 0.5, -Math.PI/2,
                        0, 200, 2),
                new DropperHop(DropperActions.DROP, 800),

                // Back out and turn towards warehouse
                new ImuDrive(imu, createDrivePid(), 0.5, Math.PI/2,
                        0, 350, 2),
                new ImuTurn(imu, createTurnPid(), multiplier * -90, 5),

                // Strafe into wall
                new DeadReckonDrive(multiplier * 0.5, 0, 1500),

                new ParallelHop(new IHop[] {
                        new ImuDrive(imu, createDrivePid(), 1, Math.PI/2,
                                multiplier * -88, 900, 2),
                        new DropperHop(DropperActions.RECEIVE, 600),
                }),
        };
    }
}
