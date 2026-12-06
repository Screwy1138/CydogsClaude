# Trix — Robot Description

What Claude saw in the 9 photos in the "Trix pics" Google Drive folder (taken 2026-12-06).
Use this as shared memory of the robot's physical layout. Items marked **(?)** are
Claude's best guess from the photos and still need to be confirmed on the real robot.

## Photos reviewed

| File | View |
|---|---|
| 20261206_145700.jpg | Front-left, low angle: intake roller bar and two front corner wheels with servos |
| 20261206_145705.jpg | Front-left, closer: intake roller bar with 7 rollers and its side gear |
| 20261206_145709.jpg | Left side: Control Hub on top, battery, mecanum wheels, intake gear at the front |
| 20261206_145714.jpg | Rear: launcher tower with flywheel inside a clear box |
| 20261206_145718.jpg | Top-down: whole frame, clear ramp/hopper, Control Hub at the back |
| 20261206_145725.jpg | Right side: Expansion Hub (labeled "FTC 10615"), feeder arms, front-right corner wheel and servo |
| 20261206_145737.jpg | Inside, close-up: servo-driven two-arm "windmill" and the ball guide posts |
| 20261206_145746.jpg | Inside, from floor level at the front: windmill arms, guide posts, bottom of the intake rollers |
| 20261206_145756.jpg | Rear, close-up: launcher flywheel in its clear housing, wiring on both sides |

## Overall build

- Built from goBILDA-style aluminum U-channel and perforated plates, roughly square chassis.
- Clear perforated polycarbonate panels form a ramp/hopper inside the frame.
- Heavy wiring with blue tape labels on many cables.
- Background of several photos shows **yellow balls** on a practice field, so the game piece is a ball.
- Front of the robot = the intake side (roller bar). Rear = launcher tower.

## Drivetrain

- **Mecanum drive**: four yellow goBILDA mecanum wheels, one at each corner.
- Drive motors on the Control Hub: `FrontLeftWheel`, `FrontRightWheel`, `BackLeftWheel`, `BackRightWheel`.
- **Confirmed motor directions:** `BackRightWheel` = REVERSE; `FrontLeftWheel`, `BackLeftWheel`,
  `FrontRightWheel` = FORWARD. This is unusual for mecanum (normally one whole side is reversed);
  the team thinks one motor has a hardware/wiring difference, but these settings are known to be
  correct for this robot. If a drive motor is ever replaced, re-check its direction.
- No odometry pods or Pinpoint were visible. Matches "no position tracking yet."

## Electronics

- **Control Hub**: mounted on top toward the rear/left, flat (lying horizontal) **(?)** — needed later
  for the IMU orientation (logo/USB direction) if we go field-centric.
- **Expansion Hub**: mounted upright on the right side, labeled "FTC 10615".
- **Battery**: goBILDA-style (black/yellow) battery strapped in the middle of the chassis.
- **IMU**: the Control Hub's internal IMU, configured as `imu` (I2C bus 0).

## Mechanisms (front to back = the ball's path)

1. **Front intake roller bar** — `intake` motor **(?)**
   - Horizontal shaft across the front of the robot with about 7 black rubber rollers/wheels,
     inside an aluminum channel.
   - Driven through a large gear/pulley on the left end **(?)**, from a motor inside the frame.
   - Pulls balls off the floor into the robot.

2. **Front corner sweeper wheels** — `left_intake_servo` and `right_intake_servo`
   - One grey wheel at each front corner, just ahead of the front mecanum wheels, each driven by
     its own continuous servo.
   - **Confirmed:** they sweep along the edges of the field (walls) and pull balls in toward the
     center intake roller.
   - **Confirmed:** both servos are direction FORWARD.

3. **Ramp / hopper**
   - Clear polycarbonate floor that slopes from the intake up toward the rear.
   - Several vertical aluminum standoffs (posts) stand on the floor plate, likely to guide or hold
     balls in line **(?)**.

4. **Windmill feeder** — `windmillServo`
   - A servo-driven hub with two flat perforated aluminum arms (like windmill blades) inside the
     frame near the rear.
   - Rotates to push/lift balls from the hopper up into the launcher **(?)**.
   - Continuous servo. **Confirmed:** servo direction is REVERSE.

5. **Launcher** — `launcher` motor
   - Rear tower built from aluminum channel with a clear polycarbonate box around it.
   - Inside: a single black wheel on a horizontal shaft — a **flywheel** that shoots the balls.
   - A white rectangular part on the left side of the tower is an **LED that is not hooked up**.
     Ignore it in code for now.

## Hardware config (from the user)

| Hub | Device | Config name | Notes |
|---|---|---|---|
| Control Hub | Motor | `BackLeftWheel` | Mecanum drive; FORWARD |
| Control Hub | Motor | `FrontLeftWheel` | Mecanum drive; FORWARD |
| Control Hub | Motor | `BackRightWheel` | Mecanum drive; REVERSE |
| Control Hub | Motor | `FrontRightWheel` | Mecanum drive; FORWARD |
| Control Hub | IMU (I2C 0) | `imu` | REV internal IMU |
| Expansion Hub | Motor | `launcher` | Flywheel; direction FORWARD |
| Expansion Hub | Motor | `intake` | Front roller bar **(?)**; direction FORWARD |
| Expansion Hub | Continuous servo | `windmillServo` | Feeder into the launcher; direction REVERSE |
| Expansion Hub | Continuous servo | `left_intake_servo` | Front-left corner sweeper wheel; direction FORWARD |
| Expansion Hub | Continuous servo | `right_intake_servo` | Front-right corner sweeper wheel; direction FORWARD |

## Open questions to confirm on the robot

- Is the intake motor the one driving the front roller bar?
- Control Hub orientation (logo and USB direction) for the IMU — **deferred** until we need
  field-centric drive or the IMU.
- Motor types/gear ratios (drive and launcher) — matters for speed settings later.

## TeleOp controls (Trix TeleOp)

Code: `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/cydogs/trix/`.
All names, directions, powers and speeds live in `TrixHardware.java`.

**Gamepad 1 — driving (robot-centric)**

| Control | Action |
|---|---|
| Left stick | Drive / strafe, slow and precise |
| Right stick | Drive / strafe, fast (curved response) |
| Right / left trigger | Turn right / left, fast |
| Right / left bumper | Turn right / left, slow |

**Gamepad 2 — mechanisms**

| Control | Action |
|---|---|
| Triangle | Launcher on (power 0.52) |
| Cross (X) | Launcher off |
| Right trigger (hold) | Intake in: roller 0.85 + both corner sweepers pulling to center |
| Left trigger (hold) | Intake out: roller reversed at 0.50, sweepers stopped |
| Right bumper (hold) | Windmill feeds toward the launcher |
| Left bumper (hold) | Windmill runs backward |
