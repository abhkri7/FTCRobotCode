package org.firstinspires.ftc.teamcode.backend.commons;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Timer;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.onbotjava.handlers.file.TemplateFile;
import org.firstinspires.ftc.teamcode.backend.wrappers.Gamepad;
import org.firstinspires.ftc.teamcode.backend.components.Shooter;
import org.firstinspires.ftc.teamcode.backend.components.TurretGroup;
import org.firstinspires.ftc.teamcode.backend.game.Alliance;
import org.firstinspires.ftc.teamcode.backend.wrappers.Routes.Route;

import java.util.List;
import java.util.function.Supplier;

public class Templates {
    public static abstract class RobotOpMode<Bot extends RobotBase> extends LinearOpMode {

        static RobotBase savedBot = null; // For data transfer between TeleOp and Auton

        private TemplateFile.OpModeType opModeType;
        protected List<LynxModule> hubs;
        public Timer opModeTimer;
        public Alliance robotAlliance;
        public Bot bot;

        public void defineContext(Supplier<Bot> botSupplier, Alliance alliance){
            robotAlliance = alliance;

            // Create Robot if Needed
            if (savedBot == null) {
                bot = botSupplier.get();
                savedBot = bot;
            } else {
                    bot = (Bot) savedBot;
            }

            bot.reset(this);
        }

        public boolean isAutonomous() {
            return opModeType == TemplateFile.OpModeType.AUTONOMOUS;
        }
        public boolean isTeleOp() {
            return opModeType == TemplateFile.OpModeType.TELEOP;
        }
        protected void executeTeleOp() {opModeType = TemplateFile.OpModeType.UTILITY;};
        protected void executeAutonomous() {opModeType = TemplateFile.OpModeType.UTILITY;};

        public abstract void setControllerBindings(Gamepad gamepad);

        @Override
        public void runOpMode() {
            // Speeds Up Hardware Reads and Writes
            hubs = hardwareMap.getAll(LynxModule.class);
            for (LynxModule hub : hubs){
                hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
            }

            opModeTimer = new Timer();

            opModeType = TemplateFile.OpModeType.TELEOP;
            executeTeleOp();

            if (opModeType == TemplateFile.OpModeType.TELEOP){
                return; // Exits if TeleOp was implemented
            }

            opModeType = TemplateFile.OpModeType.AUTONOMOUS;
            executeAutonomous();
        }
    }
    public static abstract class RobotBase { // Measurements (in inches) for use in Pedro's poses
        // The Drivetrain center is not equivalent to the Body's center in most robots
        public double bodyWidth = 0, bodyLength = 0;
        public double driveCenterOffsetLeft = 0,
                      driveCenterOffsetRight = 0,
                      driveCenterOffsetBack = 0,
                      driveCenterOffsetFront = 0;

        public boolean logging = false;

        // Helper Methods
        public abstract void reset(RobotOpMode<? extends RobotBase> opMode);
        public abstract void prepareAutonPath(Supplier<Command> pathGenerator);
        public abstract void updatePosition(Pose startPose);
        public abstract Command runRoute(Route path); // TODO: give proper parameters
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