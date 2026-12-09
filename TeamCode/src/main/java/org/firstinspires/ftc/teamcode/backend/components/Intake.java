package org.firstinspires.ftc.teamcode.backend.components;

import static java.lang.Math.abs;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.backend.templates.ClassTemplates.Subsystem;

public class Intake implements Subsystem {
    static final String NAME = "INTAKE";

    DcMotorEx motor;
    double speed = 0;
    boolean status = false;

    public Intake(HardwareMap hardwareMap, String name){
        motor = hardwareMap.get(DcMotorEx.class, name);
        motor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        motor.setVelocityPIDFCoefficients(1, 0, 0, 0);
        motor.setDirection(DcMotorEx.Direction.REVERSE);
        motor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        this.speed = 0;
        this.status = false;
    }

    public void tick(){
        motor.setVelocity(status? speed : 0);
    }
}
