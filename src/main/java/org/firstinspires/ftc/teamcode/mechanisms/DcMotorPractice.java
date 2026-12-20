package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp
public class DcMotorPractice extends OpMode {
    Config2 config2 = new Config2();
    @Override
    public void init() {
        config2.init(hardwareMap);
    }

    @Override
    public void loop() {
        if(config2.TouchSensorPressed()) {
            config2.setMotorSpeed(0.5);
        }
        config2.setMotorSpeed(0.5);

        if(gamepad1.a) {
            config2.setMotorZeroBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }
        else if(gamepad1.b) {
            config2.setMotorZeroBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        }

        telemetry.addData("Motor Revs", config2.getMotorRevs());
    }
}
/*/ for gamepad
double motorSpeed = gamepad1.left_stick_y;
config2.setMotorSpeed(motorSpeed);
 */