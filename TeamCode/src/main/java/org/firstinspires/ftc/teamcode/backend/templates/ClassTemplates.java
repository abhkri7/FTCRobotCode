package org.firstinspires.ftc.teamcode.backend.templates;

import java.util.ArrayDeque;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

public class ClassTemplates {
    static public abstract class RobotOpMode extends LinearOpMode {
        public RobotInfo bot;
    }
    static public class RobotInfo { // Measurements (in inches) for use in Pedro's poses
        // The Drivetrain center is not equivalent to the Body's center in most robots
        public double bodyWidth, bodyLength;
        public double driveCenterOffsetLeft,
                driveCenterOffsetRight,
                driveCenterOffsetBack,
                driveCenterOffsetFront;

        ArrayDeque<String> ongoingCommands;
        public RobotInfo(double bW, double bL, double dCOL, double dCOR, double dCOB, double dCOF) {
            bodyWidth = bW;
            bodyLength = bL;
            driveCenterOffsetLeft = dCOL;
            driveCenterOffsetRight = dCOR;
            driveCenterOffsetBack = dCOB;
            driveCenterOffsetFront = dCOF;
        }
    }
}