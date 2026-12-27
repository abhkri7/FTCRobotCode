package org.firstinspires.ftc.teamcode.backend.components;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.backend.commons.Templates;

public class TurretGroup extends BaseServoGroup {
    double[] degreeOffsets;
    public TurretGroup(Templates.RobotOpMode opMode, String... servoNames){
        super(opMode, servoNames);
    }
    public void defineOffsets(double... offsets){
        degreeOffsets = offsets;
    }
    public Command aimAngle(double angle, byte offsetID){
        return Command.build()
                      .setExecute(() -> positionServos(angle + degreeOffsets[offsetID]))
                      .requiring(this);
    }
}
