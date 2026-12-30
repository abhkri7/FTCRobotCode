package org.firstinspires.ftc.teamcode.frontend.opmodes;
import com.pedropathing.ivy.Command;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;


import static org.firstinspires.ftc.teamcode.backend.game.Alliance.RED;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;
import static org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints.*;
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
