package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 *
 */
public class ServoAction implements IServoAction {
    private Servo servo;
    private double servoPosLink;
    private double currentServoPos;
    private double duration;
    private ElapsedTime time;
    private double currentLink;

    private final double INTERVAL = 100;

    public ServoAction(Servo servo, double expectedServoPos, double duration){
        this.servo = servo;
        this.duration = duration;
        this.time = new ElapsedTime();
        this.currentLink = 1;

        this.servoPosLink = expectedServoPos / (duration/INTERVAL);
        this.currentServoPos = this.servoPosLink;
    }

    public ServoAction(double duration){
        this(null, 0, duration);
    }

    @Override
    public void update(){
        if (this.time.milliseconds() >= (INTERVAL * this.currentLink)){
            this.currentLink++;
        }

        if (this.servo != null){
            this.servo.setPosition(this.currentLink*this.servoPosLink);
        }
    }

    @Override
    public boolean isFinished(){
        if (this.time.milliseconds() >= duration){
            return true;
        }
        return false;
    }
}
