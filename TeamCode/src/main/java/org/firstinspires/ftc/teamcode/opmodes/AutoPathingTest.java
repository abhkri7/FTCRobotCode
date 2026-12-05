package org.firstinspires.ftc.teamcode.opmodes;
import com.pedropathing.ivy.Command;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class AutoPathingTest extends LinearOpMode {
    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                //follow(follower, generateCompoundPath(BIOBUZZPoints.EC, BIOBUZZPoints.HC, BIOBUZZPoints.EF_FRONT))
        );
    }
    @Override
    public void runOpMode() {
        //opModeInitialize(this, BIOBUZZPoints.EC, RED_ALLIANCE);
        schedule(autoRoutine());
        while (opModeIsActive()) {
            //monitorPedroPaths();
            //tickPedro();
            telemetry.update();
        }
    }
}
