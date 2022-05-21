package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

public class BackEncoderInput implements IInput {
    private double lastPos;
    private double actualPos;
    private DcMotor encoder;

    public BackEncoderInput(){
        encoder = HardwareManager.getInstance().getBackEncoder();
        lastPos=0;
        actualPos=0;
    }

    @Override
    public void init(State state) {
        state.setValue("delta_back_ticks",0);
    }

    @Override
    public void updateState(State state) {
        lastPos = actualPos;
        actualPos = encoder.getCurrentPosition();
        state.setValue("delta_back_ticks",actualPos - lastPos);

    }
}
