package org.firstinspires.ftc.teamcode.Commands;

import android.telephony.IccOpenLogicalChannelResponse;

import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Odometry;
import org.firstinspires.ftc.teamcode.Util.MathUtil;
import org.firstinspires.ftc.teamcode.Util.PIDController;

public class RedAutoDrive {
    Drivetrain s_drivetrain;
    Odometry s_Odometry;
    MultipleTelemetry m_Telemetry;
    PIDController xController,  yController, rotationController;
    double xError, yError, rError;
    double xOutput, yOutput, rOutput;
    boolean isFinished;
    double timestamp;

    public RedAutoDrive(Drivetrain s_drivetrain, Odometry s_Odometry, MultipleTelemetry m_Telemetry) {
        this.s_drivetrain = s_drivetrain;
        this.s_Odometry = s_Odometry;
        this.m_Telemetry = m_Telemetry;

        xController = new PIDController(Constants.driveConstants.driveConfigs.drivekP,
                Constants.driveConstants.driveConfigs.drivekI,
                Constants.driveConstants.driveConfigs.drivekD);
        yController = new PIDController(Constants.driveConstants.driveConfigs.drivekP,
                Constants.driveConstants.driveConfigs.drivekI,
                Constants.driveConstants.driveConfigs.drivekD);
        rotationController = new PIDController(Constants.driveConstants.driveConfigs.rotationkP,
                Constants.driveConstants.driveConfigs.rotationkI,
                Constants.driveConstants.driveConfigs.rotationkD);

        rotationController.enableContinuousInput(-180, 180);
    }

    public void init() {
        isFinished = false;
        timestamp = System.nanoTime();
    }
    public void run(Pose2D targetPose, double maxLinearSpeed, double maxRotSpeed, MultipleTelemetry m_telemetry) {

        isFinished = false;

        xError = targetPose.getX(DistanceUnit.INCH) - s_Odometry.getX();
        yError = targetPose.getY(DistanceUnit.INCH) - s_Odometry.getY();
        rError = targetPose.getHeading(AngleUnit.DEGREES) - s_Odometry.getRotation();

        xOutput = MathUtil.clamp(xController.calculate(s_Odometry.getX(), targetPose.getX(DistanceUnit.INCH)), -maxLinearSpeed, maxLinearSpeed);
        yOutput = MathUtil.clamp(yController.calculate(s_Odometry.getY(), targetPose.getY(DistanceUnit.INCH)), -maxLinearSpeed, maxLinearSpeed);
        rOutput = MathUtil.clamp(rotationController.calculate(s_Odometry.getRotation(), targetPose.getHeading(AngleUnit.DEGREES)), -maxRotSpeed, maxRotSpeed);


        s_drivetrain.drive(yOutput, xOutput , rOutput);

        if (Math.abs(xError) < Constants.driveConstants.driveConfigs.driveTolerance &&
                Math.abs(yError) < Constants.driveConstants.driveConfigs.driveTolerance &&
                (Math.abs(rError) < Constants.driveConstants.driveConfigs.rotationTolerance || Math.abs(rError) > 360 - Constants.driveConstants.driveConfigs.rotationTolerance)) {
            s_drivetrain.stop();
            isFinished = true;
        } else if (System.nanoTime() > timestamp + (10 * Math.pow(10, 9))) {
            s_drivetrain.stop();
            isFinished = true;
        }

        m_telemetry.addData("xOutput", xOutput);
        m_telemetry.addData("yOutput", yOutput);
        m_telemetry.addData("rOutput", rOutput);
    }

    public boolean isFinished() {
        return isFinished;
    }

}
