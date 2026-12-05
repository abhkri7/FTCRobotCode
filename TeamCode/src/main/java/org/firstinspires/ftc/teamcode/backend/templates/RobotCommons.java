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
    public static Follower follower;
    static private Timer pathTimer, opModeTimer;
    public static PoseFactory poseFactory;
    public static Alliance alliance;
    public static RobotInfo robot = null;
    public enum PathState{
        RUNNING,
        STALLED,
        CANCELLING

    }
    public static class BadRobotException extends RuntimeException {
        public BadRobotException(Throwable e){
            super(e);
        }
    }
    public static void initializeFollower(HardwareMap hardwareMap){
        follower = Constants.create(hardwareMap);
    }
    public static void initializePoseFactory(){
        poseFactory = PoseFactory.degrees();
    }
    public static void monitorPedroPaths(LinearOpMode opMode) {
        opMode.telemetry.addData("x", follower.pose().x());
        opMode.telemetry.addData("y", follower.pose().y());
        opMode.telemetry.addData("heading", follower.pose().heading());

        if (follower.currentPath() != null) {
            opMode.telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
            opMode.telemetry.addData("Path number", follower.pathIndex());
        }

    }
    public static void tickPedro(LinearOpMode opMode, boolean log){
        follower.update();
        Scheduler.execute();
        if (log) {
            monitorPedroPaths(opMode);
            opMode.telemetry.addData("Coordinates:", "x: %.2f y: %.2f heading: %.2f", follower.pose().x(), follower.pose().y(), Math.toDegrees(follower.pose().heading()));
        }
        opMode.telemetry.update();

    }
    // Poses
    public static void updatePose(Pose pose){
        follower.setPose(pose);
        follower.update();
    }


    // OpModes
    public static DrivePowers powers;
    public static void initializePowers(LinearOpMode opMode, Follower follower){
        powers = ManualDrive.fieldCentric(-opMode.gamepad1.left_stick_x, opMode.gamepad1.left_stick_y, opMode.gamepad1.right_stick_x, follower.pose().heading());
    }

    public static <T extends RobotInfo> void opModeInitialize(RobotOpMode opMode, Class<T> botType, Alliance alliance, MetaPose startPose) throws NoSuchMethodException, IllegalAccessException, InstantiationException, InvocationTargetException {
        // Start Pedro
        initializePoseFactory();
        initializeFollower(opMode.hardwareMap);
        initializePowers(opMode, follower);
        Scheduler.reset();

        // Create Robot if Needed
        if (!botType.isInstance(robot)) {
            opMode.bot = botType.getDeclaredConstructor(HardwareMap.class)
                    .newInstance(opMode.hardwareMap);
        }
        // Setup Poses
        BIOBUZZPoints.createPoses(opMode.bot,poseFactory, alliance);
        RobotCommons.alliance = alliance;
        updatePose(startPose);

        // Wait for Start
        opMode.waitForStart();
    }
    // Tele-Op Controller
    public static void controllerDrive(){
        ManualDrive.driveOrHold(follower, powers);
    }
}
