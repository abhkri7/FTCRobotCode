package org.firstinspires.ftc.teamcode.bots;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.backend.templates.ClassTemplates;

public class Bots {
    public static class BabyBot extends ClassTemplates.RobotInfo {
        DcMotorEx motorIntake;
        public BabyBot(HardwareMap hardwareMap) {
            super(5,5, 5, 5, 5, 5);
            motorIntake = hardwareMap.get(DcMotorEx.class, "intake");
            motorIntake.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
            motorIntake.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
            motorIntake.setVelocityPIDFCoefficients(1, 0, 0, 0);
            motorIntake.setDirection(DcMotorEx.Direction.REVERSE);
            motorIntake.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        }
    }
}

