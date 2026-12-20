package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Config2{
    private DigitalChannel touchSensor;
    private DcMotor motor;
    private double ticksPerRev;

    public void init(HardwareMap hwMap) {
        //Touch Sensor Code
        touchSensor = hwMap.get(DigitalChannel.class, "touch_sensor");
        touchSensor.setMode(DigitalChannel.Mode.INPUT);
        //Dc Motor code, CHANGE TO MOTOR NAME RIGHT UNDER HERE
        motor = hwMap.get(DcMotor.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        ticksPerRev = motor.getMotorType().getTicksPerRev();
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        //IF THE MOTOR IS BACKWARDS
        //motor.setDirection(DcMotorSimple.Direction.REVERSE);
        }

    public boolean TouchSensorPressed() {
        return !touchSensor.getState();
    }
    public boolean TouchSensorReleased() {
        return touchSensor.getState();
    }
    public void setMotorSpeed(double speed) {
        motor.setPower(speed);
    }
    public double getMotorRevs()  {
        return motor.getCurrentPosition() / ticksPerRev;
    }

    public void setMotorZeroBehavior(DcMotor.ZeroPowerBehavior zeroBehavior) {
        motor.setZeroPowerBehavior(zeroBehavior);
    }
}
