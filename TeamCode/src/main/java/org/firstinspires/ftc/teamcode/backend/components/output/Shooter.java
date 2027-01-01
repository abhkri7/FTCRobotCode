package org.firstinspires.ftc.teamcode.backend.components.output;

import static java.lang.Math.abs;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.backend.commons.BaseMotorGroup;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotBase;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;

/// ROBOT READINGS HERE:
/// Applies PID to the motors, reads them only once
public class Shooter extends BaseMotorGroup {
    double driveCenterOffsetX, driveCenterOffsetY;

    public Shooter(RobotOpMode<? extends RobotBase> opMode, double offsetX, double offsetY, String... motorNames){
        super(createPiecewise(1,2,3), motorNames);

        // Set Physical Positioning of Shooter
        this.driveCenterOffsetX = offsetX;
        this.driveCenterOffsetY = offsetY;
        this.PID = createPiecewise(1,0,0);

    }

    public Command setSpeed(double value){
        return Command.build()
                .setExecute(() -> velocityMotorPID(value))
                .setDone(() -> abs(avgPIDVelocityError) < 10)
                .requiring(this);
    }


    protected void tuneMotor(DcMotorEx motor){
        motor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        motor.setDirection(DcMotorEx.Direction.REVERSE);
        motor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
    }
}
