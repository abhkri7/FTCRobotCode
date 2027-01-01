package org.firstinspires.ftc.teamcode.frontend.bots;

import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.backend.commons.FTCMath;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;
import org.firstinspires.ftc.teamcode.backend.components.input.CustomAprilTracker;
import org.firstinspires.ftc.teamcode.backend.components.output.CommandFollower;
import org.firstinspires.ftc.teamcode.backend.components.output.Intake;
import org.firstinspires.ftc.teamcode.backend.components.output.Shooter;
import org.firstinspires.ftc.teamcode.backend.components.output.TurretGroup;
import org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints;
import org.firstinspires.ftc.teamcode.backend.wrappers.CommandSupplier;
import org.firstinspires.ftc.teamcode.backend.wrappers.Gamepad;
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

    // Constants
    public final double limelightErrorAltitude = 15; // INCHES

    // State Variables
    public double[] requestedGoalRCoordinates;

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
        turret.definePositions(new Pose(50,50,50));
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

    // Robot Ticking
    public void tick(Templates.RobotOpMode<BabyBot> opMode) {

        // Update Limelight
        aprilTracker.setQuadrant(follower.quadrant); // Rather have Limelight use "stale" quadrant data than Follower use stale position data

        // Update Position and Tracking
        follower.updatePose(aprilTracker.getRobotPosition(), limelightErrorAltitude);
        this.storeGoalInRobotCentric(BIOBUZZPoints.ETT);

        if (opMode.isTeleOp()) {
            follower.setStickInputs(gamepad.LEFT_STICK_X.getAsDouble(),
                    gamepad.LEFT_STICK_Y.getAsDouble(),
                    gamepad.RIGHT_STICK_X.getAsDouble(),
                    gamepad.RIGHT_STICK_Y.getAsDouble());
        }

        gamepad.tick();
        follower.tick(opMode);

    }


    public void prepareAutonPath(Supplier<Command> generator) { pathGenerator = generator; }
    public void updatePosition(Pose startPose) { follower.updatePose(startPose); }
    public double getCompletion(){ return follower.follower.completion(); }

    // Calculation Helpers
    public void storeGoalInRobotCentric(Pose target){
        Pose relativePosition = target.minus(follower.follower.pose());
        requestedGoalRCoordinates = FTCMath.rotatePoint2D(relativePosition.x(), relativePosition.y(), FTCMath.Origin.MISCELLANEOUS, follower.follower.pose().heading());
    }

    public double calculateShooterSpeed(InterpLUT lut, double[] coords){
        return lut.get(FTCMath.distance2D(0,0, coords[0], coords[1]));
    }

    // Override-Dependent Commands
    public Command runIntake(double speed) { return intake.setSpeed(speed); }
    public Command runRoute(Route route) { return follow(follower.follower, route.currentPath); }

    public Command runAiming = Command.build().setExecute(() ->
        turret.aim(requestedGoalRCoordinates[0], requestedGoalRCoordinates[1], (byte)0)
    );

    // State-Dependent Commands (on the fly function calls)
    public CommandSupplier fire(Shooter shooter) {
        return () -> parallel(runAiming, shooter.setSpeed(calculateShooterSpeed(shooterLUT, requestedGoalRCoordinates)));
    }



}
