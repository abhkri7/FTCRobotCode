package org.firstinspires.ftc.teamcode.frontend.opmodes;

import static com.pedropathing.ivy.groups.Groups.sequential;
import static org.firstinspires.ftc.teamcode.backend.game.Alliance.RED;
import static org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints.EC;
import static org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints.EF_FRONT;
import static org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints.HC;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;
import org.firstinspires.ftc.teamcode.backend.wrappers.Gamepad;
import org.firstinspires.ftc.teamcode.backend.wrappers.Routes;
import org.firstinspires.ftc.teamcode.backend.wrappers.Routes.Route;
import org.firstinspires.ftc.teamcode.frontend.bots.BabyBot;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class AutoPathingTest extends RobotOpMode<BabyBot> {
    // Autonomous routine
    public Command autoRoutine() {
        Route first = Routes.form(HC, EC, EF_FRONT).tangent();
        return sequential(
                first.put(0.21, bot.runIntake(500)).cmd(4.0)
        );
    }
    public void executeAutonomous() {
        // Initialize OpMode and Bot
        this.defineContext(BabyBot::new, RED);
        bot.prepareAutonPath(this::autoRoutine);
        bot.initialize(this, HC, true);

        while (opModeIsActive()) {
            bot.tick(this);
        }
    }

    @Override
    public void setControllerBindings(Gamepad gamepad) {

    }
}
