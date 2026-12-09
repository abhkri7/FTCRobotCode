package org.firstinspires.ftc.teamcode.backend.components;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.backend.info.MetaPose;
import org.firstinspires.ftc.teamcode.backend.templates.ClassTemplates.Subsystem;
import org.firstinspires.ftc.teamcode.dependencies.pedro.Constants;

public class PathFollower implements Subsystem {
    public Follower follower;
    static private Timer pathTimer, opModeTimer;
    public PoseFactory poseFactory;
    public enum PathState{
        RUNNING,
        STALLED,
        CANCELLING

    }

    public void initialize(LinearOpMode opMode){
        Scheduler.reset();

        poseFactory = PoseFactory.degrees();
        follower = Constants.create(opMode.hardwareMap);
        powers = ManualDrive.fieldCentric(-opMode.gamepad1.left_stick_x, opMode.gamepad1.left_stick_y, opMode.gamepad1.right_stick_x, follower.pose().heading());
    }
    public void monitorPedroPaths(LinearOpMode opMode) {
        opMode.telemetry.addData("x", follower.pose().x());
        opMode.telemetry.addData("y", follower.pose().y());
        opMode.telemetry.addData("heading", follower.pose().heading());

        if (follower.currentPath() != null) {
            opMode.telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
            opMode.telemetry.addData("Path number", follower.pathIndex());
        }

    }
    public void tick(LinearOpMode opMode){
        follower.update();
        Scheduler.execute();
        if (logging) {
            monitorPedroPaths(opMode);
            opMode.telemetry.addData("Coordinates:", "x: %.2f y: %.2f heading: %.2f", follower.pose().x(), follower.pose().y(), Math.toDegrees(follower.pose().heading()));
        }
        opMode.telemetry.update();

    }
    // Poses
    public void updatePose(Pose pose){
        follower.setPose(pose);
        follower.update();
    }


    // OpModes
    public DrivePowers powers;

    // Tele-Op Controller
    public void controllerDrive(){
        ManualDrive.driveOrHold(follower, powers);
    }
}
