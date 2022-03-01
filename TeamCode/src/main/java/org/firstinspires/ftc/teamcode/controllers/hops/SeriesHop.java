package org.firstinspires.ftc.teamcode.controllers.hops;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;

public class SeriesHop extends BaseHop {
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

    public SeriesHop(IHop[] hops) throws IllegalArgumentException{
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

    private void gotoNextHop() {
        this.hopIndexIndex++;
        this.currentHop = this.hops.length == this.hopIndexIndex? new NothingHop() : this.hops[this.hopIndexIndex];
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

    public DropperActions getDropperAction() {
        return this.dropperActions;
    }

    public IntakeActions getIntakeAction() {
        return this.intakeActions;
    }


}
