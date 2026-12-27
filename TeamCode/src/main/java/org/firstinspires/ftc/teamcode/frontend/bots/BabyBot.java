package org.firstinspires.ftc.teamcode.frontend.bots;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.backend.wrappers.UserGamepad;
import org.firstinspires.ftc.teamcode.backend.components.Intake;
import org.firstinspires.ftc.teamcode.backend.components.PathFollower;
import org.firstinspires.ftc.teamcode.backend.components.Shooter;
import org.firstinspires.ftc.teamcode.backend.components.TurretGroup;
import org.firstinspires.ftc.teamcode.backend.game.Alliance;
import org.firstinspires.ftc.teamcode.backend.game.BIOBUZZPoints;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;
import org.firstinspires.ftc.teamcode.backend.wrappers.MetaPose;

public class BabyBot extends Templates.RobotBase {
    public PathFollower follower;
    public Shooter shooter;
    public Intake intake;
    public TurretGroup turret;
    public UserGamepad gamepad;
    // Initialization Methods
    public BabyBot() {
    }

    public void initialize(Templates.RobotOpMode opMode, MetaPose startPose, boolean logging) {
        Scheduler.reset();

        // Create Components
        follower = new PathFollower();
        intake = new Intake(opMode, "intake");
        shooter = new Shooter(opMode, 15, 15, "shooter");
        turret = new TurretGroup(opMode, "shooter");
        gamepad = new UserGamepad(opMode, opMode.gamepad1);

        // Define Component Metadata
        intake.defineRatios(5);
        shooter.defineRatios(5);
        turret.defineDegreeSpans(360);
        turret.defineOffsets(50);

        // Initialize Components
        follower.initialize(opMode);
        intake.initialize(opMode);
        shooter.initialize(opMode);
        turret.initialize(opMode);
        gamepad.initialize(opMode);

        // Set Logging
        this.logging = logging;

    }

    public void initializePoints(Alliance alliance) {
        BIOBUZZPoints.createPoses(this, follower.poseFactory, alliance);
    }

    public void setAutoPath() {

    }

    // Robot Ticking
    public void tick(Templates.RobotOpMode opMode) {
        follower.tick(opMode);
        Scheduler.execute();

    }

    // Robot Commands
    public Command runIntake(double speed) {return intake.setSpeed(speed);}

    public Command aim(TurretGroup turret, Shooter shooter) {
        return null;
    }

    public Command fire(TurretGroup turret, Shooter shooter) {
        return null;
    }


    public void updatePosition(MetaPose startPose) {
        follower.updatePose(startPose);
    }

}
