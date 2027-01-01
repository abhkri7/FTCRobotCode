package org.firstinspires.ftc.teamcode.backend.components.output;

import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.backend.commons.BaseServoGroup;
import org.firstinspires.ftc.teamcode.backend.commons.FTCMath;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;

public class TurretGroup extends BaseServoGroup {
    double[] degreeOffsets;
    Pose[] positionsAimingFrom;
    public TurretGroup(Templates.RobotOpMode<? extends Templates.RobotBase> opMode, String... servoNames){
        super(servoNames);
    }
    public void definePositions(Pose... relativePositions){
        positionsAimingFrom = relativePositions;
    }
    public void defineOffsets(double... offsets){
        degreeOffsets = offsets;
    }
    public void aim(double relativeX, double relativeY, byte offsetID) {
        double angleRad = FTCMath.findAngle2D(positionsAimingFrom[offsetID].x(),
                positionsAimingFrom[offsetID].y(),
                relativeX,
                relativeY);
        positionServos(Math.toDegrees(angleRad) + degreeOffsets[offsetID]);
    }
}
