package org.firstinspires.ftc.teamcode.controllers;

import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonDrive;
import org.firstinspires.ftc.teamcode.controllers.hops.DeadReckonTurn;
import org.firstinspires.ftc.teamcode.controllers.hops.DropperHop;
import org.firstinspires.ftc.teamcode.controllers.hops.IHop;
import org.firstinspires.ftc.teamcode.controllers.hops.ImuTurn;
import org.firstinspires.ftc.teamcode.controllers.hops.IntakeHop;
import org.firstinspires.ftc.teamcode.controllers.hops.NothingHop;
import org.firstinspires.ftc.teamcode.controllers.hops.ParallelHop;
import org.firstinspires.ftc.teamcode.controllers.hops.RunSpinner;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.Pid;

/**
 * A controller that runs a set of hop Index given to it
 */
public class AutoController implements IController{
    private double drivePower;
    private double turnPower;
    private double driveDirection;
    private double spinPower;
    private double intakePower;
    private int hopIndexIndex;
    private IHop[] hops;
    private IHop currentHop;
    private DropperActions dropperActions;
    private IntakeActions intakeActions;

    /**
     * Initializes AutoController and expects an array of hop Index. If the array is empty, then the
     * controller does nothing
     * @param hops The arr
     */
    public AutoController(IHop[] hops) throws IllegalArgumentException{
        if (hops == null) {
            throw new IllegalArgumentException("Invalid hops (arg #1)");
        }
        this.hops = hops;
        this.driveDirection = 0;
        this.drivePower = 0;
        this.turnPower = 0;
        this.hopIndexIndex = -1;
        this.gotoNextHop();
    }

    public static AutoController createController(HardwareManager hwManager, int level, boolean isTesting){
        DropperActions dropperLevel = null;
        if (level == 1) {
            dropperLevel = DropperActions.GOTO_1;
        } else if (level == 2) {
            dropperLevel = DropperActions.GOTO_2;
        } else if (level == 3) {
            dropperLevel = DropperActions.GOTO_3;
        }

        if (dropperLevel == null) {
            return new AutoController(new IHop[] {null});
        }

        if (isTesting == true){
            return  new AutoController(new IHop[]{
                new ImuTurn(hwManager.getImu(), new Pid(0.02,0, 1.1), 90,2),
                    new ImuTurn(hwManager.getImu(), new Pid(10,0, 0), 90,1)
            });
        }

        return new AutoController(new IHop[]{
                new DeadReckonDrive(0.5, -Math.PI/2, 100),
                new DeadReckonDrive(0.5, 0, 1050),
                new DeadReckonDrive(0.25, 0, 600),
                new RunSpinner(0.5, 3000),
                new ParallelHop(new IHop[]{
                        new DeadReckonDrive(0.5, Math.PI, 2500),
                        new DropperHop(dropperLevel)
                }),
                new DeadReckonDrive(0.5, Math.PI/2, 1000),
                new DeadReckonDrive(0.5, -Math.PI/2, 600),
                new DropperHop(DropperActions.DROP),
                new DeadReckonDrive(0.5, Math.PI/2, 300),
                new DeadReckonTurn(1, 350),

                new DeadReckonDrive(0.5, 0, 1500),

                new ParallelHop(new IHop[] {
                        new DeadReckonDrive(1, 9*Math.PI/20, 800),
                        new DropperHop(DropperActions.RECEIVE),
                        new IntakeHop(IntakeActions.RECEIVE, 800),
                }),
                new DeadReckonDrive(0.5, Math.PI/2, 600), // originally 1700
                new DeadReckonDrive(0.25, Math.PI/2, 800), // originally 1700

                new DeadReckonDrive(0.5, -Math.PI/2, 300),
                new DeadReckonDrive(0.5, 0, 800),

                new DeadReckonDrive(0.5, -9*Math.PI/20, 2600),

                new ParallelHop(new IHop[]{
                        new DeadReckonDrive(0.5, Math.PI, 700),
                        new DropperHop(DropperActions.GOTO_3),
                }),

                new DeadReckonTurn(-0.5, 900),
                new DeadReckonDrive(0.5, -Math.PI/2, 100),
                new DropperHop(DropperActions.DROP),
                new DeadReckonDrive(0, -Math.PI/2, 500),

                new DeadReckonDrive(0.5, Math.PI/2, 250),
                new DeadReckonTurn(1, 350),

                new DeadReckonDrive(0.5, 0, 1200),

                new ParallelHop(new IHop[] {
                        new DeadReckonDrive(0.5, 9*Math.PI/20, 2700),
                        new DropperHop(DropperActions.RECEIVE),
                        new IntakeHop(IntakeActions.RECEIVE, 2700),
                }),
        });
    }

    private void gotoNextHop() {
        this.hopIndexIndex++;
        this.currentHop = this.hops.length == this.hopIndexIndex? new NothingHop() : this.hops[AutoController.this.hopIndexIndex];
        this.currentHop.start();
    }

    @Override
    public void update() {
        // Entirely Rick Chubb's fault
        this.currentHop.update();
        this.driveDirection = this.currentHop.getDriveDirection();
        this.drivePower = this.currentHop.getDrivePower();
        this.turnPower = this.currentHop.getTurnPower();

        this.spinPower = this.currentHop.getSpinPower();
        this.intakePower = this.currentHop.getIntakePower();

        this.dropperActions = this.currentHop.getDropperActions();
        this.intakeActions = this.currentHop.getIntakeActions();

        if (currentHop.isFinished()) {
            this.gotoNextHop();
        }
    }

    @Override
    public double getDriveDirection() {
        return this.driveDirection;
    }

    @Override
    public double getDrivePower() {
        return this.drivePower;
    }

    @Override
    public double getTurnPower() {
        return this.turnPower;
    }

    @Override
    public double getIntakePower() {
        return this.intakePower;
    }

    @Override
    public double getSpinPower() {
        return this.spinPower;
    }

    @Override
    public DropperActions getDropperAction() {
        return this.dropperActions;
    }

    @Override
    public IntakeActions getIntakeAction() {
        return this.intakeActions;
    }
}