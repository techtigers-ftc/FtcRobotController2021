package org.firstinspires.ftc.teamcode.controllers.hops;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;
import org.firstinspires.ftc.teamcode.controllers.IntakeActions;

public class IntakeHop extends BaseHop{
    ElapsedTime runTime = new ElapsedTime();
    IntakeActions intakeActions;
    int time;

    public IntakeHop(IntakeActions actions){
        this.intakeActions = actions;
        this.time = 1500;
    }

    public IntakeHop(IntakeActions actions, int time){
        this.intakeActions = actions;
        this.time = time;
    }

    @Override
    public void start() {
        runTime.reset();
    }

    /**
     * Tells you if mode has finished executing
     *
     * @return True if finished, false otherwise
     */
    @Override
    public boolean isFinished() {
        return runTime.milliseconds() >= this.time;
    }

    /**
     * Allows the mode to update internal parameters
     */
    @Override
    public IntakeActions getIntakeActions(){
        return this.intakeActions;
    }
}
