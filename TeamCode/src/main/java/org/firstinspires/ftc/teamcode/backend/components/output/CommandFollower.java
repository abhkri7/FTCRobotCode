package org.firstinspires.ftc.teamcode.backend.components.output;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.teamcode.backend.commons.Subsystem;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;
import org.firstinspires.ftc.teamcode.dependencies.pedro.Constants;

public class CommandFollower extends Subsystem {
    public DrivePowers powers;
    public Follower follower;
    public byte quadrant;

    // Initialization
    public void initialize(RobotOpMode<? extends Templates.RobotBase> opMode){
        state = SystemState.ACTIVATED;

        // Reset Ivy
        Scheduler.reset();

        // Instantiate Pedro Follower
        follower = Constants.create(opMode.hardwareMap);
    }
    // Input & Calculation Functions
    public static double getQuadrant(Pose position){
        return Math.signum(position.x()) * 2 + Math.signum(position.y());
    }

    public void queue(Command... commands){
        Scheduler.schedule(commands);
    }
    public void setStickInputs(double leftStickX, double leftStickY, double rightStickX, double rightStickY){
        powers = ManualDrive.fieldCentric(-leftStickX, leftStickY, rightStickX, rightStickY);
    }

    // Pedro Pathing
    public void trackPedro(RobotOpMode<? extends Templates.RobotBase> opMode) {
        Scheduler.execute();
        follower.update();
        // TODO: Path Cancellation and Timer Stuffs
        // if (follower.pathIndex() != lastPathNumber){
        //    lastPathNumber = follower.pathIndex();
        //    pathTimer.reset();
        // }

        quadrant = (byte) getQuadrant(follower.pose());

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

    public void tick(RobotOpMode<? extends Templates.RobotBase> opMode){

        trackPedro(opMode);

        if (opMode.isTeleOp()){
            ManualDrive.driveOrHold(follower, powers);
        }
        opMode.telemetry.update();
    }

    public void updatePose(Pose3D pose3D, double verticalThreshold){
        if (pose3D != null){
            Position position = pose3D.getPosition();
            if (position.y >= verticalThreshold){
                follower.setPose(new Pose(position.x, position.y, pose3D.getOrientation().getYaw()));
            }
        }
    }
    public void updatePose(Pose pose){
        follower.setPose(pose);
        follower.update();
    }


    public SystemState getStatus() {
        return state;
    }
}
