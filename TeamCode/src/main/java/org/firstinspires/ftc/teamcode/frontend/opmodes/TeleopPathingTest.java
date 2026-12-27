package org.firstinspires.ftc.teamcode.frontend.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import static org.firstinspires.ftc.teamcode.backend.game.Alliance.RED;

import org.firstinspires.ftc.teamcode.backend.wrappers.Operation;
import org.firstinspires.ftc.teamcode.backend.wrappers.Operation.*;
import org.firstinspires.ftc.teamcode.backend.wrappers.UserGamepad;
import org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;
import org.firstinspires.ftc.teamcode.frontend.bots.BabyBot;

@TeleOp
public class TeleopPathingTest extends RobotOpMode<BabyBot> {
    public void setControllerBindings(UserGamepad gamepad) {
        if (gamepad.id == 1) {
            gamepad.defineConnection(gamepad.A, new Operation(bot.aim(bot.turret, bot.shooter), OpRunner.IVY_COMMAND));
            gamepad.defineConnection(gamepad.X, new Operation(bot.aim(bot.turret, bot.shooter), OpRunner.IVY_COMMAND));
            gamepad.defineConnection(gamepad.Y, new Operation(bot.runIntake(500), OpRunner.IVY_COMMAND));
        } else if (gamepad.id == 2){
            // etc for second controller
        }

    }

    public void executeTeleOp(){
        initializeContext(BabyBot::new, RED, BIOBUZZPoints.HC, true);
        while (opModeIsActive()) {
            bot.tick(this);
        }
    }
}
