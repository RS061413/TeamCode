package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous
public class TESTERRR extends LinearOpMode {

    private DcMotor flm;
    private DcMotor frm;
    private DcMotor blm;
    private DcMotor brm;

    @Override
    public void runOpMode() {
        flm = hardwareMap.get(DcMotor.class, "flm");
        frm = hardwareMap.get(DcMotor.class, "frm");
        blm = hardwareMap.get(DcMotor.class, "blm");
        brm = hardwareMap.get(DcMotor.class, "brm");

        // Set directions so all motors spin forward when given positive power
        frm.setDirection(DcMotor.Direction.FORWARD);
        brm.setDirection(DcMotor.Direction.REVERSE);
        flm.setDirection(DcMotor.Direction.REVERSE);
        blm.setDirection(DcMotor.Direction.REVERSE);

        telemetry.addData("Status", "Initialized. Put robot on blocks before starting!");
        telemetry.update();

        waitForStart();

        // Test each motor 1-by-1 to verify port mapping and direction
        telemetry.addData("Testing", "Front Left Motor (flm)");
        telemetry.update();
        flm.setPower(0.5);
        sleep(2000);
        flm.setPower(0.0);
        sleep(500);

        telemetry.addData("Testing", "Front Right Motor (frm)");
        telemetry.update();
        frm.setPower(0.5);
        sleep(2000);
        frm.setPower(0.0);
        sleep(500);

        telemetry.addData("Testing", "Back Left Motor (blm)");
        telemetry.update();
        blm.setPower(0.5);
        sleep(2000);
        blm.setPower(0.0);
        sleep(500);

        telemetry.addData("Testing", "Back Right Motor (brm)");
        telemetry.update();
        brm.setPower(0.5);
        sleep(2000);
        brm.setPower(0.0);

        telemetry.addData("Status", "Test Complete");
        telemetry.update();
    }
}
