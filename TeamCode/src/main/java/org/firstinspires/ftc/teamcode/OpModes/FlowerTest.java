package org.firstinspires.ftc.teamcode.OpModes;

import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;

@TeleOp (name="Flower Test", group="Teleop")
public class FlowerTest extends LinearOpMode {

    Intake s_Intake;
    GamepadEx driver;
    MultipleTelemetry m_Telemetry;
    @Override
    public void runOpMode() throws InterruptedException {

        driver = new GamepadEx(gamepad1);

        s_Intake = new Intake(hardwareMap);

        m_Telemetry = new MultipleTelemetry(telemetry);

        double flowerPosition = 0.5;

        waitForStart();

        while(opModeIsActive()) {

            driver.readButtons();
            
            if (driver.wasJustPressed(GamepadKeys.Button.A)) {
                flowerPosition = Constants.intakeConstants.flowerStartPosition;
            }

            if (driver.wasJustPressed(GamepadKeys.Button.B)) {
                flowerPosition = Constants.intakeConstants.flowerUpPosition;
            }

            if (driver.wasJustPressed(GamepadKeys.Button.Y)) {
                flowerPosition = Constants.intakeConstants.flowerDownPosition;
            }

            s_Intake.setFlowerMech(flowerPosition);

            m_Telemetry.addData("Flower Pos", flowerPosition);
            m_Telemetry.update();

        }

    }
}
