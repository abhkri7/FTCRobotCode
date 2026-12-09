package org.firstinspires.ftc.teamcode.opmodes;

import static org.firstinspires.ftc.teamcode.backend.info.Alliance.RED;
import static org.firstinspires.ftc.teamcode.backend.templates.RobotCommons.opModeInitialize;
import static org.firstinspires.ftc.teamcode.backend.templates.RobotCommons.robot;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.backend.info.BIOBUZZPoints;
import org.firstinspires.ftc.teamcode.backend.templates.ClassTemplates.RobotOpMode;
import org.firstinspires.ftc.teamcode.backend.templates.RobotCommons;
import org.firstinspires.ftc.teamcode.bots.Bots.BabyBot;
import org.firstinspires.ftc.teamcode.backend.templates.RobotCommons.BadRobotException;

@TeleOp
public class TeleopPathingTest extends RobotOpMode {
    @Override
    public void runOpMode(){
        opModeInitialize(this, BabyBot.class, RED, BIOBUZZPoints.HC);

        robot.logging = true;

        while (opModeIsActive()) {
            robot.drive();
            robot.tick(this);
        }
    }
}
