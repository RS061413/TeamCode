package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ArcadeDrive {
    private DcMotor flm, frm, blm, brm;
    private DcMotor intakeMotor;
    private DcMotor shooterMotor;
    private CRServo sideIntakeLeft;
    private CRServo sideIntakeRight;
    private CRServo crServo;

    private double flPower = 0, frPower = 0, blPower = 0, brPower = 0;

    public void init(HardwareMap hardwareMap) {
        flm = hardwareMap.get(DcMotor.class, "flm");
        frm = hardwareMap.get(DcMotor.class, "frm");
        blm = hardwareMap.get(DcMotor.class, "blm");
        brm = hardwareMap.get(DcMotor.class, "brm");

        flm.setDirection(DcMotorSimple.Direction.REVERSE);
        blm.setDirection(DcMotorSimple.Direction.REVERSE);
        frm.setDirection(DcMotorSimple.Direction.FORWARD);
        brm.setDirection(DcMotorSimple.Direction.FORWARD);

        flm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        blm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        brm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");
        shooterMotor = hardwareMap.get(DcMotor.class, "shooter_mechanism");
        sideIntakeLeft = hardwareMap.get(CRServo.class, "side_intake_left");
        sideIntakeRight = hardwareMap.get(CRServo.class, "side_intake_right");
        crServo = hardwareMap.get(CRServo.class, "crf");

        intakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        shooterMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        sideIntakeLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        sideIntakeRight.setDirection(DcMotorSimple.Direction.FORWARD);
        crServo.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void drive(double drive, double strafe, double spin, double throttle) {
        double rawFL = drive + strafe + spin;
        double rawFR = drive - strafe - spin;
        double rawBL = drive - strafe + spin;
        double rawBR = drive + strafe - spin;

        double max = Math.max(1.0, Math.max(Math.abs(rawFL),
                Math.max(Math.abs(rawFR), Math.max(Math.abs(rawBL), Math.abs(rawBR)))));

        flPower = (rawFL / max) * throttle;
        frPower = (rawFR / max) * throttle;
        blPower = (rawBL / max) * throttle;
        brPower = (rawBR / max) * throttle;

        flm.setPower(flPower);
        frm.setPower(frPower);
        blm.setPower(blPower);
        brm.setPower(brPower);
    }

    public void stop() {
        drive(0, 0, 0, 0);
        setIntakePower(0);
        setShooterPower(0);
        setSideIntakeLeftPower(0);
        setSideIntakeRightPower(0);
        setServoPower(0);
    }

    public void setIntakePower(double power) { intakeMotor.setPower(power); }
    public void setShooterPower(double power) { shooterMotor.setPower(power); }
    public void setSideIntakeLeftPower(double power) { sideIntakeLeft.setPower(power); }
    public void setSideIntakeRightPower(double power) { sideIntakeRight.setPower(power); }
    public void setServoPower(double power) { crServo.setPower(power); }

    public double getFlPower() { return flPower; }
    public double getFrPower() { return frPower; }
    public double getBlPower() { return blPower; }
    public double getBrPower() { return brPower; }
    public double getServoPower() { return crServo.getPower(); }

    public void resetDriveEncoders() {
        flm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        blm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        brm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        flm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        blm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        brm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public double getAverageDrivePosition() {
        return (Math.abs(flm.getCurrentPosition())
                + Math.abs(frm.getCurrentPosition())
                + Math.abs(blm.getCurrentPosition())
                + Math.abs(brm.getCurrentPosition())) / 4.0;
    }
}