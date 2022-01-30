package org.firstinspires.ftc.teamcode.controllers.hops;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;
import org.firstinspires.ftc.teamcode.manipulators.servoActions.IAction;

/**
 * Allows multiple servo actions to be performed at once
 */
public class ParallelHop extends BaseHop {
    private IHop[] hops;

    /**
     * Initializes all of the values
     * @param hops array of hops
     */
    public ParallelHop(IHop[] hops) {
        if (hops == null){
            throw new IllegalArgumentException("Invalid hops (arg #1)");
        }

        for (IHop hop:hops) {
            if (hop == null){
                throw new IllegalArgumentException("Invalid");
            }
        }
        this.hops = hops;
    }

    @Override
    public void start(){
        for (IHop hop: this.hops) {
            hop.start();
        }
    }

    /**
     * updates all of the values along with the position of the servo
     */
    @Override
    public void update(){
        for (IHop hop: this.hops) {
            if (!hop.isFinished()) {
                hop.update();
            }
        }
    }

    /**
     * Returns if the servo has reached its final position
     * @return true if finished, false if not finished
     */
    @Override
    public boolean isFinished() {
        boolean result = true;
        for (IHop hop: this.hops) {
            result = result && hop.isFinished();
        }

        return result;
    }

    public double getDriveDirection(){
        double value = 0;
        for (IHop hop: this.hops) {
            value += hop.getDriveDirection();
        }
        return value;
    }

    public double getDrivePower(){
        double value = 0;
        for (IHop hop: this.hops) {
            value += hop.getDrivePower();
        }
        return value;
    }

    public double getTurnPower(){
        double value = 0;
        for (IHop hop: this.hops) {
            value += hop.getTurnPower();
        }
        return value;
    }

    public double getIntakePower(){
        double value = 0;
        for (IHop hop: this.hops) {
            value += hop.getIntakePower();
        }
        return value;
    }

    public double getSpinPower(){
        double value = 0;
        for (IHop hop: this.hops) {
            value += hop.getSpinPower();
        }
        return value;
    }

    public DropperActions getDropperActions(){
        DropperActions value = DropperActions.NONE;
        for (IHop hop: this.hops) {
            if (hop.getDropperActions() != DropperActions.NONE){
                value = hop.getDropperActions();
            }
        }
        return value;
    }

    public IntakeActions getIntakeActions(){
        IntakeActions value = IntakeActions.NONE;
        for (IHop hop: this.hops) {
            if (hop.getIntakeActions() != IntakeActions.NONE.NONE){
                value = hop.getIntakeActions();
            }
        }
        return value;
    }
}

