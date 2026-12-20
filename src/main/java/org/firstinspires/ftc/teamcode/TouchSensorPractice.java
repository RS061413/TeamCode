package org.firstinspires.ftc.teamcode;

import android.icu.text.StringPrepParseException;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Config1;
@TeleOp
public class TouchSensorPractice extends OpMode {
    Config1 config = new Config1();

    @Override
    public void init() {
        config.init(hardwareMap);
    }

    @Override
    public void loop() {
        String touchSensorState = "not pressed";
        if (config.TouchSensorPressed()) {
            touchSensorState = "pressed!";
        }
        telemetry.addData("Touch Sensor State", config.TouchSensorPressed());
        telemetry.update();

    }
}

