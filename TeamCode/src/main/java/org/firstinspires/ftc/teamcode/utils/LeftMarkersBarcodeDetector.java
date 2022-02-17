package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.tfod.Recognition;

import java.util.List;

public class LeftMarkersBarcodeDetector extends BarcodeDetector{

    public LeftMarkersBarcodeDetector(WebcamName webcamName, HardwareMap hardwareMap){
        super(webcamName, hardwareMap);
    }

    protected int calculateLevel(boolean aDetected, boolean bDetected) {
        if (aDetected){
            if (bDetected){
                return 3;
            }
            else {
                return 2;
            }
        }
        else {
            return 1;
        }
    }
}
