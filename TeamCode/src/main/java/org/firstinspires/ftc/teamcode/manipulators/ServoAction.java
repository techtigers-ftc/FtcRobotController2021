package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 *
 */
public class ServoAction implements IServoAction {
    private Servo servo;
    private double linkSize;
    private double currentServoPos;
    private int duration;
    private ElapsedTime time;
    private double currentLink;

    private final double INTERVAL = 100;

    public ServoAction(Servo servo, double expectedServoPos, double duration) {

        if (servo == null) {
            throw new IllegalArgumentException("Invalid servo (arg #1)");
        }
        if (duration < 0) {
            throw new IllegalArgumentException("Invalid duration (arg #3)");
        }
        if (expectedServoPos > 1 || expectedServoPos < 0) {
            throw new IllegalArgumentException("Invalid position (arg #2)");
        }

        this.servo = servo;
        this.duration = (int) (INTERVAL * (int) (duration / INTERVAL));

        this.time = new ElapsedTime();
        this.currentLink = 1;

        this.linkSize = expectedServoPos / (this.duration / INTERVAL);
        this.currentServoPos = this.linkSize;
    }

    @Override
    public void update() {
        System.out.println("Servo action update called");
        if (this.time.milliseconds() >= (INTERVAL * this.currentLink)) {
            this.currentLink++;
        }
        this.servo.setPosition(this.currentLink * this.linkSize);
        System.out.println("Current Link: " + currentLink + " | " + "Linksize: " + linkSize + " | "+ "Product: " + currentLink*linkSize);
    }


    @Override
    public boolean isFinished() {
        return this.time.milliseconds() >= this.duration;
    }
}
