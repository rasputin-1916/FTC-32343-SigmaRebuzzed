package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Constants;

public class Intake {

    private CRServo leftServo, rightServo;
    private Servo flower;
    private DcMotorEx intake;
    public Intake(HardwareMap hardwaremap) {
        intake = hardwaremap.get(DcMotorEx.class, Constants.intakeConstants.intakeID);
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftServo = hardwaremap.get(CRServo.class, "leftServo");
        rightServo = hardwaremap.get(CRServo.class, "RightServo");

        flower = hardwaremap.get(Servo.class, "flower");

        leftServo.setDirection(DcMotorSimple.Direction.REVERSE);
        rightServo.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void setIntakeMotor(double speed) {
        intake.setPower(speed);
    }

    public void intake() {
        leftServo.setPower(1.0);
        rightServo.setPower(1.0);
    }

    public void outtake() {
        leftServo.setPower(-1.0);
        rightServo.setPower(-1.0);
    }

    public void stop() {
        leftServo.setPower(0.0);
        rightServo.setPower(0.0);
    }

    public void setFlowerMech(double newPosition) {
        flower.setPosition(newPosition);
    }
}
