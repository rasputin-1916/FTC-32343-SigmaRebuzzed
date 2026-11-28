package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.geometry.Translation2d;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class Constants {

    public static final class driveConstants {

        public static final String frontLeftMotorID = "fl";
        public static final String frontRightMotorID = "fr";
        public static final String backLeftMotorID = "bl";
        public static final String backRightMotorID = "br";

        public static final double maxAutoDriveSpeed = 0.3;
        public static final double maxAutoRotationSpeed = 0.3;

        public static class driveConfigs {
            public static double drivekP = 0.15;
            public static double drivekI = 0.12;
            public static double drivekD = 0.01;
            public static double driveTolerance = 1;

            public static double rotationkP = 0.02;
            public static double rotationkI = 0.01;
            public static double rotationkD = 0.0005;
            public static double rotationTolerance = 4;
        }
    }

    public static final class odometryConstants {
        public static final String pinpointID = "pinpoint";
        public static final double trackwidth = 11 + (3.0/8.0);
        public static final double xOffset = -5.629;
        //5.618110
        public static final double yOffset = -5.783;
        //-5.779771
        public static final double ticksPerRev = 2000.0;
        public static final double wheelDiameter = 1.88976;
        public static final double distancePerPulse = (Math.PI * wheelDiameter * ticksPerRev);

    }

    public static final class intakeConstants {
        public static final String intakeID = "intake";
        public static final double flowerStartPosition = 0.45;
        public static final double flowerUpPosition = 0.50;
        public static final double flowerDownPosition = 0.825;
    }

    public static final class transferConstants {
        public static final String transferMotorID = "transferFirst";
        public static final String transferServoID = "transferSecond";
        public static final String servoAnalogID = "transferAnalog";

        //in motor rotations
        public static final double minMotorPos = 0.00;
        public static final double maxMotorPos = 2.20;
        public static final double minServoPos = 0.60;
        public static final double maxServoPos = 2.00;

        public static final double motorkP = 1.5;
        public static final double motorkI = 0.05;
        public static final double motorkD = 0.02;
        public static final double motorTolerance = 0.05;

        public static final double motorkS = 0.0;
        public static final double motorkV = 0.0;
        public static final double motorkG = 0.1;

        public static final double servokP = 1.0;
        public static final double servokI = 0.0;
        public static final double servokD = 0.0;
        public static final double servoTolerance = 0.05;

        public static final double pollenSize = 0.18;
        public static final double nectarSize = 0.25;

        public static final double waitScalar = 0.75;
        public static final double waitConstant = 0.20;
    }

    public static final class shooterConstants {
        public static final String shooterMotorID = "shooter";
        public static final String compressionServoID = "compression";
        public static final String hoodServoID = "hood";

        public static final double compressionMax = 0.02;
        public static final double compressionMin = 0.24;

        public static double maxSpeed = 1.0;

        /*
        y=-0.000200883x^{4}+0.0271155x^{3}-0.966798x^{2}+10.92677x+1925.79097 - pollen
        y=-0.00027068x^{4}+0.0390761x^{3}-1.50734x^{2}+18.09792x+2175.24861 - nectar
         */

        @Config
        public static class shooterConfigs {
            public static double shooterkP = 0.0004;
            public static double shooterkI = 0.0002;
            public static double shooterkD = 0.00002;
            public static double shooterkS = 0.002;
            public static double shooterkV = 0.00019;

        }
    }

    public static final class turretConstants {
        public static final String turretID = "turret";
        public static final double turretTolerance = 0.5;
        public static final double turretMaxSpeed = 1.0;
        public static final double turretOffset = 90.0;

        @Config
        public static class turretConfigs {
            public static double turretkP = 0.015;
            public static double turretkI = 0.008;
            public static double turretkD = 0.0005;
            public static double turretkF = 0.0;
        }
    }

    public static final class clampConstants {
        public static final String frontClampID = "frontCornerServo";
        public static final String backClampID = "backCornerServo";
        public static final double closedFrontPosition = 0.4;
        public static final double openFrontPosition = 0.75;
        public static final double closedBackPosition = 0.65;
        public static final double openBackPosition = 1.0;
    }

    public static final class targetingConstants {
        public static final Translation2d positiveYBlueGoal = new Translation2d(-12.0, 16.0);
        public static final Translation2d negativeYBlueGoal = new Translation2d(-12.0, -16.0);
        public static final Translation2d positiveYRedGoal = new Translation2d(12.0, 16.0);
        public static final Translation2d negativeYRedGoal = new Translation2d(12.0, -16.0);

        public static final Pose2D startBlue = new Pose2D(DistanceUnit.INCH, 17.0, 62.0, AngleUnit.DEGREES, 0.0);
        public static final Pose2D offWallBlue = new Pose2D(DistanceUnit.INCH, 17.0, 56.0, AngleUnit.DEGREES, 0.0);
        public static final Pose2D oppoWallBlue  = new Pose2D(DistanceUnit.INCH, 17.0, 35.0, AngleUnit.DEGREES, 0.0);

        public static final Pose2D flower1OutBlue = new Pose2D(DistanceUnit.INCH, 48.0, 21.0, AngleUnit.DEGREES, -45.0);
        public static final Pose2D flower1InBlue = new Pose2D(DistanceUnit.INCH, 56.0, 21.0, AngleUnit.DEGREES, 90.0);
        public static final Pose2D flower2OutBlue = new Pose2D(DistanceUnit.INCH, 23.0, -49.0, AngleUnit.DEGREES, 180.0);
        public static final Pose2D flower2InBlue = new Pose2D(DistanceUnit.INCH, 23.0, -57.0, AngleUnit.DEGREES, 180.0);
        public static final Pose2D parkBlue = new Pose2D(DistanceUnit.INCH, 56.0, -39.0, AngleUnit.DEGREES, 0.0);


    }

    /*
    Team #####
    Avg. Pollen Scored
    Avg. Nectar Scored
    Accuracy
        good shots attempted is aura, increasing accuracy over comp = good, sub 50% or decreasing is bad
    Avg. Shots Blocked
        worth as much as nectar shots, tiebreaker goes to blocks
    Auto Compatibility
        +1 tip for opposite side 4 shots in
        +2 tips per extra tip in auto with us
     */

}
