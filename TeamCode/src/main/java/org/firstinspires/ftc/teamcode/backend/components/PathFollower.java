package org.firstinspires.ftc.teamcode.backend.components;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Timer;

import org.firstinspires.ftc.onbotjava.handlers.file.TemplateFile;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;
import org.firstinspires.ftc.teamcode.backend.commons.Subsystem;
import org.firstinspires.ftc.teamcode.dependencies.pedro.Constants;

public class PathFollower extends Subsystem {
    public Follower follower;
    public PoseFactory poseFactory;
    private Timer pathTimer;

    public void initialize(RobotOpMode opMode){
        state = SystemState.ACTIVATED;

        // Reset Pedro
        Scheduler.reset();
        pathTimer.reset();

        // Instantiate "Controller Objects"
        poseFactory = PoseFactory.degrees();
        follower = Constants.create(opMode.hardwareMap);
        powers = ManualDrive.fieldCentric(-opMode.gamepad1.left_stick_x, opMode.gamepad1.left_stick_y, opMode.gamepad1.right_stick_x, follower.pose().heading());
    }

    public SystemState getStatus() {
        return state;
    }


    public void trackPedro(RobotOpMode opMode) {
        Scheduler.execute();
        follower.update();

        // TODO: Path Cancellation and Timer Stuffs
        // if (follower.pathIndex() != lastPathNumber){
        //    lastPathNumber = follower.pathIndex();
        //    pathTimer.reset();
        // }

        if (logging) {
            opMode.telemetry.addData("x", follower.pose().x());
            opMode.telemetry.addData("y", follower.pose().y());
            opMode.telemetry.addData("heading", follower.pose().heading());
        }
        if (follower.currentPath() != null) {
            opMode.telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
            opMode.telemetry.addData("Path number", follower.pathIndex());
        }

    }
    public void tick(RobotOpMode opMode){
        trackPedro(opMode);
        if (opMode.opModeType == TemplateFile.OpModeType.TELEOP){
            controllerDrive();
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
