package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


@TeleOp
public class VariablePractice extends OpMode {
    @Override
    public void init() {
        int teamNumber = 23014;
        double MotorSpeed = 0.75;
        boolean clawClosed = true;
        String name = "Invincibles";
        int motorAngle = 57;


        telemetry.addData("Team Number", teamNumber);
        telemetry.addData("motor speed", MotorSpeed);
        telemetry.addData("clawClosed", clawClosed);
        telemetry.addData("Name", name);
        telemetry.addData("Motor Angle", motorAngle);
    }

    @Override
    public void loop() {

    }
}
