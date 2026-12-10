package org.firstinspires.ftc.teamcode.cydogs.trix;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.cydogs.trix.TrixHardware.Launcher;

/**
 * The flywheel launcher. Uses the motor's encoder to hold a fixed speed (RPM) while on,
 * so shots stay the same as the battery drains.
 *
 * Needs the launcher motor's encoder cable plugged into the same Expansion Hub port
 * number as the motor. Without it the motor gets no speed feedback and runs at full power.
 */
public class TrixLauncher {
    private final DcMotorEx flywheel;
    private boolean on = false;

    public TrixLauncher(HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotorEx.class, Launcher.NAME);
        flywheel.setDirection(Launcher.DIRECTION);
        flywheel.setZeroPowerBehavior(Launcher.ZERO_POWER_BEHAVIOR);
        flywheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        turnOff();
    }

    public void turnOn() {
        flywheel.setVelocity(rpmToTicksPerSecond(Launcher.TARGET_RPM));
        on = true;
    }

    public void turnOff() {
        // Velocity 0 would actively brake the flywheel; power 0 lets it coast down (FLOAT).
        flywheel.setPower(0);
        on = false;
    }

    public boolean isOn() {
        return on;
    }

    /** The speed the launcher aims for while on. */
    public double getTargetRpm() {
        return Launcher.TARGET_RPM;
    }

    /** The flywheel's actual speed right now, from the encoder. */
    public double getCurrentRpm() {
        return ticksPerSecondToRpm(flywheel.getVelocity());
    }

    /** True when the launcher is on and the flywheel is close enough to its target speed to shoot. */
    public boolean isAtSpeed() {
        return on && Math.abs(getCurrentRpm() - Launcher.TARGET_RPM) <= Launcher.READY_TOLERANCE_RPM;
    }

    private static double rpmToTicksPerSecond(double rpm) {
        return rpm * Launcher.TICKS_PER_REV / 60.0;
    }

    private static double ticksPerSecondToRpm(double ticksPerSecond) {
        return ticksPerSecond * 60.0 / Launcher.TICKS_PER_REV;
    }
}
