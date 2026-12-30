package org.firstinspires.ftc.teamcode.backend.components;

import com.pedropathing.controllers.Controller;
import com.pedropathing.controllers.PIDController;
import com.pedropathing.controllers.PiecewiseController;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.backend.commons.Subsystem;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotBase;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;

import java.util.function.Consumer;

public class BaseMotorGroup extends Subsystem {
    protected String[] motorNames;
    protected DcMotorEx[] motors;
    protected double[] ratios;
    protected double avgPIDVelocityError;
    protected double avgPIDPositionError;
    protected Consumer<DcMotorEx> tuningFunction;

    PiecewiseController PID;

    protected BaseMotorGroup(PiecewiseController pid, String... motorNames){
        this.motorNames = motorNames;
        this.PID = pid;
        this.state = SystemState.CREATED;
    }

    public void initialize(RobotOpMode<? extends RobotBase> opMode){
        motors = acquireMotors(opMode, this.tuningFunction, motorNames);
        state = SystemState.ACTIVATED;
    }

    // PID Functions
    protected void velocityMotorPID(double targetSpeed) {
        avgPIDVelocityError = 0;
        for (int i = 0; i < motorNames.length; i++){
            double currentVelocity = motors[i].getVelocity();
            avgPIDVelocityError += ((targetSpeed * ratios[i]) - currentVelocity) / motorNames.length;
            motors[i].setVelocity(PID.calculate(currentVelocity, (targetSpeed * ratios[i]) - currentVelocity));
        }
    }

    protected void positionMotorPID(double targetPosition){
        avgPIDPositionError = 0;
        for (int i = 0; i < motorNames.length; i++){
            double currentPosition = motors[i].getCurrentPosition(); // Cache Position
            avgPIDPositionError += Math.abs((targetPosition * ratios[i] - currentPosition) / motorNames.length); // Add to average deviation
            motors[i].setTargetPosition((int)PID.calculate(currentPosition, (targetPosition * ratios[i]) - currentPosition));
        }
    }

    // "Define" Functions
    public void defineRatios(double... ratios) {
        this.ratios = ratios;
    }
    public void defineTuner(Consumer<DcMotorEx> tuningFunction){
        this.tuningFunction = tuningFunction;
    }
    // State Stuff
    public SystemState getStatus() {
        return state;
    }

    // Helper Functions
    protected static PIDController createPID(double kP, double kI, double kD){
        return Controller.pid(kP, kI, kD);
    }
    protected static PiecewiseController createPiecewise(double kP, double kI, double kD){
        return Controller.piecewise(createPID(kP, kI, kD));
    }
}
