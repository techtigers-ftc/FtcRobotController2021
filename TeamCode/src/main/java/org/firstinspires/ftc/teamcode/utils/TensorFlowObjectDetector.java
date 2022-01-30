package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.ClassFactory;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.VuforiaLocalizer;
import org.firstinspires.ftc.robotcore.external.tfod.Recognition;
import org.firstinspires.ftc.robotcore.external.tfod.TFObjectDetector;

import java.util.List;


public class TensorFlowObjectDetector {
    private static final String VUFORIA_KEY =
            "AS0as6v/////AAABmcQ2o+69u0yGsilP3ShU2NAN3NggpM20Xk1DblpSrFO7Te/1gwdqk3J83LMZSn5iGCqrBXiCUpoIVoBoyZ+1e6z7q4CyJI3bSSMiF/3SnRsiw1aob7uLATsJeADRyvDFq4H+TxD1ARIIYcpoZDcP4B+o3Z3lbRebOehl5ajflzlxMKhXDN58Qy7zPd1rjhR08bJ0T3IWR68/uwXx8sNo8NEbRjJ3ZfjCLe+UCOUr4b8JZPKfLj0yYwB/H/HyyT9feCvnlWHl/fX7I0Gr17RcbqeXnwqs9xf6zhbs2BflUsPFA9rdRvrW9rcmepVWmoo4fbQTHR3T2k0Ei45ju8Tay29+oLjm7Fzpzkh1kAtNWkdf";
    private VuforiaLocalizer vuforia;
    private TFObjectDetector tfod;
    private static final String TFOD_MODEL_ASSET = "FreightFrenzy_BCDM.tflite";
    private static final String[] LABELS = {
            "Ball",
            "Cube",
            "Duck",
            "Marker"
    };


    public TensorFlowObjectDetector(WebcamName webcamName, HardwareMap hardwareMap){
        initVuforia(webcamName);
        initTfod(hardwareMap);

        if (tfod != null) {
            tfod.activate();
            tfod.setZoom(1, 16.0/9.0);
        }



    }

    private void initVuforia(WebcamName webcamName) {
        VuforiaLocalizer.Parameters parameters = new VuforiaLocalizer.Parameters();

        parameters.vuforiaLicenseKey = VUFORIA_KEY;
        parameters.cameraName = webcamName;
        vuforia = ClassFactory.getInstance().createVuforia(parameters);
    }

    private void initTfod(HardwareMap hardwareMap) {
        int tfodMonitorViewId = hardwareMap.appContext.getResources().getIdentifier(
                "tfodMonitorViewId", "id", hardwareMap.appContext.getPackageName());
        TFObjectDetector.Parameters tfodParameters = new TFObjectDetector.Parameters(tfodMonitorViewId);
        tfodParameters.minResultConfidence = 0.7f;
        tfodParameters.isModelTensorFlow2 = true;
        tfodParameters.inputSize = 320;
        tfod = ClassFactory.getInstance().createTFObjectDetector(tfodParameters, vuforia);
        tfod.loadModelFromAsset(TFOD_MODEL_ASSET, LABELS);
    }

    public List<Recognition> update() {
        List<Recognition> updatedRecognitions = null;
        if (tfod != null) {
            updatedRecognitions = tfod.getUpdatedRecognitions();
        }

        return updatedRecognitions;
    }

}
