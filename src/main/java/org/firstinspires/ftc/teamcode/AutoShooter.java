package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous
public class AutoShooter extends LinearOpMode {


    private DcMotor shooterMotor = null;



    @Override
    public void runOpMode() {
        shooterMotor = hardwareMap.get(DcMotor.class, "shooter_mechanism");


        shooterMotor.setDirection(DcMotorSimple.Direction.FORWARD);


        shooterMotor.setPower(0);


        telemetry.addData("Status", "Initialized. Ready for BIOBUZZ!");
        telemetry.update();


        waitForStart();

        if (opModeIsActive()) {


            telemetry.addData("Shooter", "Running");
            telemetry.update();
            shooterMotor.setPower(0.3);




            sleep(10000);


            shooterMotor.setPower(0.0);
            telemetry.addData("Shooter", "Stopped");
            telemetry.update();


            sleep(1000);
        }
    }
}
