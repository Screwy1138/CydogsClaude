package org.firstinspires.ftc.teamcode.cydogs.trix;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * One place for every Trix hardware setting: config names, directions, powers and speeds.
 * Change a value here and every class that uses it picks up the change.
 *
 * Config names must match the Driver Station's active configuration exactly.
 */
public final class TrixHardware {
    private TrixHardware() {}

    // ------------------------------------------------------------------
    // Mecanum drive (Control Hub)
    // ------------------------------------------------------------------
    public static final class Drive {
        private Drive() {}

        public static final String FRONT_LEFT_NAME  = "FrontLeftWheel";
        public static final String FRONT_RIGHT_NAME = "FrontRightWheel";
        public static final String BACK_LEFT_NAME   = "BackLeftWheel";
        public static final String BACK_RIGHT_NAME  = "BackRightWheel";

        // Confirmed on the robot. BackRightWheel is reversed and the others are not;
        // unusual for mecanum, but correct for Trix. Re-check if a drive motor is replaced.
        public static final DcMotorSimple.Direction FRONT_LEFT_DIRECTION  = DcMotorSimple.Direction.FORWARD;
        public static final DcMotorSimple.Direction FRONT_RIGHT_DIRECTION = DcMotorSimple.Direction.FORWARD;
        public static final DcMotorSimple.Direction BACK_LEFT_DIRECTION   = DcMotorSimple.Direction.FORWARD;
        public static final DcMotorSimple.Direction BACK_RIGHT_DIRECTION  = DcMotorSimple.Direction.REVERSE;

        public static final DcMotor.ZeroPowerBehavior ZERO_POWER_BEHAVIOR = DcMotor.ZeroPowerBehavior.BRAKE;

        /** Stick or trigger values smaller than this are treated as zero. */
        public static final double DEAD_ZONE = 0.05;

        /** Left stick: slow, precise driving and strafing. */
        public static final double SLOW_DRIVE_SPEED = 0.40;
        /** Right stick: fast driving and strafing. */
        public static final double FAST_DRIVE_SPEED = 0.90;
        /** Bumpers: slow turning. */
        public static final double SLOW_TURN_SPEED = 0.30;
        /** Triggers: fast turning. */
        public static final double FAST_TURN_SPEED = 0.80;
    }

    // ------------------------------------------------------------------
    // Intake: front roller motor + two corner sweeper servos (Expansion Hub)
    // ------------------------------------------------------------------
    public static final class Intake {
        private Intake() {}

        public static final String ROLLER_NAME = "intake";
        public static final DcMotorSimple.Direction ROLLER_DIRECTION = DcMotorSimple.Direction.FORWARD;
        public static final DcMotor.ZeroPowerBehavior ROLLER_ZERO_POWER_BEHAVIOR = DcMotor.ZeroPowerBehavior.FLOAT;

        /** Roller power while pulling balls in. */
        public static final double ROLLER_IN_POWER = 0.90;
        /** Roller power while spitting balls out (positive number; the code makes it negative). */
        public static final double ROLLER_OUT_POWER = 0.50;

        // Corner sweeper wheels: sweep along the field edges and pull balls to the center intake.
        public static final String LEFT_SWEEPER_NAME  = "left_intake_servo";
        public static final String RIGHT_SWEEPER_NAME = "right_intake_servo";
        public static final DcMotorSimple.Direction LEFT_SWEEPER_DIRECTION  = DcMotorSimple.Direction.FORWARD;
        public static final DcMotorSimple.Direction RIGHT_SWEEPER_DIRECTION = DcMotorSimple.Direction.FORWARD;

        /** Sweeper servo speed while pulling balls in (0 to 1). */
        public static final double SWEEPER_IN_POWER = 1.00;
    }

    // ------------------------------------------------------------------
    // Feeder: windmill servo that pushes balls into the launcher (Expansion Hub)
    // ------------------------------------------------------------------
    public static final class Feeder {
        private Feeder() {}

        public static final String NAME = "windmillServo";
        public static final DcMotorSimple.Direction DIRECTION = DcMotorSimple.Direction.REVERSE;

        /** Windmill servo speed (0 to 1). */
        public static final double POWER = 1.00;
    }

    // ------------------------------------------------------------------
    // Launcher: flywheel motor (Expansion Hub)
    // ------------------------------------------------------------------
    public static final class Launcher {
        private Launcher() {}

        public static final String NAME = "launcher";
        public static final DcMotorSimple.Direction DIRECTION = DcMotorSimple.Direction.FORWARD;
        // FLOAT lets the flywheel coast down instead of slamming to a stop.
        public static final DcMotor.ZeroPowerBehavior ZERO_POWER_BEHAVIOR = DcMotor.ZeroPowerBehavior.FLOAT;

        /** Encoder counts per flywheel turn: goBILDA 6000 RPM (1:1) motor, 28 counts per turn. */
        public static final double TICKS_PER_REV = 28;

        /**
         * Flywheel speed while the launcher is on, in RPM. Shots too low: raise it. Too high: lower it.
         * 2800 RPM is roughly what the old 0.48 power gave (0.48 x 6000 RPM motor). Top speed is
         * about 6000 RPM, and leave some headroom so the motor can recover between shots.
         */
        public static final double TARGET_RPM = 2800;

        /** How close to TARGET_RPM the flywheel must be for telemetry to say READY. */
        public static final double READY_TOLERANCE_RPM = 100;
    }
}
