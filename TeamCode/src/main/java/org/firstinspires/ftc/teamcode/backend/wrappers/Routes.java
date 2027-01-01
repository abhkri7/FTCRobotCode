package org.firstinspires.ftc.teamcode.backend.wrappers;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.AtomicPath;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.curves.Curve;
import com.pedropathing.paths.interpolator.Interpolator;
import com.pedropathing.paths.interpolator.PiecewiseInterpolator;

import java.util.ArrayList;
import java.util.function.DoubleSupplier;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class Routes {
    static Function<Route, Command> botDriver;
    static DoubleSupplier completionSupplier;
    private static Route route(Curver curver, Pose... poses) {
        return new Route(curver.make(poses), poses[0], poses[poses.length - 1]);
    }

    public static void setRouter(Function<Route, Command> driver){
        botDriver = driver;
    }
    public static void setCompletionSupplier(DoubleSupplier completion){
        completionSupplier = completion;
    }

    public static Route form(Pose... poses) {
        // Forms a line if two poses given, makes  bezier if more
        return route(poses.length == 2? Curver.line : Curver.bezier, poses);
    }
    public static class Route {
        private final Pose start, end;
        private final ArrayList<Double> tValues = new ArrayList<>();
        private final ArrayList<Command> actions = new ArrayList<>();
        public Path currentPath;

        private Route(Curve curve, Pose startPose, Pose endPose){
            start = startPose;
            end = endPose;

            currentPath = new AtomicPath(curve);
        }

        // Orientation Functions
        public Route orientDifference(){
            currentPath = currentPath.linear(start, end);
            return this;
        }
        public Route orient(Pose startPose, Pose endPose){
            currentPath = currentPath.linear(startPose, endPose);
            return this;
        }
        public Route tangent(){
            currentPath = currentPath.tangent();
            return this;
        }
        public Route constant(double headingDeg){
            currentPath = currentPath.constant(Math.toRadians(headingDeg));
            return this;
        }
        public Route pieced(UnaryOperator<PiecewiseInterpolator> interpTuner){
            // Creates a new piecewise interpolator, applies the user's modifications,
            // then plugs it into the path
            currentPath = currentPath.heading(interpTuner.apply(Interpolator.piecewise()));
            return this;
        }
        public Route face(Pose point){
            currentPath = currentPath.facingPoint(point);
            return this;
        }

        // Event Handling
        public Route put(double tValue, Command bind){
            tValues.add(tValue);
            actions.add(bind);
            return this;
        }
        private Command generateBindCommand(double tValue, Command binding){
            return sequential(waitUntil(() -> completionSupplier.getAsDouble() > tValue), binding);
        }
        public Command cmd(double timeoutSecs){
            // Free Unused Memory
            tValues.trimToSize();
            actions.trimToSize();

            ArrayList<Command> generatedCommands = new ArrayList<>();
            generatedCommands.add(botDriver.apply(this));
            for (int i = 0; i < tValues.size(); i++){
                generatedCommands.add(generateBindCommand(tValues.get(i), actions.get(i)));
            }
            generatedCommands.trimToSize();
            return deadline(waitMs(timeoutSecs * 1000), generatedCommands.toArray(new Command[0]));
        };
    }
}
