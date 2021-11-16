package org.firstinspires.ftc.teamcode.controllers;

/**
 * Enumeration for the possible actions of the slide!!
 */

public enum SlideActions {

    /**
     * Do nothing
     */
    NONE(0,0,false),
    /**
     * Move slide to level 0
     */
    GOTO_0(0,0,false),

    /**
     * Move slide to level 1
     */
    GOTO_1(1,0,false),

    /**
     * Move slide to level 1
     */
    GOTO_2(2,0,false),

    /**
     * Move slide to level 1
     */
    GOTO_3(3,0,false),

    /**
     * Raise slide
     */
    MOVE_UP(0,1,false),

    /**
     * Lower slide
     */
    MOVE_DOWN(0,-1,false),

    /**
     * Drop block
     */
    DROP(0,0, true);

    private int level;
    private int fineDirection;
    private boolean drop;

    /**
     *
     * @param level the level the slide should go to
     * @param fineDirection if the slide should move up or down in small amounts
     * @param drop if the slide should drop the block
     */
    SlideActions(int level, int fineDirection, boolean drop){

        this.drop = drop;
        this.fineDirection = fineDirection;
        this.level = level;
    }

    /**
     * Returns the direction the slide should go. 1 or -1, 0 if not called.
     * @return The direction the slide should go
     */
    public int getFineDirection() {
        return fineDirection;
    }

    /**
     * Returns the target level for the slide.
     * @return The level the slide should go to. 0-4, with 0 being ground
     */
    public int getLevel() {
        return level;
    }

    /**
     * Returns if the slide should drop the block or not.
     * @return True for drop, False for no drop
     */
    public boolean isDrop() {
        return drop;
    }
}
