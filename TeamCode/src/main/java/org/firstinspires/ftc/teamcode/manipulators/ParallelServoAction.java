package org.firstinspires.ftc.teamcode.manipulators;

class ParallelServoAction implements IServoAction {
    private IServoAction[] actions;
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

    public void update(){

        for (IServoAction action: this.actions) {
            action.update();
        }
    }

    public boolean isFinished() {
        boolean result = true;
        for (IServoAction action: this.actions) {
            result = result && action.isFinished();
        }

        return result;
    }

}
