package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;

@TeleOp
public class CRFServo extends LinearOpMode {
    private CRServo crServo;

    @Override
    public void runOpMode() {
        crServo = hardwareMap.get(CRServo.class, "crf");
        crServo.setDirection(CRServo.Direction.FORWARD);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.right_bumper) {
                crServo.setPower(1.0);
            }

            telemetry.addData("servo status", crServo.getPower());
            telemetry.update();
        }
    }
}
