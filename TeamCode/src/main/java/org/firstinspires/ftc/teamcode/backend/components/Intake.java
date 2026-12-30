package org.firstinspires.ftc.teamcode.backend.components;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.backend.commons.Templates;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;

public class Intake extends BaseMotorGroup {
    public Intake(RobotOpMode<? extends Templates.RobotBase> opMode, String... motorNames){
        super(createPiecewise(0,2,3), motorNames);
        this.defineTuner(this::tuneMotor);
    }
    public Command setSpeed(double speed){
        return Command.build()
                .setExecute(()->velocityMotorPID(speed))
                .setDone(()-> this.avgPIDVelocityError < 10)
                .requiring((Object[]) this.motors);
    }
    private void tuneMotor(DcMotorEx motor){
        motor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        motor.setDirection(DcMotorEx.Direction.REVERSE);
        motor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
    }
}
