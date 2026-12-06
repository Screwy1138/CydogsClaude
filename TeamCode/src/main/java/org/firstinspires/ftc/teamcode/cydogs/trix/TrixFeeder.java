package org.firstinspires.ftc.teamcode.cydogs.trix;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.cydogs.trix.TrixHardware.Feeder;

/**
 * The windmill feeder that pushes balls from the hopper into the launcher.
 */
public class TrixFeeder {
    public enum State { FEEDING, BACKWARD, STOPPED }

    private final CRServo windmill;
    private State state = State.STOPPED;

    public TrixFeeder(HardwareMap hardwareMap) {
        windmill = hardwareMap.get(CRServo.class, Feeder.NAME);
        windmill.setDirection(Feeder.DIRECTION);
        stop();
    }

    /** Spin toward the launcher. */
    public void feed() {
        windmill.setPower(Feeder.POWER);
        state = State.FEEDING;
    }

    /** Spin away from the launcher (to clear a jam). */
    public void runBackward() {
        windmill.setPower(-Feeder.POWER);
        state = State.BACKWARD;
    }

    public void stop() {
        windmill.setPower(0);
        state = State.STOPPED;
    }

    public State getState() {
        return state;
    }
}
