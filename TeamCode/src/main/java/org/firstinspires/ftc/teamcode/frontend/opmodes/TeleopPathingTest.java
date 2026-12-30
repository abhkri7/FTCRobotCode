package org.firstinspires.ftc.teamcode.frontend.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import static org.firstinspires.ftc.teamcode.backend.game.Alliance.RED;
import static org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints.*;

import org.firstinspires.ftc.teamcode.backend.wrappers.Gamepad;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;
import org.firstinspires.ftc.teamcode.frontend.bots.BabyBot;

@TeleOp
public class TeleopPathingTest extends RobotOpMode<BabyBot> {
    public void setControllerBindings(Gamepad gamepad) {
        if (gamepad.id == 1) {
            gamepad.defineConnection(gamepad.A, bot.aim(bot.turret, bot.shooter));
            gamepad.defineConnection(gamepad.X, bot.aim(bot.turret, bot.shooter));
            gamepad.defineConnection(gamepad.Y, bot.runIntake(500));
            gamepad.defineConnection(gamepad.TOUCHPAD_FINGER_1_X, val -> val > 5, bot.runIntake(500));
        } else if (gamepad.id == 2){
            // etc for second controller
        }

    }

    public void executeTeleOp(){

        // Initialize OpMode and Bot
        this.defineContext(BabyBot::new, RED);
        bot.initialize(this, HC, true);

        while (opModeIsActive()) {
            bot.tick(this);
        }
    }
}
