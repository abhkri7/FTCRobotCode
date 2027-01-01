package org.firstinspires.ftc.teamcode.backend.game;



import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.backend.commons.Templates;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotBase;

public class BIOBUZZPoints {

    // Declare Poses
    public static Pose HC, HF_FRONT, HF_H, HF_X;
    public static Pose HPC, HPF_FRONT, HPF_H, HPF_X;
    public static Pose EC, EF_FRONT, EF_H, EF_X;
    public static Pose EPC, EPF_FRONT, EPF_H, EPF_X;
    public static Pose HTO, HTT, ETO, ETT;

    // Game Setup
    public static double flowerEffectiveHALFWidth = 3.125, flowerEffectiveLength = 3.5;

    public static PoseFactory poseFactory;
    /*
    Example for a flower and its nearest center
    +++++++++++++++
    |HPC
    |
    |
    |HPF_RED
    |   HPF_FRONT
    |HPF_BLUE
    |
    ++++++++++++++++

     */
    // N = Near Alliance
    // D = Distant Alliance
    // P = Perpendicular
    // C = Center
    // F = Flower
    // X = Launch/Collect
    // O = One
    // T = Hive Shooting Target / Two
     public static void initialize(Templates.RobotOpMode<? extends RobotBase> opMode){
        poseFactory = PoseFactory.degrees();
        if (opMode.robotAlliance == Alliance.BLUE) {
            poseFactory.mirrorAroundPoint(0, 0);
        }

        HC = poseFactory.of( -72 + opMode.bot.driveCenterOffsetBack,0,0);
        HF_FRONT = poseFactory.of(-72 + opMode.bot.driveCenterOffsetFront + flowerEffectiveLength,-24,180);
        HF_H = poseFactory.of(-72 + opMode.bot.driveCenterOffsetBack,-24 - flowerEffectiveHALFWidth - opMode.bot.driveCenterOffsetLeft,180);
        HF_X = poseFactory.of(-72 + opMode.bot.driveCenterOffsetBack,-24 + flowerEffectiveHALFWidth + opMode.bot.driveCenterOffsetRight,180);

        HPC = poseFactory.of( 0,-72 + opMode.bot.driveCenterOffsetBack,90);
        HPF_FRONT = poseFactory.of(24, -72 + opMode.bot.driveCenterOffsetFront + flowerEffectiveLength,90);
        HPF_H = poseFactory.of( 24 + flowerEffectiveHALFWidth + opMode.bot.driveCenterOffsetLeft, -72 + opMode.bot.driveCenterOffsetFront,90);
        HPF_X = poseFactory.of(72 - flowerEffectiveHALFWidth - opMode.bot.driveCenterOffsetFront, -72 + opMode.bot.driveCenterOffsetLeft,0);

        EC = poseFactory.of(72 - opMode.bot.driveCenterOffsetBack,0,180);
        EF_FRONT = poseFactory.of( 72 - opMode.bot.driveCenterOffsetFront + flowerEffectiveLength,24,0);
        EF_H = poseFactory.of( 72 - opMode.bot.driveCenterOffsetFront,24 + flowerEffectiveHALFWidth + opMode.bot.driveCenterOffsetLeft,0);
        EF_X = poseFactory.of(72 - opMode.bot.driveCenterOffsetFront,24 - flowerEffectiveHALFWidth - opMode.bot.driveCenterOffsetRight,0);

        EPC = poseFactory.of(0, 72 - opMode.bot.driveCenterOffsetBack,-90);
        EPF_FRONT = poseFactory.of( -24, 72 - opMode.bot.driveCenterOffsetFront + flowerEffectiveLength,-90);
        EPF_H = poseFactory.of( -24 - flowerEffectiveHALFWidth - opMode.bot.driveCenterOffsetLeft, 72 - opMode.bot.driveCenterOffsetFront,-90);
        EPF_X = poseFactory.of( -72 + flowerEffectiveHALFWidth + opMode.bot.driveCenterOffsetFront, 72 - opMode.bot.driveCenterOffsetRight,180);

        HTO = poseFactory.of(-15.6, -13.2, 0);
        HTT = poseFactory.of(15.6, -13.2, 0);
        ETO = poseFactory.of(-15.6, 13.2, 0);
        ETT = poseFactory.of(15.6, 13.2, 0);
    }

}
