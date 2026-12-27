package org.firstinspires.ftc.teamcode.backend.commons;

import com.pedropathing.ivy.Command;
import com.pedropathing.utils.Timer;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.onbotjava.handlers.file.TemplateFile;
import org.firstinspires.ftc.teamcode.backend.wrappers.UserGamepad;
import org.firstinspires.ftc.teamcode.backend.components.Shooter;
import org.firstinspires.ftc.teamcode.backend.components.TurretGroup;
import org.firstinspires.ftc.teamcode.backend.game.Alliance;
import org.firstinspires.ftc.teamcode.backend.wrappers.MetaPose;

import java.util.List;
import java.util.function.Supplier;

public class Templates {
    static public abstract class RobotOpMode<Bot extends RobotBase> extends LinearOpMode {
        private TemplateFile.OpModeType opModeType;
        public Bot bot;
        public Timer opModeTimer;
        protected List<LynxModule> hubs;

        public void initializeContext(Supplier<Bot> botSupplier, Alliance alliance, MetaPose startPose, boolean withLog){
            opModeTimer = new Timer();

            // Create Robot if Needed
            if (this.isAutonomous()) {
                bot = botSupplier.get();
            }

            bot.initialize(this, startPose, withLog);
            bot.initializePoints(alliance);
            bot.updatePosition(startPose);
        }

        public boolean isAutonomous() {
            return opModeType == TemplateFile.OpModeType.AUTONOMOUS;
        }
        public boolean isTeleOp() {
            return opModeType == TemplateFile.OpModeType.TELEOP;
        }

        protected void executeTeleOp() {opModeType = TemplateFile.OpModeType.UTILITY;};
        protected void executeAutonomous() {opModeType = TemplateFile.OpModeType.UTILITY;};

        public abstract void setControllerBindings(UserGamepad gamepad);

        @Override
        public void runOpMode() {
            // Speeds Up Hardware Reads and Writes
            hubs = hardwareMap.getAll(LynxModule.class);
            for (LynxModule hub : hubs){
                hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
            }

            // Wait for Start
            waitForStart();

            opModeType = TemplateFile.OpModeType.TELEOP;
            executeTeleOp();

            if (opModeType == TemplateFile.OpModeType.TELEOP){
                return; // Exits if TeleOp was implemented
            }

            opModeType = TemplateFile.OpModeType.AUTONOMOUS;
            executeAutonomous();
        }

        public static class BadRobotException extends RuntimeException {
            public BadRobotException(Throwable e){
                super(e);
            }
        }
    }
    static public abstract class RobotBase { // Measurements (in inches) for use in Pedro's poses
        // The Drivetrain center is not equivalent to the Body's center in most robots
        public double bodyWidth = 0, bodyLength = 0;
        public double driveCenterOffsetLeft = 0,
                      driveCenterOffsetRight = 0,
                      driveCenterOffsetBack = 0,
                      driveCenterOffsetFront = 0;

        public boolean logging = false;

        // Helper Methods
        public abstract void initialize(RobotOpMode opMode, MetaPose startPose, boolean logging);
        public abstract void initializePoints(Alliance alliance);
        public abstract void setAutoPath();
        public abstract void updatePosition(MetaPose startPose);
        public abstract void tick(RobotOpMode opMode);

        // Non-Parametrized Commands
        //   --> ex. public Command sampleCommand = Command.build().(...);
        public Command haltIntake, load;

        // Parametrized Commands
        //   --> ex. public Command sampleCommand(double type){
        //                  return Command.build().(...type...);
        //           }
        public abstract Command runIntake(double speed);
        public abstract Command aim(TurretGroup turret, Shooter shooter);
        public abstract Command fire(TurretGroup turret, Shooter shooter);
    }
}