package org.firstinspires.ftc.teamcode.backend.templates;

import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.backend.info.Alliance;
import org.firstinspires.ftc.teamcode.backend.info.MetaPose;

public class ClassTemplates {
    static public abstract class RobotOpMode extends LinearOpMode {
        public RobotInfo bot;
    }
    static public class RobotInfo { // Measurements (in inches) for use in Pedro's poses
        // The Drivetrain center is not equivalent to the Body's center in most robots
        public double bodyWidth = 0, bodyLength = 0;
        public double driveCenterOffsetLeft = 0,
                      driveCenterOffsetRight = 0,
                      driveCenterOffsetBack = 0,
                      driveCenterOffsetFront = 0;

        public boolean logging = false;

        public void initialize(LinearOpMode opMode, MetaPose startPose){
            throw new RuntimeException("Unimplemented initialize function");
        }
        public void initializePoints(Alliance alliance){
            throw new RuntimeException("Unimplemented initializePoints function");
        }
        public void drive(){
            throw new RuntimeException("Unimplemented drive function");
        }
        public void driveAuto(){
            throw new RuntimeException("Unimplemented driveAuto function");
        }
        public void tick(LinearOpMode opMode){
            throw new RuntimeException("Unimplemented tick function");
        };
        public void setAutoPath(){
            throw new RuntimeException("Unimplemented setAutoPath function");
        }
        public void updatePosition(MetaPose startPose){
            throw new RuntimeException("Unimplemented updatePosition function");
        }
    }
    public interface Subsystem {
        boolean logging = false;
        default void initialize(LinearOpMode opMode){};
        default byte getStatus(){return 0;}
        default void setStatus(){}
    }
}