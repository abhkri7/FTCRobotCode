package org.firstinspires.ftc.teamcode.bots;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.backend.components.Intake;
import org.firstinspires.ftc.teamcode.backend.components.PathFollower;
import org.firstinspires.ftc.teamcode.backend.info.Alliance;
import org.firstinspires.ftc.teamcode.backend.info.BIOBUZZPoints;
import org.firstinspires.ftc.teamcode.backend.info.MetaPose;
import org.firstinspires.ftc.teamcode.backend.templates.ClassTemplates;

public class Bots {
    public static class BabyBot extends ClassTemplates.RobotInfo {
        public PathFollower follower;
        public Intake intake;
        public BabyBot() {
        }
        public void initialize(LinearOpMode opMode, MetaPose startPose){
            Scheduler.reset();
            follower = new PathFollower();
            intake = new Intake(opMode.hardwareMap, "intake");

            follower.initialize(opMode);
        }
        public void initializePoints(Alliance alliance){
            BIOBUZZPoints.createPoses(this, follower.poseFactory, alliance);
        }

        @Override
        public void drive() {
            follower.controllerDrive();
        }
        @Override
        public void tick(LinearOpMode opMode) {
            follower.tick(opMode);
        }
        @Override
        public void updatePosition(MetaPose startPose){
            follower.updatePose(startPose);
        }
    }
}

