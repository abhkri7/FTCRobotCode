package org.firstinspires.ftc.teamcode.opmodes;

import static org.firstinspires.ftc.teamcode.backend.Alliance.RED;
import static org.firstinspires.ftc.teamcode.backend.RobotCommons.controllerDrive;
import static org.firstinspires.ftc.teamcode.backend.RobotCommons.opModeInitialize;
import static org.firstinspires.ftc.teamcode.backend.RobotCommons.tickPedro;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.backend.BIOBUZZPoints;
import org.firstinspires.ftc.teamcode.backend.ClassTemplates.RobotOpMode;
import org.firstinspires.ftc.teamcode.bots.Bots.BabyBot;

@TeleOp
public class TeleopPathingTest extends RobotOpMode {
    @Override
    public void runOpMode(){
        opModeInitialize(this, BabyBot.class, RED, BIOBUZZPoints.HC);

        // Wait for Activation
        while (opModeIsActive()) {
            controllerDrive();
            tickPedro(this, true);
        }
    }
}
