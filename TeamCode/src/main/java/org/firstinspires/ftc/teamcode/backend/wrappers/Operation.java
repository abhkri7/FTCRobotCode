package org.firstinspires.ftc.teamcode.backend.wrappers;

import java.util.function.Consumer;

public class Operation {
    Object action;
    Consumer<Object> function;
    public Operation(Object action, Consumer<Object> activationFunction) {
        this.action = action;
        this.function = activationFunction;
    }
    public void run() {
        this.function.accept(action);
    };
}