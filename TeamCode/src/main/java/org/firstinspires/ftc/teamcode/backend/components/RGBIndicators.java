package org.firstinspires.ftc.teamcode.backend.components;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.backend.commons.Templates;

import java.util.Arrays;

public class RGBIndicators extends BaseServoGroup{
    public RGBIndicators(Templates.RobotOpMode opMode, String... indicatorNames){
        super(opMode, indicatorNames);
        degreeSpans = new double[indicatorNames.length];
        Arrays.fill(degreeSpans, 360);
    }
    public Command setColor(byte idx, double value){
        return Command.build()
                .setExecute(() -> positionServo(idx, value))
                .requiring(this);
    }
}
