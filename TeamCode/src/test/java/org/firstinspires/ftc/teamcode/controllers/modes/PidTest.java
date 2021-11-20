package org.firstinspires.ftc.teamcode.controllers.modes;

import org.firstinspires.ftc.teamcode.utils.Pid;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PidTest {

    @Test
    public void testPidNoError(){
        Pid pid = new Pid(1,0,0);
        pid.resetPid();
        double angle = pid.computeDriveAngle(0);

        System.out.println(angle);
        assertEquals(angle, 0);



    }
    @Test
    public void testPid10Error(){
        Pid pid = new Pid(.1,0,0.1);
        pid.resetPid();
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        double angle = pid.computeDriveAngle(10);

        System.out.println(angle);



    }

}
