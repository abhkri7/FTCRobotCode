package org.firstinspires.ftc.teamcode.backend.commons;

public class FTCMath {
    public enum Origin {
        FIELD_CENTER(0,0),
        BLUEPOV_RCORNER(-72, 72),
        BLUEPOV_LCORNER(72,72),
        REDPOV_RCORNER(-72, -72),
        REDPOV_LCORNER(72,-72),
        MISCELLANEOUS(0,0);

        final double x, y;
        Origin(double px, double py){
            this.x = px;
            this.y = py;
        }
    }
    // 2D Calculations
    public static double[] translate2D(double x, double y, Origin from, Origin to){
        return new double[]{to.x - from.x + x, to.y - from.y + y};
    }
    public static double[] translate2D(double x, double y, double dX, double dY){
        return new double[]{x + dX, y + dY};
    }
    public static double[] rotatePoint2D(double x, double y, Origin origin, double angleRad){
        double cosine = Math.cos(angleRad);
        double sine = Math.sin(angleRad);
        x -= origin.x;
        y -= origin.y;
        return new double[]{
                (x * cosine - y * sine) + origin.x, // Rotation of X coordinate
                (x * sine + y * cosine) + origin.y  // Rotation of Y coordinate
        };
    }

    public static double findAngle2D(double fromX, double fromY, double toX, double toY){
        return Math.atan2(toY - fromY, toX - fromX);
    }
    public static double distance2D(double fromX, double fromY, double toX, double toY){
        double distX = toX - fromX;
        double distY = toY - fromY;
        return Math.sqrt(distX * distX + distY * distY);
    }

    // 3D Calculations
    public static double[] translatePoint3D(double[] point, double[] offset){
        return new double[]{point[0] + offset[0], point[1] + offset[1], point[2] + offset[2]};
    }
    public static double distance3D(double fromX, double fromY, double fromZ, double toX, double toY, double toZ){
        double distX = toX - fromX;
        double distY = toY - fromY;
        double distZ = toZ - fromZ;
        return Math.sqrt(distX * distX + distY * distY + distZ * distZ);
    }

}
