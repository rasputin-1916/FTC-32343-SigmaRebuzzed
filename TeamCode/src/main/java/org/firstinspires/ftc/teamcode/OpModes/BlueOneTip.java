package org.firstinspires.ftc.teamcode.OpModes;


import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Commands.AutoDrive;
import org.firstinspires.ftc.teamcode.Commands.AutoShoot;
import org.firstinspires.ftc.teamcode.Commands.CalculateShot;
import org.firstinspires.ftc.teamcode.Commands.GamePieceQueue;
import org.firstinspires.ftc.teamcode.Commands.IncrementLift;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.ClampServos;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Odometry;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.Util.MathUtil;

import java.util.ArrayList;

@Autonomous(name="AUTO: STRAIGHT PIPE", group="Auto")
public class BlueOneTip extends LinearOpMode {

    Drivetrain s_Drive;
    Odometry s_Odometry;
    Shooter s_Shooter;
    Transfer s_Transfer;
    Turret s_Turret;
    Intake s_Intake;
    ClampServos s_Clamp;


    MultipleTelemetry m_Telemetry;
    IncrementLift m_Lift;
    CalculateShot m_Aim;
    AutoDrive m_Drive;
    AutoShoot m_Shoot;


    int phase;
    double startTimestamp, teleopTimestamp;
    boolean driveIsInit, shootIsInit;

