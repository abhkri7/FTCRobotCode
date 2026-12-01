package org.firstinspires.ftc.teamcode.opmodes;
import com.pedropathing.ivy.Command;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
//import static org.firstinspires.ftc.teamcode.backend.Alliance.RED_ALLIANCE;
import static org.firstinspires.ftc.teamcode.backend.RobotCommons.follower;
//import static org.firstinspires.ftc.teamcode.backend.RobotCommons.generateCompoundPath;
//import static org.firstinspires.ftc.teamcode.backend.RobotCommons.monitorPedroPaths;
//import static org.firstinspires.ftc.teamcode.backend.RobotCommons.opModeInitialize;
//import static org.firstinspires.ftc.teamcode.backend.RobotCommons.tickPedro;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.backend.BIOBUZZPoints;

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
