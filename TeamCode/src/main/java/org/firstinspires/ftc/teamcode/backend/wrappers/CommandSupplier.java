package org.firstinspires.ftc.teamcode.backend.wrappers;

import com.pedropathing.ivy.Command;

@FunctionalInterface
public interface CommandSupplier {
    Command generate();
}
