package org.firstinspires.ftc.teamcode.inputs;

import org.firstinspires.ftc.teamcode.inputs.IInput;
import org.firstinspires.ftc.teamcode.inputs.State;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

public class StateUpdater {
    IInput[] inputs;
    State state;

    public StateUpdater(IInput[] inputs, State state){
        this.inputs = inputs;
        this.state = state;

        for (IInput input: this.inputs){
            input.init(this.state);
        }
    }

    public void update(){

        for (IInput input: this.inputs){
            input.updateState(this.state);
        }

        HardwareManager.getInstance().getTelemetry().addData("X: ", state.getValue("RobotX"));
        HardwareManager.getInstance().getTelemetry().addData("Y: ", state.getValue("RobotY"));
        HardwareManager.getInstance().getTelemetry().addData("H: ", state.getValue("RobotHeading"));
        HardwareManager.getInstance().getTelemetry().addData("Delta Right", state.getValue("delta_right_ticks"));
    }
}