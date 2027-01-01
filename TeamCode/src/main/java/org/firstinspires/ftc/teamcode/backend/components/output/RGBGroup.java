package org.firstinspires.ftc.teamcode.backend.components.output;

import static com.pedropathing.ivy.behaviors.BlockedBehavior.QUEUE;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.backend.commons.BaseServoGroup;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;

import java.util.Arrays;

public class RGBGroup extends BaseServoGroup {
    public RGBGroup(Templates.RobotOpMode<? extends Templates.RobotBase> opMode, String... indicatorNames){
        super(indicatorNames);
        degreeSpans = new double[indicatorNames.length];
        Arrays.fill(degreeSpans, 360);
    }
    public Command setColor(byte idx, double value){
        return Command.build()
                .setExecute(() -> positionServo(idx, value))
                .requiring(this)
                .setBlockedBehavior(QUEUE);
    }
}
