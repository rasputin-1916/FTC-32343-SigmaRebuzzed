package org.firstinspires.ftc.teamcode.OpModes;


import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Commands.AutoDrive;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Odometry;

@Autonomous(name="MoveTest", group="Auto")
public class MoveTest extends LinearOpMode {
    Drivetrain s_Drive;
    Odometry s_Odometry;
    MultipleTelemetry m_Telemetry;
    AutoDrive m_Drive;
    int phase;
    boolean isInit;


    @Override
    public void runOpMode() throws InterruptedException {
        s_Drive = new Drivetrain(hardwareMap);
        s_Odometry = new Odometry(hardwareMap);
        m_Telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        m_Drive = new AutoDrive(s_Drive, s_Odometry, m_Telemetry);
        phase = 0;
        isInit = false;

        waitForStart();

        s_Odometry.setNewPosition(new Pose2D(DistanceUnit.INCH, 0.0, 0.0, AngleUnit.DEGREES, 0));

        while (opModeIsActive()) {

            s_Drive.periodic();
            s_Odometry.periodic();

            m_Telemetry.addData("Odometry X:", s_Odometry.getX());
            m_Telemetry.addData("Odometry Y:", s_Odometry.getY());
            m_Telemetry.addData("Odometry Angle:", s_Odometry.getPosition().getHeading(AngleUnit.DEGREES));
            m_Telemetry.update();

            switch (phase) {
                case 0:
                    if (!isInit) {
                        m_Drive.init();
                        isInit = true;
                    } else {
                        m_Drive.run(new Pose2D(DistanceUnit.INCH, 24.0, 24.0, AngleUnit.DEGREES, 180),
                                Constants.driveConstants.maxAutoDriveSpeed,
                                Constants.driveConstants.maxAutoRotationSpeed,
                                m_Telemetry);
                        if (m_Drive.isFinished()) {
                            isInit = false;
                            phase++;
                            break;
                        }
                    }
                    break;
                case 1:
                    if (!isInit) {
                        m_Drive.init();
                        isInit = true;
                    } else {
                        m_Drive.run(new Pose2D(DistanceUnit.INCH, 48.0, 0, AngleUnit.DEGREES, -45),
                                Constants.driveConstants.maxAutoDriveSpeed,
                                Constants.driveConstants.maxAutoRotationSpeed,
                                m_Telemetry);
                        if (m_Drive.isFinished()) {
                            isInit = false;
                            phase++;
                            break;
                        }
                    }
                    break;
                case 2:
                    if (!isInit) {
                        m_Drive.init();
                        isInit = true;
                    } else {
                        m_Drive.run(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 45),
                                Constants.driveConstants.maxAutoDriveSpeed,
                                Constants.driveConstants.maxAutoRotationSpeed,
                                m_Telemetry);
                        if (m_Drive.isFinished()) {
                            isInit = false;
                            phase = 0;
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
