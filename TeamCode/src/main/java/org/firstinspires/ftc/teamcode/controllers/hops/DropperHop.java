package org.firstinspires.ftc.teamcode.controllers.hops;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.controllers.DropperActions;

public class DropperHop extends BaseHop{
    ElapsedTime runTime = new ElapsedTime();
    DropperActions dropperActions;
    int time;

    public DropperHop(DropperActions actions){
        this.dropperActions = actions;
        this.time = 1500;
    }

    public DropperHop(DropperActions actions, int time){
        this.dropperActions = actions;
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
    public DropperActions getDropperActions(){
        return this.dropperActions;
    }
}
