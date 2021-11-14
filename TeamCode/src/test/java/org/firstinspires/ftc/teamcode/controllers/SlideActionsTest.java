package org.firstinspires.ftc.teamcode.controllers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SlideActionsTest {

    @Test
    public void testGoTo0(){
        SlideActions slideActions = SlideActions.GOTO_0;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 0);
        assertEquals(slideActions.isDrop(), false);
    }

    @Test
    public void testGoTo1(){
        SlideActions slideActions = SlideActions.GOTO_1;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 1);
        assertEquals(slideActions.isDrop(), false);
    }

    @Test
    public void testGoTo2(){
        SlideActions slideActions = SlideActions.GOTO_2;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 2);
        assertEquals(slideActions.isDrop(), false);
    }

    @Test
    public void testGoTo3(){
        SlideActions slideActions = SlideActions.GOTO_3;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 3);
        assertEquals(slideActions.isDrop(), false);
    }

    @Test
    public void testDrop(){
        SlideActions slideActions = SlideActions.DROP;

        assertEquals(slideActions.getFineDirection(), 0);
        assertEquals(slideActions.getLevel(), 0);
        assertEquals(slideActions.isDrop(), true);
    }

    @Test
    public void testMoveUp(){
        SlideActions slideActions = SlideActions.MOVE_UP;

        assertEquals(slideActions.getFineDirection(), 1);
        assertEquals(slideActions.getLevel(), 0);
        assertEquals(slideActions.isDrop(), false);
    }

    @Test
    public void testMoveDown(){
        SlideActions slideActions = SlideActions.MOVE_DOWN;

        assertEquals(slideActions.getFineDirection(), -1);
        assertEquals(slideActions.getLevel(), 0);
        assertEquals(slideActions.isDrop(), false);
    }

}
