package org.firstinspires.ftc.teamcode.backend.components.input;

import static org.firstinspires.ftc.teamcode.backend.commons.Subsystem.SystemState.ACTIVATED;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.backend.commons.Subsystem;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;

public class CustomAprilTracker extends Subsystem {
    private final Limelight3A limelight;
    private LLResult data;
    private int allianceOffset = 0, currentQuadrant = 0;

    public CustomAprilTracker(Templates.RobotOpMode<? extends Templates.RobotBase> opMode, String name){
        limelight = opMode.hardwareMap.get(Limelight3A.class, name);
    }
    public void initialize(Templates.RobotOpMode<? extends Templates.RobotBase> opMode) {
        allianceOffset = opMode.robotAlliance.ordinal() * 4;

        limelight.pipelineSwitch(allianceOffset);
        limelight.start();

        this.state = ACTIVATED;
    }

    public void setQuadrant(byte quadrant){
        if (currentQuadrant != (currentQuadrant = quadrant)) {
            limelight.pipelineSwitch(allianceOffset + quadrant);
        }
    }

    public Pose3D getRobotPosition() {
        data = limelight.getLatestResult();
        return data != null && data.isValid()? limelight.getLatestResult().getBotpose(): null;
    }

    public SystemState getStatus() {
        return state;
    }
}
