package org.firstinspires.ftc.teamcode.backend.wrappers;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Command;

import java.util.function.Consumer;

public class Operation {
    Object task;
    Consumer<Object> func;

    public enum OpRunner{
        IVY_COMMAND((Object task) -> schedule((Command)task)),
        INSTANT_FUNCTION((Object task) -> ((Runnable)task).run());

        private final Consumer<Object> func;
        OpRunner(Consumer<Object> runner){
            this.func = runner;
        }
    }

    public Operation(Object task, OpRunner runner_preset) {
        this.task = task;
        this.func = runner_preset.func;
    }

    public Operation(Object task, Consumer<Object> custom_runner) {
        this.task = task;
        this.func = custom_runner;
    }
    public void run(){func.accept(task);
    }
}
