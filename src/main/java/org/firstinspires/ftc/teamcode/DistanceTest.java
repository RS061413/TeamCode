package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Config2;
import org.firstinspires.ftc.teamcode.mechanisms.ConfigDistance;

@TeleOp
public class DistanceTest extends OpMode {
    ConfigDistance config = new ConfigDistance();

    double distance;
    @Override
    public void init() {
        config.init(hardwareMap);
    }

    @Override
    public void loop() {
    if(distance<10);
    telemetry.addLine("TOO CLOSE!");
    telemetry.addData("Distance", config.getDistance());
    }
}
