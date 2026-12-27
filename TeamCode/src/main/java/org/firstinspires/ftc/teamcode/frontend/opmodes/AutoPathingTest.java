package org.firstinspires.ftc.teamcode.frontend.opmodes;
import com.pedropathing.ivy.Command;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;
import org.firstinspires.ftc.teamcode.backend.wrappers.UserGamepad;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class AutoPathingTest extends RobotOpMode {
    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                //follow(follower, generateCompoundPath(BIOBUZZPoints.EC, BIOBUZZPoints.HC, BIOBUZZPoints.EF_FRONT))
        );
    }
    public void executeTeleOp() {
        //opModeInitialize(this, BIOBUZZPoints.EC, RED_ALLIANCE);
        schedule(autoRoutine());
        while (opModeIsActive()) {
            //monitorPedroPaths();
            //tickPedro();
            autoRoutine();
            telemetry.update();
        }
    }

    @Override
    public void setControllerBindings(UserGamepad gamepad) {

    }
}
