package org.firstinspires.ftc.teamcode.cydogs.trix;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.cydogs.trix.TrixHardware.Intake;

/**
 * Front intake: the roller bar motor plus the two corner sweeper wheels.
 */
public class TrixIntake {
    public enum State { IN, OUT, STOPPED }

    private final DcMotor roller;
    private final CRServo leftSweeper;
    private final CRServo rightSweeper;
    private State state = State.STOPPED;

    public TrixIntake(HardwareMap hardwareMap) {
        roller = hardwareMap.get(DcMotor.class, Intake.ROLLER_NAME);
        roller.setDirection(Intake.ROLLER_DIRECTION);
        roller.setZeroPowerBehavior(Intake.ROLLER_ZERO_POWER_BEHAVIOR);
        roller.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        leftSweeper = hardwareMap.get(CRServo.class, Intake.LEFT_SWEEPER_NAME);
        leftSweeper.setDirection(Intake.LEFT_SWEEPER_DIRECTION);

        rightSweeper = hardwareMap.get(CRServo.class, Intake.RIGHT_SWEEPER_NAME);
        rightSweeper.setDirection(Intake.RIGHT_SWEEPER_DIRECTION);

        stop();
    }

    /** Pull balls in: roller in, both sweepers pulling toward the center. */
    public void runIn() {
        roller.setPower(Intake.ROLLER_IN_POWER);
        // The two sweepers are mirror images of each other, so with both servos set to
        // FORWARD, they must spin opposite ways to both pull balls toward the center.
        rightSweeper.setPower(Intake.SWEEPER_IN_POWER);
        leftSweeper.setPower(-Intake.SWEEPER_IN_POWER);
        state = State.IN;
    }

    /** Spit balls out: roller reversed, sweepers stopped. */
    public void runOut() {
        roller.setPower(-Intake.ROLLER_OUT_POWER);
        leftSweeper.setPower(0);
        rightSweeper.setPower(0);
        state = State.OUT;
    }

    public void stop() {
        roller.setPower(0);
        leftSweeper.setPower(0);
        rightSweeper.setPower(0);
        state = State.STOPPED;
    }

    public State getState() {
        return state;
    }
}
