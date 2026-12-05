package org.firstinspires.ftc.teamcode.opmodes;

import static org.firstinspires.ftc.teamcode.backend.info.Alliance.RED;
import static org.firstinspires.ftc.teamcode.backend.templates.RobotCommons.controllerDrive;
import static org.firstinspires.ftc.teamcode.backend.templates.RobotCommons.opModeInitialize;
import static org.firstinspires.ftc.teamcode.backend.templates.RobotCommons.tickPedro;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.backend.info.BIOBUZZPoints;
import org.firstinspires.ftc.teamcode.backend.templates.ClassTemplates.RobotOpMode;
import org.firstinspires.ftc.teamcode.bots.Bots.BabyBot;
import org.firstinspires.ftc.teamcode.backend.templates.RobotCommons.BadRobotException;

@TeleOp
public class TeleopPathingTest extends RobotOpMode {
    @Override
    public void runOpMode(){
        try {
            opModeInitialize(this, BabyBot.class, RED, BIOBUZZPoints.HC);
        } catch (Exception e) {
            throw new BadRobotException(e);
        }

        // Wait for Activation
        while (opModeIsActive()) {
            controllerDrive();
            tickPedro(this, true);
        }
    }
}
