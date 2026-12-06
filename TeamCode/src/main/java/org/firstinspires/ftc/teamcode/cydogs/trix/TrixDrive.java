package org.firstinspires.ftc.teamcode.cydogs.trix;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.cydogs.trix.TrixHardware.Drive;

/**
 * Trix's four-wheel mecanum drive, robot-centric.
 *
 * Call {@link #drive(double, double, double)} with:
 *   forward: + drives forward,  - drives backward
 *   strafe:  + slides right,    - slides left
 *   turn:    + turns right (clockwise), - turns left
 */
public class TrixDrive {
    private final DcMotor frontLeft;
    private final DcMotor frontRight;
    private final DcMotor backLeft;
    private final DcMotor backRight;

    public TrixDrive(HardwareMap hardwareMap) {
        frontLeft  = setUpMotor(hardwareMap, Drive.FRONT_LEFT_NAME,  Drive.FRONT_LEFT_DIRECTION);
        frontRight = setUpMotor(hardwareMap, Drive.FRONT_RIGHT_NAME, Drive.FRONT_RIGHT_DIRECTION);
        backLeft   = setUpMotor(hardwareMap, Drive.BACK_LEFT_NAME,   Drive.BACK_LEFT_DIRECTION);
        backRight  = setUpMotor(hardwareMap, Drive.BACK_RIGHT_NAME,  Drive.BACK_RIGHT_DIRECTION);
    }

    private static DcMotor setUpMotor(HardwareMap hardwareMap, String name,
                                      DcMotorSimple.Direction direction) {
        DcMotor motor = hardwareMap.get(DcMotor.class, name);
        motor.setDirection(direction);
        motor.setZeroPowerBehavior(Drive.ZERO_POWER_BEHAVIOR);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor.setPower(0);
        return motor;
    }

    /** Drive the robot. Each input is roughly -1 to 1; combined values are scaled to fit. */
    public void drive(double forward, double strafe, double turn) {
        double frontLeftPower  = forward + strafe + turn;
        double frontRightPower = forward - strafe - turn;
        double backLeftPower   = forward - strafe + turn;
        double backRightPower  = forward + strafe - turn;

        // If any wheel would go over full power, scale all four down together
        // so the robot keeps moving in the direction the driver asked for.
        double largest = Math.max(1.0, Math.max(
                Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower)),
                Math.max(Math.abs(backLeftPower), Math.abs(backRightPower))));

        frontLeft.setPower(frontLeftPower / largest);
        frontRight.setPower(frontRightPower / largest);
        backLeft.setPower(backLeftPower / largest);
        backRight.setPower(backRightPower / largest);
    }

    public void stop() {
        drive(0, 0, 0);
    }

    // Current wheel powers, for telemetry.
    public double getFrontLeftPower()  { return frontLeft.getPower(); }
    public double getFrontRightPower() { return frontRight.getPower(); }
    public double getBackLeftPower()   { return backLeft.getPower(); }
    public double getBackRightPower()  { return backRight.getPower(); }
}
