package org.firstinspires.ftc.teamcode.manipulators.servoActions;

/**
 * Interface for a servo action
 * will be able to split a servo movement into equal parts and execute it over time
 */
public interface IServoAction {
    /**
     * updates the values of the servo
     */
    void update();

    /**
     * Returns whether the servo has reached its final position
     * @return if the servo has finished going to its position
     */
    boolean isFinished();

    /**
     * Allows the servo to initialize its values before doing any update calculations
     */
    void start();
}
