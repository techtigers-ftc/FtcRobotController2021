package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.tfod.Recognition;
import org.firstinspires.ftc.teamcode.utils.TensorFlowObjectDetector;

import java.util.List;

public class BarcodeDetector{

    int level;
    WebcamName webcamName;
    HardwareMap hardwareMap;
    TensorFlowObjectDetector tfod;
    final int COUNT = 20;
    final double THRESHHOLD = .4;

    public BarcodeDetector(WebcamName webcamName, HardwareMap hardwareMap){
        this.level = -1;
        this.hardwareMap = hardwareMap;
        this.webcamName = webcamName;
        this.tfod = new TensorFlowObjectDetector(webcamName, hardwareMap);
    }

    public void scanBarcode() throws InterruptedException {
        int aCount = 0;
        int bCount = 0;

        for (int i = 0; i < COUNT ; i++) {
            int[] result = scan(tfod);
            aCount = aCount + result[0];
            bCount = bCount + result[1];
            Thread.sleep(100);
        }

        double aPct = aCount/COUNT;
        double bPct = bCount/COUNT;

        this.level = this.calculateLevel(aPct>THRESHHOLD, bPct>THRESHHOLD);
    }

    protected int calculateLevel(boolean aDetected, boolean bDetected) {
        if (aDetected){
            if(bDetected){
                return 1;
            }
            else {
                return 3;
            }
        }
        else {
            return 2;
        }
    }

    private int[] scan(TensorFlowObjectDetector tfod){
        int[] results = new int[]{0,0};

        List<Recognition> recogs = tfod.update();
        if (recogs.size() > 2) {
            recogs.remove(2);
        }

        if (recogs != null) {
            for (Recognition recog : recogs) {
                if (recog.getLeft() < 200 && recog.getLabel() == "Marker"){
                    results[0] = results[0] +1;

                }
                if (recog.getLeft() > 200 && recog.getLabel() == "Marker"){ //  && recog.getLabel() == "Marker"
                    results[1] = results[1]+ 1;

                }
            }
        }
        return results;
    }

    public int getLevel(){
        return this.level;
    }
}
