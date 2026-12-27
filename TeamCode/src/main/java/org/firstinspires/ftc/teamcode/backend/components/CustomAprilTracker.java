package org.firstinspires.ftc.teamcode.backend.components;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.teamcode.backend.commons.Subsystem;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;

public class CustomAprilTracker extends Subsystem {
    private Limelight3A limelight;
    private LLResult data;

    public void initialize(Templates.RobotOpMode opMode) {
        limelight.pipelineSwitch(0);
        limelight.start();
    }

    public LLResult getData() {
        data = limelight.getLatestResult();
        return data;
    }

    public void setAlgorithm(byte id){
         limelight.pipelineSwitch(id);
    }
    public SystemState getStatus() {
        return null;
    }
}
