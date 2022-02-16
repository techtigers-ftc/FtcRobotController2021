package org.firstinspires.ftc.teamcode.controllers;

/**
 * Enumeration for the possible actions of the dropper!!
 */

public enum DropperActions {

    /**
     * Do nothing
     */
    NONE,

    /**
     * Go to level 1
     */
    GOTO_1,

    /**
     * Go to level 2
     */
    GOTO_2,

    /**
     * Go to level 3
     */
    GOTO_3,


    /**
     * Move dropper to level that we can drop on the shared shipping hub
     */
    GOTO_SHARED_LEVEL,

    /**
     * Go to Custom shipping element level
     */
    GOTO_SHIPPING,

    /**
     * Go to level 3
     */
    DROP,

    /**
     * Move slide to receive
     */
    RECEIVE,
}
