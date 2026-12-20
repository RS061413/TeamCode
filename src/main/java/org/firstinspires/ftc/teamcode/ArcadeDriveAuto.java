package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "ArcadeDriveAuto", group = "BIOBUZZ")
public class ArcadeDriveAuto extends LinearOpMode {

    // ---- Shooter / servo settings ----
    private static final double SHOOTER_POWER = 0.55;
    private static final double SERVO_POWER = 1.0;
    private static final int CYCLES = 7;
    private static final long CYCLE_MS = 3000;                  // time between shots
    private static final long SERVO_ON_MS = 350;                // how long the servo runs
    private static final long SERVO_OFF_MS = CYCLE_MS - SERVO_ON_MS;

    // ---- Drive settings ----
    private static final double TICKS_PER_REV = 100;       // motor encoder ticks per wheel rotation
    private static final double WHEEL_DIAMETER_IN = 3.78;  // 96 mm mecanum wheel = 3.78 in
    private static final double STRAFE_MULTIPLIER = 1.15;  // strafing covers less ground per tick; calibrate this

    private static final double TICKS_PER_INCH =
            TICKS_PER_REV / (Math.PI * WHEEL_DIAMETER_IN);

    private ArcadeDrive robot = new ArcadeDrive();
    private ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);
        robot.resetDriveEncoders();

        telemetry.addData("Status", "Initialized. Waiting for start.");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            // 1. Shoot 7 cycles
            shootCycles();

            // 2. Drive backward 2 inches at 0.5 speed (negative inches = backward)
            driveInches(0.5, -2.0, 3.0);
        }

        robot.stop();
    }

    private void shootCycles() {
        robot.setShooterPower(SHOOTER_POWER);
        sleep(1000); // Let flywheel spin up before the first shot

        for (int i = 0; i < CYCLES && opModeIsActive(); i++) {
            telemetry.addData("Status", "Shooting cycle %d of %d", i + 1, CYCLES);
            telemetry.update();

            robot.setServoPower(SERVO_POWER);
            sleep(SERVO_ON_MS);

            robot.setServoPower(0);
            sleep(SERVO_OFF_MS);
        }

        robot.setShooterPower(0);
    }

    private void driveInches(double speed, double inches, double timeoutSeconds) {
        double targetTicks = Math.abs(inches) * TICKS_PER_INCH;
        double direction = inches >= 0 ? 1.0 : -1.0;

        robot.resetDriveEncoders();
        runtime.reset();
        robot.drive(direction, 0, 0, Math.abs(speed));

        while (opModeIsActive()
                && runtime.seconds() < timeoutSeconds
                && robot.getAverageDrivePosition() < targetTicks) {
            telemetry.addData("Driving", "Target: %.0f | Current: %.0f | Time: %.1fs",
                    targetTicks, robot.getAverageDrivePosition(), runtime.seconds());
            telemetry.update();
        }

        robot.drive(0, 0, 0, 0);
    }

    private void strafeInches(double speed, double inches, double timeoutSeconds) {
        // Positive inches = strafe right, negative inches = strafe left
        double targetTicks = Math.abs(inches) * TICKS_PER_INCH * STRAFE_MULTIPLIER;
        double direction = inches >= 0 ? 1.0 : -1.0;

        robot.resetDriveEncoders();
        runtime.reset();
        robot.drive(0, direction, 0, Math.abs(speed));

        while (opModeIsActive()
                && runtime.seconds() < timeoutSeconds
                && robot.getAverageDrivePosition() < targetTicks) {
            telemetry.addData("Strafing", "Target: %.0f | Current: %.0f | Time: %.1fs",
                    targetTicks, robot.getAverageDrivePosition(), runtime.seconds());
            telemetry.update();
        }

        robot.drive(0, 0, 0, 0);
    }
}