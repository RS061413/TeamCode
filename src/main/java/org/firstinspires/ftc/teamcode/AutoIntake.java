package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous
public class AutoIntake extends LinearOpMode {


    private DcMotor intakeMotor = null;



    @Override
    public void runOpMode() {

        intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");


        intakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);


        intakeMotor.setPower(0);


        telemetry.addData("Status", "Initialized. Ready for BIOBUZZ!");
        telemetry.update();


        waitForStart();

        if (opModeIsActive()) {


            telemetry.addData("Intake", "Running");
            telemetry.update();
            intakeMotor.setPower(2.0);




            sleep(10000);


            intakeMotor.setPower(0.0);
            telemetry.addData("Intake", "Stopped");
            telemetry.update();


            sleep(1000);
        }
    }
}
