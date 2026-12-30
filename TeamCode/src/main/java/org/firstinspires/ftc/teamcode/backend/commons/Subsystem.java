package org.firstinspires.ftc.teamcode.backend.commons;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import java.util.function.Consumer;

public abstract class Subsystem {
    public boolean logging = false;
    protected SystemState state = SystemState.CREATED;

    public abstract void initialize(Templates.RobotOpMode<? extends Templates.RobotBase> opMode);

    public abstract SystemState getStatus();
    //
    public static Servo[] acquireServos(Templates.RobotOpMode<? extends Templates.RobotBase> opMode, String... names) {
        Servo[] motorList = new Servo[names.length];
        for (int i = 0; i < names.length; i++) {
            motorList[i] = opMode.hardwareMap.get(Servo.class, names[i]);
        }
        return motorList;
    }

    public static DcMotorEx[] acquireMotors(Templates.RobotOpMode<? extends Templates.RobotBase> opMode, String... names) {
        DcMotorEx[] motorList = new DcMotorEx[names.length];
        for (int i = 0; i < names.length; i++) {
            motorList[i] = opMode.hardwareMap.get(DcMotorEx.class, names[i]);
        }
        return motorList;
    }

    public static DcMotorEx[] acquireMotors(Templates.RobotOpMode<? extends Templates.RobotBase> opMode, Consumer<DcMotorEx> lambda, String... names) {
        DcMotorEx[] motorList = new DcMotorEx[names.length];
        for (int i = 0; i < names.length; i++) {
            motorList[i] = opMode.hardwareMap.get(DcMotorEx.class, names[i]);
            lambda.accept(motorList[i]);
        }
        return motorList;
    }

    public enum SystemState {
        CREATED,
        ACTIVATED,
    }
}
