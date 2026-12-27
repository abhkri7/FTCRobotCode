package org.firstinspires.ftc.teamcode.backend.commons;
import android.util.Pair;

public class FTCMath {
    enum Origin {
        FIELD_CENTER(0,0),
        BLUEPOV_RCORNER(-72, 72),
        BLUEPOV_LCORNER(72,72),
        REDPOV_RCORNER(-72, -72),
        REDPOV_LCORNER(72,-72);

        final double x, y;
        Origin(double px, double py){
            this.x = px;
            this.y = py;
        }
    }

    // 2D Calculations
    static Pair<Double, Double> translate2D(double x, double y, Origin from, Origin to){
        return new Pair<Double, Double>(to.x - from.x + x, to.y - from.y + y);
    }
    static Pair<Double, Double> translate2D(double x, double y, double dX, double dY){
        return new Pair<Double, Double>(x + dX, y + dY);
    }
    static Pair<Double, Double> rotatePoint2D(double x, double y, Origin origin, double angleDeg){
        double angleRad = Math.toRadians(angleDeg);
        double cosine = Math.cos(angleDeg);
        double sine = Math.sin(angleDeg);
        x -= origin.x;
        y -= origin.y;
        return new Pair<Double, Double>((x * cosine - y * sine) + origin.x, // Rotation of X coordinate
                                        (x * sine + y * cosine) + origin.y); // Rotation of Y coordinate
    }
    static double findAngle2D(double fromX, double fromY, double toX, double toY){
        return Math.atan2(toY - fromY, toX - fromX);
    }
    static double distance2D(double fromX, double fromY, double toX, double toY){
        double distX = toX - fromX;
        double distY = toY - fromY;
        return Math.sqrt(distX * distX + distY * distY);
    }

    // 3D Calculations
    static double[] translatePoint3D(double[] point, double[] offset){
        return new double[]{point[0] + offset[0], point[1] + offset[1], point[2] + offset[2]};
    }
    static double distance3D(double fromX, double fromY, double fromZ, double toX, double toY, double toZ){
        double distX = toX - fromX;
        double distY = toY - fromY;
        double distZ = toZ - fromZ;
        return Math.sqrt(distX * distX + distY * distY + distZ * distZ);
    }

}
