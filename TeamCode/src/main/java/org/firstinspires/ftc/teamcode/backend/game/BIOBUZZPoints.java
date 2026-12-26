package org.firstinspires.ftc.teamcode.backend.game;



import com.pedropathing.api.PoseFactory;
import static org.firstinspires.ftc.teamcode.backend.wrappers.MetaPose.MetaPoseType.ACTION_POINT;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotBase;
import org.firstinspires.ftc.teamcode.backend.wrappers.MetaPose;

public class BIOBUZZPoints {

    // Declare Poses
    public static MetaPose HC, HF_FRONT, HF_H, HF_X;
    public static MetaPose HPC, HPF_FRONT, HPF_H, HPF_X;
    public static MetaPose EC, EF_FRONT, EF_H, EF_X;
    public static MetaPose EPC, EPF_FRONT, EPF_H, EPF_X;

    // Game Setup
    public static double flowerEffectiveHALFWidth = 3.125, flowerEffectiveLength = 3.5;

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
    static public void createPoses(RobotBase bot, PoseFactory poseFactory, Alliance alliance){

        if (alliance == Alliance.BLUE) {
            poseFactory.mirrorAroundPoint(0, 0);
        }

        HC = new MetaPose(ACTION_POINT, poseFactory,-72 + bot.driveCenterOffsetBack,0,0);
        HF_FRONT = new MetaPose(ACTION_POINT, poseFactory,-72 + bot.driveCenterOffsetFront + flowerEffectiveLength,-24,180);
        HF_H = new MetaPose(ACTION_POINT, poseFactory,-72 + bot.driveCenterOffsetBack,-24 - flowerEffectiveHALFWidth - bot.driveCenterOffsetLeft,180);
        HF_X = new MetaPose(ACTION_POINT, poseFactory,-72 + bot.driveCenterOffsetBack,-24 + flowerEffectiveHALFWidth + bot.driveCenterOffsetRight,180);

        HPC = new MetaPose(ACTION_POINT,poseFactory, 0,-72 + bot.driveCenterOffsetBack,90);
        HPF_FRONT = new MetaPose(ACTION_POINT, poseFactory,24, -72 + bot.driveCenterOffsetFront + flowerEffectiveLength,90);
        HPF_H = new MetaPose(ACTION_POINT,poseFactory, 24 + flowerEffectiveHALFWidth + bot.driveCenterOffsetLeft, -72 + bot.driveCenterOffsetFront,90);
        HPF_X = new MetaPose(ACTION_POINT, poseFactory,72 - flowerEffectiveHALFWidth - bot.driveCenterOffsetFront, -72 + bot.driveCenterOffsetLeft,0);

        EC = new MetaPose(ACTION_POINT, poseFactory,72 - bot.driveCenterOffsetBack,0,180);
        EF_FRONT = new MetaPose(ACTION_POINT,poseFactory, 72 - bot.driveCenterOffsetFront + flowerEffectiveLength,24,0);
        EF_H = new MetaPose(ACTION_POINT,poseFactory, 72 - bot.driveCenterOffsetFront,24 + flowerEffectiveHALFWidth + bot.driveCenterOffsetLeft,0);
        EF_X = new MetaPose(ACTION_POINT, poseFactory,72 - bot.driveCenterOffsetFront,24 - flowerEffectiveHALFWidth - bot.driveCenterOffsetRight,0);

        EPC = new MetaPose(ACTION_POINT, poseFactory,0, 72 - bot.driveCenterOffsetBack,-90);
        EPF_FRONT = new MetaPose(ACTION_POINT,poseFactory, -24, 72 - bot.driveCenterOffsetFront + flowerEffectiveLength,-90);
        EPF_H = new MetaPose(ACTION_POINT,poseFactory, -24 - flowerEffectiveHALFWidth - bot.driveCenterOffsetLeft, 72 - bot.driveCenterOffsetFront,-90);
        EPF_X = new MetaPose(ACTION_POINT,poseFactory, -72 + flowerEffectiveHALFWidth + bot.driveCenterOffsetFront, 72 - bot.driveCenterOffsetRight,180);
    }
}
