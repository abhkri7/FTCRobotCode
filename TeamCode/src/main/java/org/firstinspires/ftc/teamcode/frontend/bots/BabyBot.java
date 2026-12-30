package org.firstinspires.ftc.teamcode.frontend.bots;

import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.backend.components.CustomAprilTracker;
import org.firstinspires.ftc.teamcode.backend.wrappers.Gamepad;
import org.firstinspires.ftc.teamcode.backend.components.Intake;
import org.firstinspires.ftc.teamcode.backend.components.CommandFollower;
import org.firstinspires.ftc.teamcode.backend.components.Shooter;
import org.firstinspires.ftc.teamcode.backend.components.TurretGroup;
import org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;
import org.firstinspires.ftc.teamcode.backend.wrappers.Routes;
import org.firstinspires.ftc.teamcode.backend.wrappers.Routes.Route;
import org.firstinspires.ftc.teamcode.dependencies.excerpts.solverslib.InterpLUT;

import java.util.function.Supplier;

public class BabyBot extends Templates.RobotBase {

    // Robot Components
    public CustomAprilTracker aprilTracker;
    public CommandFollower follower;
    public Shooter shooter;
    public Intake intake;
    public TurretGroup turret;
    public Gamepad gamepad;
    public InterpLUT shooterLUT;

    // Auton Variables
    public Supplier<Command> pathGenerator = null;

    // Initialization Methods
    public BabyBot() {
    }

    public void reset(Templates.RobotOpMode<? extends Templates.RobotBase> opMode) {
        Scheduler.reset();
        // Create Components
        aprilTracker = new CustomAprilTracker(opMode, "limelight");
        follower = new CommandFollower();
        intake = new Intake(opMode, "intake");
        shooter = new Shooter(opMode, 15, 15, "shooter");
        turret = new TurretGroup(opMode, "shooter");
        gamepad = new Gamepad(opMode, opMode.gamepad1);
        shooterLUT = new InterpLUT();
        pathGenerator = null;

        // Define Component Metadata
        intake.defineRatios(5);
        shooter.defineRatios(5);
        turret.defineDegreeSpans(360);
        turret.defineOffsets(50);
        gamepad.defineTuner(opMode::setControllerBindings);

        // TODO: add the shooterLUT.add()'s with actual LUT data, rn its arbitrary
        shooterLUT.add(5, 10);
        shooterLUT.add(15, 20);
        shooterLUT.add(25, 30);
        shooterLUT.add(35, 40);

        // Initialize Static Components
        Routes.setRouter(this::runRoute);
        Routes.setCompletionSupplier(this::getCompletion);
        BIOBUZZPoints.initialize(opMode);
    }

    public void initialize(Templates.RobotOpMode<? extends Templates.RobotBase> opMode, Pose pose, boolean logging){

        // Initialize Instances
        aprilTracker.initialize(opMode);
        follower.initialize(opMode);
        intake.initialize(opMode);
        shooter.initialize(opMode);
        turret.initialize(opMode);
        gamepad.initialize(opMode);
        shooterLUT.createLUT();

        // If auton declared, run it
        if (pathGenerator != null){
            follower.queue(pathGenerator.get());
        }

        // Reset and Prepare
        opMode.opModeTimer.reset();
        this.updatePosition(pose);
        this.logging = logging;

        opMode.waitForStart();
    }

    @Override
    public void prepareAutonPath(Supplier<Command> generator) {
        pathGenerator = generator;
    }

    // Robot Ticking
    public void tick(Templates.RobotOpMode<BabyBot> opMode) {
        gamepad.tick();
        aprilTracker.setQuadrant(follower.quadrant); // Rather have Limelight use "stale" quadrant data than Follower use stale position data
        follower.setStickInputs(gamepad.LEFT_STICK_X.getAsDouble(),
                                gamepad.LEFT_STICK_Y.getAsDouble(),
                                gamepad.RIGHT_STICK_X.getAsDouble(),
                                gamepad.RIGHT_STICK_Y.getAsDouble());
        follower.tick(opMode);

    }

    // Robot Commands
    public Command runIntake(double speed) {return intake.setSpeed(speed);}

    public Command aim(TurretGroup turret, Shooter shooter) {
        return sequential(shooter.setSpeed(shooterLUT.get(9)), turret.aimAngle(30.0, (byte)0)); // TODO: ACTUAL SHOOTING CODE
    }

    public Command fire(TurretGroup turret, Shooter shooter) {
        return null;
    }


    public void updatePosition(Pose startPose) {
        follower.updatePose(startPose);
    }

    @Override
    public Command runRoute(Route route) {
        return follow(follower.follower, route.currentPath);
    }
    public double getCompletion(){
        return follower.follower.completion();
    }


}
