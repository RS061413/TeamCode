package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ConfigServo;

@TeleOp
public class ServoExamples extends OpMode {
    ConfigServo config = new ConfigServo();
    double left_Trigger, right_Trigger;

    @Override
    public void init() {
        config.init(hardwareMap);
        left_Trigger = 0.0;
        right_Trigger = 0.0;
    }

    @Override
    public void loop() {
        left_Trigger = gamepad1.left_trigger;
        right_Trigger = gamepad1.right_trigger;

        config.setServoRot(right_Trigger);
        config.setServoPos(left_Trigger);
        if (gamepad1.a) {
            config.setServoPos(0);
        }
        else{
            config.setServoPos(1.0);
        }
        if (gamepad1.b) {
            config.setServoRot(1.0);
        }
        else{
            config.setServoRot(0);
        }
    }
}
