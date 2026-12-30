package org.firstinspires.ftc.teamcode.backend.wrappers;

import com.pedropathing.math.Pose;
import com.pedropathing.paths.curves.Curve;
import com.pedropathing.paths.curves.Line;
import com.pedropathing.paths.curves.bezier.BezierCurve;

import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface Curver{
    Curver line = (Pose... poses) -> new Line(poses[0], poses[1]);
    Curver bezier = BezierCurve::through;
    Curve make(Pose... poses);
}