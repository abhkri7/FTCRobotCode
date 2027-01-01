package org.firstinspires.ftc.teamcode.backend.components.output;
import static java.lang.Math.abs;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.backend.commons.BaseMotorGroup;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;

public class Intake extends BaseMotorGroup {
    public Intake(RobotOpMode<? extends Templates.RobotBase> opMode, String... motorNames){
        super(createPiecewise(0,2,3), motorNames);
    }
    public Command setSpeed(double speed){
        return Command.build()
                .setExecute(()->velocityMotorPID(speed))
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
