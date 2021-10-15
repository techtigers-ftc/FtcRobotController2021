package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.controllers.DefaultController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.floatThat;
import static org.mockito.Mockito.mock;

public class ControllerTest {

    private Gamepad mockGamepad;

    private DefaultController initController(){
        mockGamepad = mock(Gamepad.class);
        DefaultController controller = new DefaultController(mockGamepad);
        return controller;
    }

    private float round(double num){
        return Math.round(num*100)/100f;
    }

    @Test()
    public void testCero(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 0;
        this.mockGamepad.left_stick_y = 0;

        assertEquals(controller.computeDirection(), 0);
        assertEquals(controller.computePower(), 0);
    }

    @Test()
    public void testForward(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 0;
        this.mockGamepad.left_stick_y = 1;

        assertEquals( (float) controller.computeDirection(), 0);
//        assertEquals(controller.computePower(), 0);
    }

    @Test()
    public void testRight(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 1;
        this.mockGamepad.left_stick_y = 0;

        assertEquals( (float) controller.computeDirection(), (float) Math.PI/2);
//        assertEquals(controller.computePower(), 0);
    }
    @Test()
    public void testLeft(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = -1;
        this.mockGamepad.left_stick_y = 0;

        assertEquals(round(controller.computeDirection()), round(-1*(Math.PI/2)));
//        assertEquals(controller.computePower(), 0);
    }
    @Test()
    public void testBack(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 0;
        this.mockGamepad.left_stick_y = -1;

        assertEquals(round(controller.computeDirection()),0);
//        assertEquals(controller.computePower(), 0);
    }

    @Test()
    public void testRightDiagonal(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 1;
        this.mockGamepad.left_stick_y = 1;

        assertEquals( (float) controller.computeDirection(), (float) Math.PI/4);
//        assertEquals(controller.computePower(), 0);
    }
    @Test()
    public void testPower(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = -1;
        this.mockGamepad.left_stick_y = 1;

        assertEquals( round(controller.computePower()), round(Math.sqrt(2)));
//        assertEquals(controller.computePower(), 0);
    }

}
