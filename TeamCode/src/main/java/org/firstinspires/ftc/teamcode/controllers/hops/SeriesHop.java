package org.firstinspires.ftc.teamcode.controllers.hops;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;

public class SeriesHop extends BaseHop {
    /**
     * This class executes a series of hops in order
     */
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
    private boolean isFinished;

    public SeriesHop(IHop[] hops) throws IllegalArgumentException{
        /**
         * Setting and initializing params
         */
        if (hops == null) {
            throw new IllegalArgumentException("Invalid hops (arg #1)");
        }
        this.hops = hops;
        this.driveDirection = 0;
        this.drivePower = 0;
        this.turnPower = 0;
        this.hopIndexIndex = -1;
        this.gotoNextHop();
        this.isFinished = false;
    }

    private void gotoNextHop() {
        //calculating whether to go to the next hop or not
        //if final hop in array, use a nothing hop
        this.hopIndexIndex++;
        if (this.hops.length == this.hopIndexIndex){
            isFinished = true;
        } else{
            currentHop = this.hops[hopIndexIndex];
        }
        this.currentHop.start();
    }

    @Override
    public void update() {
        // sets the hop's properties to the series hop's properties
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
    //set drive direction
    public double getDriveDirection() {
        return this.driveDirection;
    }

    @Override
    //set drive power
    public double getDrivePower() {
        return this.drivePower;
    }

    @Override
    //set turn power
    public double getTurnPower() {
        return this.turnPower;
    }

    @Override
    //set inake power
    public double getIntakePower() {
        return this.intakePower;
    }

    @Override
    //set spin power
    public double getSpinPower() {
        return this.spinPower;
    }

    public DropperActions getDropperAction() {
        return this.dropperActions;
    }

    public IntakeActions getIntakeAction() {
        return this.intakeActions;
    }

    @Override
    public boolean isFinished(){
        return this.isFinished();
    }


}
