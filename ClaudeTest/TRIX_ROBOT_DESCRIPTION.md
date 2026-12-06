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
- Motor directions are unknown and will be found by testing (no reuse of old code).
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

2. **Front corner wheels** — `left_intake_servo` and `right_intake_servo` **(?)**
   - One grey wheel at each front corner, just ahead of the front mecanum wheels, each driven by
     its own servo (servos are continuous rotation per the config).
   - Probably spin to funnel or guide balls toward the roller bar **(?)**. Confirm what they touch
     (floor vs. balls) and which way they should spin.

3. **Ramp / hopper**
   - Clear polycarbonate floor that slopes from the intake up toward the rear.
   - Several vertical aluminum standoffs (posts) stand on the floor plate, likely to guide or hold
     balls in line **(?)**.

4. **Windmill feeder** — `windmillServo`
   - A servo-driven hub with two flat perforated aluminum arms (like windmill blades) inside the
     frame near the rear.
   - Rotates to push/lift balls from the hopper up into the launcher **(?)**.
   - Continuous servo per the config.

5. **Launcher** — `launcher` motor
   - Rear tower built from aluminum channel with a clear polycarbonate box around it.
   - Inside: a single black wheel on a horizontal shaft — a **flywheel** that shoots the balls.
   - A white rectangular part is mounted on the left side of the tower **(?)** (could be a motor
     cover, sensor, or spacer — not in the hardware config, so confirm what it is).

## Hardware config (from the user)

| Hub | Device | Config name | Notes |
|---|---|---|---|
| Control Hub | Motor | `BackLeftWheel` | Mecanum drive |
| Control Hub | Motor | `FrontLeftWheel` | Mecanum drive |
| Control Hub | Motor | `BackRightWheel` | Mecanum drive |
| Control Hub | Motor | `FrontRightWheel` | Mecanum drive |
| Control Hub | IMU (I2C 0) | `imu` | REV internal IMU |
| Expansion Hub | Motor | `launcher` | Flywheel |
| Expansion Hub | Motor | `intake` | Front roller bar **(?)** |
| Expansion Hub | Continuous servo | `windmillServo` | Feeder into the launcher |
| Expansion Hub | Continuous servo | `left_intake_servo` | Front-left corner wheel **(?)** |
| Expansion Hub | Continuous servo | `right_intake_servo` | Front-right corner wheel **(?)** |

## Open questions to confirm on the robot

- Is the intake motor the one driving the front roller bar?
- What do the two grey corner wheels do, and are they `left_intake_servo` / `right_intake_servo`?
- Which direction should each mechanism spin to move a ball inward / upward / out?
- Control Hub orientation (logo and USB direction) for the IMU, if we use field-centric drive.
- What is the white part on the side of the launcher tower?
- Motor types/gear ratios (drive and launcher) — matters for speed settings later.
