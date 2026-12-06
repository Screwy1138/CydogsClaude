package org.firstinspires.ftc.teamcode.cydogs.trix;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.cydogs.trix.TrixHardware.Launcher;

/**
 * The flywheel launcher. Runs at a fixed power while on.
 */
public class TrixLauncher {
    private final DcMotor flywheel;
    private boolean on = false;

    public TrixLauncher(HardwareMap hardwareMap) {
        flywheel = hardwareMap.get(DcMotor.class, Launcher.NAME);
        flywheel.setDirection(Launcher.DIRECTION);
        flywheel.setZeroPowerBehavior(Launcher.ZERO_POWER_BEHAVIOR);
        flywheel.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        turnOff();
    }

    public void turnOn() {
        flywheel.setPower(Launcher.POWER);
        on = true;
    }

    public void turnOff() {
        flywheel.setPower(0);
        on = false;
    }

    public boolean isOn() {
        return on;
    }

    public double getPower() {
        return flywheel.getPower();
    }
}
