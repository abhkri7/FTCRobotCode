package org.firstinspires.ftc.teamcode.backend.components;

import org.firstinspires.ftc.teamcode.backend.commons.Subsystem;
import org.firstinspires.ftc.teamcode.backend.commons.Templates.*;
import org.firstinspires.ftc.teamcode.backend.wrappers.Operation;

import java.util.function.BooleanSupplier;

public class Gamepad extends Subsystem {
    BooleanSupplier[] triggers;
    Operation[] binds;
    public void initialize(RobotOpMode opMode){
        state = SystemState.ACTIVATED;
    }

    public <T> void setTriggers(BooleanSupplier... triggers){
        this.triggers = triggers;
    }
    public <T> void setBinds(Operation... binds){
        this.binds = binds;
    }
    public void tick(){
        for (int i = 0; i < triggers.length; i++){
            if (triggers[i].getAsBoolean()){
                binds[i].run();
            }
        }
    }
    public SystemState getStatus() {
        return state;
    }

}
