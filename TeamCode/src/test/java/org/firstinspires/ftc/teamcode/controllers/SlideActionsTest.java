package org.firstinspires.ftc.teamcode.controllers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SlideActionsTest {

    @Test
    public void testGoTo0(){
        SlideActions slideActions = SlideActions.GOTO_0;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 0);
        assertFalse(slideActions.isDrop());
    }

    @Test
    public void testGoTo1(){
        SlideActions slideActions = SlideActions.GOTO_1;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 1);
        assertFalse(slideActions.isDrop());
    }

    @Test
    public void testGoTo2(){
        SlideActions slideActions = SlideActions.GOTO_2;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 2);
        assertFalse(slideActions.isDrop());
    }

    @Test
    public void testGoTo3(){
        SlideActions slideActions = SlideActions.GOTO_3;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 3);
        assertFalse(slideActions.isDrop());
    }

    @Test
    public void testDrop(){
        SlideActions slideActions = SlideActions.DROP;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 0);
        assertTrue(slideActions.isDrop());
    }

    @Test
    public void testMoveUp(){
        SlideActions slideActions = SlideActions.MOVE_UP;

        assertEquals(slideActions.getFineDirection(), 1);
        assertEquals(slideActions.getLevel(), 0);
        assertFalse(slideActions.isDrop());
    }

    @Test
    public void testMoveDown(){
        SlideActions slideActions = SlideActions.MOVE_DOWN;

        assertEquals(slideActions.getFineDirection(), -1);
        assertEquals(slideActions.getLevel(), 0);
        assertFalse(slideActions.isDrop());
    }

    @Test
    public void testNone(){
        SlideActions slideActions = SlideActions.NONE;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 0);
        assertFalse(slideActions.isDrop());
    }

}
