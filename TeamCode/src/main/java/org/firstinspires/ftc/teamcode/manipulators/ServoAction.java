package org.firstinspires.ftc.teamcode.manipulators;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * allows a servo to reach a final position in a set ammout of time
 */
public class ServoAction implements IServoAction {
    private Servo servo;
    private double linkSize;
    private double currentServoPos;
    private int duration;
    private ElapsedTime time;
    private double currentLink;

    private final double INTERVAL = 100;

    /**
     * Initializes all values as well as throws exeptions for invalid inputs
     * @param servo Servo object
     * @param expectedServoPos servo final position
     * @param duration time for the servo to move over
     */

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
    /**
     * Updates the values and position of the servo
     */
    public void update() {
        if (this.time.milliseconds() >= (INTERVAL * this.currentLink)) {
            this.currentLink++;
        }
        this.servo.setPosition(this.currentLink * this.linkSize);
    }


    @Override
    /**
     * returns if the servo has reached its final position
     */
    public boolean isFinished() {
        return this.time.milliseconds() >= this.duration;
    }
}
