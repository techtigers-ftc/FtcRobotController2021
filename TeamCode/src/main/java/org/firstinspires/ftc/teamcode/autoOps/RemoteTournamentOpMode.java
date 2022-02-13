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

import org.firstinspires.ftc.teamcode.autoOps.BaseOpMode;
import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;
import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonTurn;
import org.firstinspires.ftc.teamcode.controllers.hops.DropperHop;
import org.firstinspires.ftc.teamcode.controllers.hops.IHop;
import org.firstinspires.ftc.teamcode.controllers.hops.IntakeHop;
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

@Autonomous(name="Remote Tournament OpMode", group="Remote")
public class RemoteTournamentOpMode extends BaseOpMode {
    public RemoteTournamentOpMode() throws IllegalArgumentException {
        super("blue");
    }

    @Override
    protected IHop[] createHops(DropperActions dropperLevel, int multiplier){
        return new IHop[]{
                new DeadReckonDrive(0.5, -Math.PI/2, 200),
                new DeadReckonDrive(multiplier * 0.5, 0, 1050),
                new DeadReckonDrive(multiplier * 0.25, 0, 700),
                new RunSpinner(multiplier * 0.5, 3000),
                new ParallelHop(new IHop[]{
                        new DeadReckonDrive(multiplier * 0.5, Math.PI, 2500),
                        new DropperHop(dropperLevel)
                }),
//                new DeadReckonDrive(0.5, Math.PI/2, 1000),
                new DeadReckonDrive(multiplier * 0.5, -Math.PI/2, 300),
                new DropperHop(DropperActions.DROP, 2000),
                new DeadReckonDrive(multiplier * 0.5, Math.PI/2, 250),
                new DeadReckonTurn(multiplier, 350), // replace with imu turn

                new DeadReckonDrive(multiplier * 0.5, 0, 1500),

                new ParallelHop(new IHop[] {
                        new DeadReckonDrive(1, 9*Math.PI/20, 600),
                        new DropperHop(DropperActions.RECEIVE, 600),
                        new IntakeHop(IntakeActions.RECEIVE, 600),
                }),
                new DeadReckonDrive(0.25, Math.PI/2, 1700),
                new DeadReckonDrive(0.5, -Math.PI/2, 300),
                new DeadReckonDrive(0.5, 0, 800),

                new DeadReckonDrive(0.5, -9*Math.PI/20, 2600),

                new ParallelHop(new IHop[]{
                        new DeadReckonDrive(0.5, Math.PI, 400),
                        new DropperHop(DropperActions.GOTO_3),
                }),

                new DeadReckonTurn(-0.5, 900),
                new DeadReckonDrive(0.5, -Math.PI/2, 100),
                new DropperHop(DropperActions.DROP, 700),
                new DeadReckonDrive(0, -Math.PI/2, 500),

                new DeadReckonDrive(0.5, Math.PI/2, 250),
                new DeadReckonTurn(1, 350),

                new DeadReckonDrive(1, 0, 600),

                new ParallelHop(new IHop[] {
                        new DeadReckonDrive(0.5, 9*Math.PI/20, 2700),
                        new DropperHop(DropperActions.RECEIVE),
//                        new IntakeHop(IntakeActions.RECEIVE, 2700),
                }),
        };
    }
}
