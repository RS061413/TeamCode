package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous
public class Auto extends LinearOpMode {

    private DcMotor flm = null;
    private DcMotor frm = null;
    private DcMotor blm = null;
    private DcMotor brm = null;

    @Override
    public void runOpMode() {
        flm = hardwareMap.get(DcMotor.class, "flm");
        frm = hardwareMap.get(DcMotor.class, "frm");
        blm = hardwareMap.get(DcMotor.class, "blm");
        brm = hardwareMap.get(DcMotor.class, "brm");

        // Confirmed motor directions for driving forward
        frm.setDirection(DcMotor.Direction.FORWARD);
        brm.setDirection(DcMotor.Direction.REVERSE);
        flm.setDirection(DcMotor.Direction.REVERSE);
        blm.setDirection(DcMotor.Direction.REVERSE);

        flm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        blm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        brm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();


        waitForStart();

        // 1. Drive Forward
        setDrivePower(0.5, 0.5, 0.5, 0.5);
        sleep(1500);

        // 2. Drive Backward
        setDrivePower(-0.5, -0.5, -0.5, -0.5);
        sleep(1500);

        // 3. Drive Forward again
        setDrivePower(0.5, 0.5, 0.5, 0.5);
        sleep(1500);

        // 4. Stop
        setDrivePower(0, 0, 0, 0);
    }

    private void setDrivePower(double fl, double fr, double bl, double br) {
        flm.setPower(fl);
        frm.setPower(fr);
        blm.setPower(bl);
        brm.setPower(br);
    }
}