    @Override
    public void runOpMode() throws InterruptedException {


        s_Odometry = new Odometry(hardwareMap);
        s_Drive = new Drivetrain(hardwareMap);
        s_Shooter = new Shooter(hardwareMap);
        s_Transfer = new Transfer(hardwareMap);
        s_Turret = new Turret(hardwareMap, s_Drive, s_Odometry);
        s_Intake = new Intake(hardwareMap);
        s_Clamp = new ClampServos(hardwareMap);

        m_Telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        m_Lift = new IncrementLift(s_Transfer);
        m_Aim = new CalculateShot(
                s_Shooter,
                s_Turret,
                s_Odometry,
                false,
                () -> true,
                () -> false);
        m_Drive = new AutoDrive(s_Drive, s_Odometry, m_Telemetry);
        m_Shoot = new AutoShoot(m_Lift, s_Shooter);

        s_Clamp.setFrontCornerServo(Constants.clampConstants.closedFrontPosition);
        s_Clamp.setBackCornerServo(Constants.clampConstants.closedBackPosition);

        s_Intake.setFlowerMech(Constants.intakeConstants.flowerStartPosition);
        s_Intake.setIntakeMotor(0);

        phase = 0;
        startTimestamp = getRuntime();
        teleopTimestamp = getRuntime();
        driveIsInit = false;
        shootIsInit = false;

        s_Shooter.setCompression(1);

        s_Odometry.setNewPosition(Constants.targetingConstants.startBlue);

        waitForStart();

        startTimestamp = getRuntime();

        while (opModeIsActive()) {

            s_Clamp.setFrontCornerServo(Constants.clampConstants.openFrontPosition);
            s_Clamp.setBackCornerServo(Constants.clampConstants.openBackPosition);

            if (getRuntime() > startTimestamp + 3) {

                s_Intake.setFlowerMech(Constants.intakeConstants.flowerUpPosition);

                s_Odometry.periodic();
                s_Shooter.periodic();
                s_Turret.periodic();
                s_Transfer.periodic();
                s_Drive.periodic();


                m_Aim.run();
                s_Shooter.runShooter();
                s_Intake.intake();
                s_Intake.setIntakeMotor(1.0);
                s_Shooter.setCompression(0);

                switch (phase) {
                    case 0:
                        if (!driveIsInit) {
                            m_Drive.init();
                            driveIsInit = true;
                        } else {
                            m_Drive.run(Constants.targetingConstants.offWallBlue,
                                    Constants.driveConstants.maxAutoDriveSpeed,
                                    Constants.driveConstants.maxAutoRotationSpeed,
                                    m_Telemetry);
                            if (m_Drive.isFinished()) {
                                driveIsInit = false;
                                phase++;
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (!shootIsInit) {
                            m_Shoot.init();
                            shootIsInit = true;
                        } else {
                            m_Shoot.run();
                            if (m_Shoot.isFinished()) {
                                shootIsInit = false;
                                phase++;
                                break;
                            }
                        }
                        break;
                    case 2:
                        if (!driveIsInit) {
                            m_Drive.init();
                            driveIsInit = true;
                        } else {
                            m_Drive.run(Constants.targetingConstants.flower1OutBlue,
                                    Constants.driveConstants.maxAutoDriveSpeed,
                                    Constants.driveConstants.maxAutoRotationSpeed,
                                    m_Telemetry);
                            if (m_Drive.isFinished()) {
                                driveIsInit = false;
                                teleopTimestamp = getRuntime();
                                phase++;
                                break;
                            }
                        }
                        break;
//                    case 3:
//                        if (!driveIsInit) {
//                            m_Drive.init();
//                            driveIsInit = true;
//                        } else {
//                            m_Drive.run(Constants.targetingConstants.flower1InBlue,
//                                    Constants.driveConstants.maxAutoDriveSpeed,
//                                    Constants.driveConstants.maxAutoRotationSpeed,
//                                    m_Telemetry);
//                            if (m_Drive.isFinished() && getRuntime() > teleopTimestamp + 3) {
//                                driveIsInit = false;
//                                phase++;
//                                break;
//                            }
//                        }
//                        break;
//                    case 4:
//                        if (!driveIsInit) {
//                            m_Drive.init();
//                            driveIsInit = true;
//                        } else {
//                            m_Drive.run(Constants.targetingConstants.flower1OutBlue,
//                                    Constants.driveConstants.maxAutoDriveSpeed,
//                                    Constants.driveConstants.maxAutoRotationSpeed,
//                                    m_Telemetry);
//                            if (m_Drive.isFinished()) {
//                                driveIsInit = false;
//                                teleopTimestamp = getRuntime();
//                                phase++;
//                                break;
//                            }
//                        }
//                        break;
//                    case 5:
//                        if (!driveIsInit) {
//                            m_Drive.init();
//                            driveIsInit = true;
//                        } else {
//                            m_Drive.run(Constants.targetingConstants.flower2OutBlue,
//                                    Constants.driveConstants.maxAutoDriveSpeed,
//                                    Constants.driveConstants.maxAutoRotationSpeed,
//                                    m_Telemetry);
//                            if (m_Drive.isFinished()) {
//                                driveIsInit = false;
//                                teleopTimestamp = getRuntime();
//                                phase++;
//                                break;
//                            }
//                        }
//                        break;
//                    case 6:
//                        if (!shootIsInit) {
//                            m_Shoot.init();
//                            shootIsInit = true;
//                        } else {
//                            m_Shoot.run();
//                            if (m_Shoot.isFinished()) {
//                                shootIsInit = false;
//                                phase++;
//                                break;
//                            }
//                            break;
//                        }
//                    case 7:
//                        if (!driveIsInit) {
//                            m_Drive.init();
//                            driveIsInit = true;
//                        } else {
//                            m_Drive.run(Constants.targetingConstants.flower2InBlue,
//                                    Constants.driveConstants.maxAutoDriveSpeed,
//                                    Constants.driveConstants.maxAutoRotationSpeed,
//                                    m_Telemetry);
//                            if (m_Drive.isFinished() && getRuntime() > teleopTimestamp + 3) {
//                                driveIsInit = false;
//                                phase++;
//                                break;
//                            }
//                        }
//                        break;
//                    case 8:
//                        if (!driveIsInit) {
//                            m_Drive.init();
//                            driveIsInit = true;
//                        } else {
//                            m_Drive.run(Constants.targetingConstants.flower2OutBlue,
//                                    Constants.driveConstants.maxAutoDriveSpeed,
//                                    Constants.driveConstants.maxAutoRotationSpeed,
//                                    m_Telemetry);
//                            if (m_Drive.isFinished()) {
//                                driveIsInit = false;
//                                teleopTimestamp = getRuntime();
//                                phase++;
//                                break;
//                            }
//                        }
//                        break;
//                    case 9:
//                        if (!shootIsInit) {
//                            m_Shoot.init();
//                            shootIsInit = true;
//                        } else {
//                            m_Shoot.run();
//                            if (m_Shoot.isFinished()) {
//                                shootIsInit = false;
//                                phase++;
//                                break;
//                            }
//                            break;
//                        }
                    case 3:
                        if (!driveIsInit) {
                            m_Drive.init();
                            driveIsInit = true;
                        } else {
                            m_Drive.run(Constants.targetingConstants.parkBlue,
                                    Constants.driveConstants.maxAutoDriveSpeed,
                                    Constants.driveConstants.maxAutoRotationSpeed,
                                    m_Telemetry);
                            if (m_Drive.isFinished()) {
                                driveIsInit = false;
                                teleopTimestamp = getRuntime();
                                phase++;
                                break;
                            }
                        }
                        break;
                    case 4:
                        s_Drive.stop();
                        break;

                }

            } else {
                s_Turret.stopTurret();

            }

            m_Telemetry.addData("PHASE", phase);
            m_Telemetry.addData("DRIVEInit", driveIsInit);
            m_Telemetry.addData("SHOOTERInit", shootIsInit);

            m_Telemetry.addData("Shooter RPM", s_Shooter.getRPM());

            m_Telemetry.addData("Turret Angle", s_Turret.getAngleFR());
            m_Telemetry.addData("Turret Setpoint", s_Turret.getSetpointFR());

            m_Telemetry.addData("Transfer Motor Pos", s_Transfer.getMotorPosition());
            m_Telemetry.addData("Transfer Servo Pos", s_Transfer.getServoPosition());
            m_Telemetry.addData("Transfer: Motor Setpoint", s_Transfer.getMotorSetpoint());
            m_Telemetry.addData("Transfer: Servo Setpoint", s_Transfer.getServoSetpoint());


            m_Telemetry.addData("Drive Rotation", s_Drive.getHeading());
            m_Telemetry.addData("Odometry X:", s_Odometry.getX());
            m_Telemetry.addData("Odometry Y:", s_Odometry.getY());
            m_Telemetry.addData("Odometry Angle:", s_Odometry.getPosition().getHeading(AngleUnit.DEGREES));
            m_Telemetry.addData("Angular Velocity", s_Odometry.getAngularVelocity());

            m_Telemetry.update();

        }


    }

}
