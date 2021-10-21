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
    public void testZero(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 0;
        this.mockGamepad.left_stick_y = 0;
        controller.update();
        assertEquals(controller.getDriveDirection(), 0);
        assertEquals(controller.getDrivePower(), 0);
    }

    @Test()
    public void testForward(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 0;
        this.mockGamepad.left_stick_y = 1;
        controller.update();
        assertEquals( (float) controller.getDriveDirection(), 0);
        assertEquals(controller.getDrivePower(), 1);
    }

    @Test()
    public void testRight(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 1;
        this.mockGamepad.left_stick_y = 0;
        controller.update();
        assertEquals( (float) controller.getDriveDirection(), (float) Math.PI/2);
        assertEquals(controller.getDrivePower(), 1);
    }
    @Test()
    public void testLeft(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = -1;
        this.mockGamepad.left_stick_y = 0;
        controller.update();
        assertEquals(round(controller.getDriveDirection()), round(Math.PI*3/2));
        assertEquals(controller.getDrivePower(), 1);
    }
    @Test()
    public void testBack(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 0;
        this.mockGamepad.left_stick_y = -1;
        controller.update();
        assertEquals(round(controller.getDriveDirection()),0);
        assertEquals(controller.getDrivePower(), 1);
    }

    @Test()
    public void testRightDiagonal(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = 1;
        this.mockGamepad.left_stick_y = 1;
        controller.update();

        assertEquals( (float) controller.getDriveDirection(), (float) Math.PI/4);
        assertEquals(round(controller.getDrivePower()), round(Math.sqrt(2)));
    }
    @Test()
    public void testPower(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = -1;
        this.mockGamepad.left_stick_y = 1;
        controller.update();

        assertEquals( round(controller.getDrivePower()), round(Math.sqrt(2)));

    }
    @Test()
    public void testDownLeftDiagonal(){
        DefaultController controller = this.initController();
        this.mockGamepad.left_stick_x = -1;
        this.mockGamepad.left_stick_y = -1;
        controller.update();

        assertEquals( round(controller.getDriveDirection()), round(Math.PI + Math.PI/4));
        assertEquals(round(controller.getDrivePower()), round(Math.sqrt(2)));
    }

}
