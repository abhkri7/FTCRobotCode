package org.firstinspires.ftc.teamcode.backend.templates;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.backend.info.Alliance;
import org.firstinspires.ftc.teamcode.dependencies.pedro.Constants;
import org.firstinspires.ftc.teamcode.backend.templates.ClassTemplates.RobotInfo;
import org.firstinspires.ftc.teamcode.backend.templates.ClassTemplates.RobotOpMode;
import org.firstinspires.ftc.teamcode.backend.info.BIOBUZZPoints;

import org.firstinspires.ftc.teamcode.backend.info.MetaPose;

import java.lang.reflect.InvocationTargetException;

public class RobotCommons {
    // Pedro Paths
    public static Alliance alliance;
    public static RobotInfo robot = null;

    public static class BadRobotException extends RuntimeException {
        public BadRobotException(Throwable e){
            super(e);
        }
    }

    // OpModes
    public static <T extends RobotInfo> void opModeInitialize(RobotOpMode opMode, Class<T> botType, Alliance alliance, MetaPose startPose){
        RobotCommons.alliance = alliance;
        try {
            // Create Robot if Needed
            if (!botType.isInstance(robot)) {
                opMode.bot = botType.getDeclaredConstructor(HardwareMap.class).newInstance();
            }
        } catch (BadRobotException | NoSuchMethodException | IllegalAccessException |
                 InstantiationException | InvocationTargetException e){
            throw new BadRobotException(e);
        }

        opMode.bot.initialize(opMode, startPose);
        opMode.bot.updatePosition(startPose);

        // Setup Poses
        opMode.bot.initializePoints(alliance);

        // Wait for Start
        opMode.waitForStart();
    }
}
