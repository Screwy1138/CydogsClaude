package org.firstinspires.ftc.teamcode.cydogs.trix;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.cydogs.trix.TrixHardware.Drive;

/**
 * Driver-control TeleOp for Trix.
 *
 * GAMEPAD 1 - DRIVING (robot-centric)
 *   Left stick ............ drive / strafe, slow and precise
 *   Right stick ........... drive / strafe, fast
 *   Right / left trigger .. turn right / left, fast
 *   Right / left bumper ... turn right / left, slow
 *
 * GAMEPAD 2 - MECHANISMS
 *   Triangle .............. launcher on
 *   Cross (X) ............. launcher off
 *   Right trigger (hold) .. intake in (roller + corner sweepers)
 *   Left trigger (hold) ... intake out (roller reversed, sweepers stopped)
 *   Right bumper (hold) ... windmill feeds toward the launcher
 *   Left bumper (hold) .... windmill runs backward
 */
@TeleOp(name = "Trix TeleOp", group = "Trix")
public class TrixTeleop extends LinearOpMode {

    /** How far a trigger must be pulled to count as "pressed" for the intake. */
    private static final double TRIGGER_PRESSED = 0.4;

    private TrixDrive drive;
    private TrixIntake intake;
    private TrixFeeder feeder;
    private TrixLauncher launcher;

    @Override
    public void runOpMode() {
        drive = new TrixDrive(hardwareMap);
        intake = new TrixIntake(hardwareMap);
        feeder = new TrixFeeder(hardwareMap);
        launcher = new TrixLauncher(hardwareMap);

        telemetry.addLine("Trix ready. Press START.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            driveRobot();
            controlLauncher();
            controlIntake();
            controlFeeder();
            showTelemetry();
        }

        drive.stop();
        intake.stop();
        feeder.stop();
        launcher.turnOff();
    }

    /** Gamepad 1: slow and fast driving combined, so the driver can use either or both. */
    private void driveRobot() {
        // Stick Y is negative when pushed forward, so flip it.
        double slowForward = deadZone(-gamepad1.left_stick_y) * Drive.SLOW_DRIVE_SPEED;
        double slowStrafe  = deadZone(gamepad1.left_stick_x) * Drive.SLOW_DRIVE_SPEED;

        double fastForward = curve(deadZone(-gamepad1.right_stick_y)) * Drive.FAST_DRIVE_SPEED;
        double fastStrafe  = curve(deadZone(gamepad1.right_stick_x)) * Drive.FAST_DRIVE_SPEED;

        double fastTurn = curve(deadZone(gamepad1.right_trigger - gamepad1.left_trigger)) * Drive.FAST_TURN_SPEED;

        double slowTurn = 0;
        if (gamepad1.right_bumper) {
            slowTurn = Drive.SLOW_TURN_SPEED;
        } else if (gamepad1.left_bumper) {
            slowTurn = -Drive.SLOW_TURN_SPEED;
        }

        drive.drive(slowForward + fastForward,
                    slowStrafe + fastStrafe,
                    slowTurn + fastTurn);
    }

    /** Gamepad 2: triangle turns the launcher on, cross turns it off. */
    private void controlLauncher() {
        if (gamepad2.triangle) {
            launcher.turnOn();
        } else if (gamepad2.cross) {
            launcher.turnOff();
        }
    }

    /** Gamepad 2: hold right trigger to intake, left trigger to spit out. */
    private void controlIntake() {
        if (gamepad2.right_trigger > TRIGGER_PRESSED) {
            intake.runIn();
        } else if (gamepad2.left_trigger > TRIGGER_PRESSED) {
            intake.runOut();
        } else {
            intake.stop();
        }
    }

    /** Gamepad 2: hold right bumper to feed, left bumper to run backward. */
    private void controlFeeder() {
        if (gamepad2.right_bumper) {
            feeder.feed();
        } else if (gamepad2.left_bumper) {
            feeder.runBackward();
        } else {
            feeder.stop();
        }
    }

    private void showTelemetry() {
        if (launcher.isOn()) {
            telemetry.addData("Launcher", "ON %s  %.0f / %.0f RPM",
                    launcher.isAtSpeed() ? "READY" : "spinning up",
                    launcher.getCurrentRpm(), launcher.getTargetRpm());
        } else {
            telemetry.addData("Launcher", "off  (%.0f RPM)", launcher.getCurrentRpm());
        }
        telemetry.addData("Intake", intake.getState());
        telemetry.addData("Feeder", feeder.getState());
        telemetry.addData("Front L / R", "%.2f / %.2f", drive.getFrontLeftPower(), drive.getFrontRightPower());
        telemetry.addData("Back  L / R", "%.2f / %.2f", drive.getBackLeftPower(), drive.getBackRightPower());
        telemetry.update();
    }

    /** Ignore tiny stick movements so the robot doesn't creep. */
    private static double deadZone(double value) {
        return Math.abs(value) < Drive.DEAD_ZONE ? 0 : value;
    }

    /**
     * Soften the fast controls: small movements stay gentle, full push is still full speed.
     * Mix of a cubic and a straight line, keeping the sign.
     */
    private static double curve(double value) {
        return 0.75 * value * value * value + 0.25 * value;
    }
}
