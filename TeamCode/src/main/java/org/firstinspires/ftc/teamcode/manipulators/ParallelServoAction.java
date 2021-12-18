package org.firstinspires.ftc.teamcode.manipulators;

/**
 * Allows multiple servo actions to be performed at once
 */
class ParallelServoAction implements IServoAction {
    private IServoAction[] actions;

    /**
     * Initializes all of the values
     * @param actions array of actions
     */
    public ParallelServoAction(IServoAction[] actions) {

        if (actions == null){
            throw new IllegalArgumentException("Invalid actions (arg #1)");
        }

        for (IServoAction action:actions) {
            if (action == null){
                throw new IllegalArgumentException("Invalid");
            }
        }
        this.actions = actions;
    }

    /**
     * updates all of the values along with the position of the servo
     */
    public void update(){

        for (IServoAction action: this.actions) {
            action.update();
        }
    }

    /**
     * returns if the servo has reached its final position
     * @return
     */
    public boolean isFinished() {
        boolean result = true;
        for (IServoAction action: this.actions) {
            result = result && action.isFinished();
        }

        return result;
    }

}
