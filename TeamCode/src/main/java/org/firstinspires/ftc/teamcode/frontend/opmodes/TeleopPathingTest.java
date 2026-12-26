package org.firstinspires.ftc.teamcode.frontend.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import static org.firstinspires.ftc.teamcode.backend.game.Alliance.RED;

import org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;
import org.firstinspires.ftc.teamcode.frontend.bots.BabyBot;

@TeleOp
public class TeleopPathingTest extends RobotOpMode {
    public void executeTeleOp(){
        initializeContext(BabyBot.class, RED, BIOBUZZPoints.HC, true);
        while (opModeIsActive()) {
            bot.tick(this);
        }
    }
}
