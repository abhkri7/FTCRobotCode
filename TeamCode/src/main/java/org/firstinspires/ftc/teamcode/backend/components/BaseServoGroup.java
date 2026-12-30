package org.firstinspires.ftc.teamcode.backend.components;

import com.pedropathing.controllers.Controller;
import com.pedropathing.controllers.PIDController;
import com.pedropathing.controllers.PiecewiseController;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.backend.commons.Subsystem;
import org.firstinspires.ftc.teamcode.backend.commons.Templates;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.RobotOpMode;

public class BaseServoGroup extends Subsystem {
    protected String[] servoNames;
    protected Servo[] servos;
    protected double[] degreeSpans;

    protected BaseServoGroup(String... servoNames){
        this.servoNames = servoNames;
        this.state = SystemState.CREATED;
    }

    public void initialize(RobotOpMode<? extends Templates.RobotBase> opMode){
        servos = acquireServos(opMode, servoNames);
        state = SystemState.ACTIVATED;
    }

    // Set Position
    public void positionServos(double targetPosition){
        for (byte i = 0; i < servoNames.length; i++){;
            positionServo(i, targetPosition);
        }
    }

    public void positionServo(byte index, double targetPosition){
        servos[index].setPosition(targetPosition / degreeSpans[index]);
    }

    // "Define" Functions
    public void defineDegreeSpans(double... degreeSpans) {
        this.degreeSpans = degreeSpans;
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
