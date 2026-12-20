package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Arcade Drive", group = "BIOBUZZ")
public class ArcadeDriveOpMode extends LinearOpMode {

    // ---- Driving ----
    private static final double DRIVE_SPEED = 1.00;   // always full speed
    private static final double DEADBAND = 0.05;      // tiny stick values count as zero
    private static final boolean INVERT_DRIVE = false;
    private static final boolean INVERT_STRAFE = false;
    private static final boolean INVERT_TURN = false;

    // ---- Shooter ----
    private static final double SHOOTER_MAX = 0.55;   // RT on controller 2 all the way = 53%

    private ArcadeDrive robot = new ArcadeDrive();

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);

        telemetry.addData("Status", "Initialized. Ready for BIOBUZZ!");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // ---- Driving ----
            double drive = deadband(-gamepad1.left_stick_y);
            double strafe = deadband(gamepad1.left_stick_x);
            double turn = deadband(gamepad1.right_stick_x);

            if (INVERT_DRIVE) drive = -drive;
            if (INVERT_STRAFE) strafe = -strafe;
            if (INVERT_TURN) turn = -turn;

            robot.drive(drive, strafe, turn, DRIVE_SPEED);

            // ---- Intake: RT forward, LT reverse ----
            double intakePower = gamepad1.right_trigger - gamepad1.left_trigger;
            robot.setIntakePower(intakePower);

            // ---- CR servo: R1 (right bumper) forward, L1 (left bumper) backward ----
            double servoPower = 0.0;
            if (gamepad1.right_bumper && !gamepad1.left_bumper) {
                servoPower = 1.0;
            } else if (gamepad1.left_bumper && !gamepad1.right_bumper) {
                servoPower = -1.0;
            }
            robot.setServoPower(servoPower);

            // ---- Side intakes: D-pad left / right ----
            double leftSidePower = gamepad1.dpad_left ? 1.0 : 0.0;
            double rightSidePower = gamepad1.dpad_right ? 1.0 : 0.0;
            robot.setSideIntakeLeftPower(leftSidePower);
            robot.setSideIntakeRightPower(rightSidePower);

            // ---- Shooter: controller 2 RT ----
            double shooterPower = gamepad2.right_trigger * SHOOTER_MAX;
            robot.setShooterPower(shooterPower);

            telemetry.addData("Status", "Running");
            telemetry.addData("Drive / Strafe / Turn", "%.2f / %.2f / %.2f", drive, strafe, turn);
            telemetry.addData("FL / FR", "%.2f / %.2f", robot.getFlPower(), robot.getFrPower());
            telemetry.addData("BL / BR", "%.2f / %.2f", robot.getBlPower(), robot.getBrPower());
            telemetry.addData("Intake Power", "%.2f", intakePower);
            telemetry.addData("Shooter Power (GP2)", "%.2f", shooterPower);
            telemetry.addData("CRServo Power", "%.2f", servoPower);
            telemetry.addData("Side Intakes (L / R)", "%.2f / %.2f", leftSidePower, rightSidePower);
            telemetry.update();
        }

        // Stop everything when TeleOp ends
        robot.stop();
    }

    private static double deadband(double value) {
        return Math.abs(value) < DEADBAND ? 0.0 : value;
    }
}