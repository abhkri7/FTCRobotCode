package org.firstinspires.ftc.teamcode.backend.commons;

import com.pedropathing.ivy.Command;
import com.pedropathing.utils.Timer;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.onbotjava.handlers.file.TemplateFile;
import org.firstinspires.ftc.teamcode.backend.components.Shooter;
import org.firstinspires.ftc.teamcode.backend.components.TurretAssembly;
import org.firstinspires.ftc.teamcode.backend.game.Alliance;
import org.firstinspires.ftc.teamcode.backend.wrappers.MetaPose;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class Templates {
    static public abstract class RobotOpMode extends LinearOpMode {
        private TemplateFile.OpModeType opModeType;
        public RobotBase bot;
        public Timer opModeTimer;
        protected List<LynxModule> hubs;

        public static <T extends RobotBase> void instantiateBot(RobotOpMode opMode, Class<T> botType){
            try {
                opMode.bot = botType.getDeclaredConstructor(HardwareMap.class).newInstance();
            } catch (BadRobotException | NoSuchMethodException | IllegalAccessException |
                     InstantiationException | InvocationTargetException e){
                throw new BadRobotException(e);
            }
        }

        public <T extends RobotBase> void initializeContext(Class<T> botType, Alliance alliance, MetaPose startPose, boolean withLog){
            opModeTimer = new Timer();

            // Create Robot if Needed
            if (this.isAutonomous()) {
                instantiateBot(this, botType);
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
        public abstract Command aim(TurretAssembly turret, Shooter shooter, double relativeX, double relativeY, double relativeZ);
        public abstract Command fire(TurretAssembly turret, Shooter shooter, double relativeX, double relativeY, double relativeZ);
    }

}