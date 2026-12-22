// This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
// Comment Blocks show where to place Initialization code (runs once, after touching the
// DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
// touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
// Stopped).
void runOpMode() {
    flywheel velocity = 1300;
    RightBallStop.setPosition(0.1);
    ballStop.setPosition(1);
    Launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    Feeder.setDirection(DcMotor.Direction.REVERSE);
    // Put initialization blocks here.
    waitForStart();
    if (opModeIsActive()) {
        Launcher.setVelocity(flywheel velocity);
        while (!(Launcher.getVelocity() < flywheel velocity + 80 && Launcher.getVelocity() > flywheel velocity - 20)) {
            sleep(1);
        }
        if (Launcher.getVelocity() < flywheel velocity + 80 && Launcher.getVelocity() > flywheel velocity - 20) {
            RightBallStop.setPosition(1);
            ballStop.setPosition(0);
        }
    }
}

// while (/* empty */) {
// }

// // Put run blocks here.

// // Put loop blocks here.
// telemetry.update();

// opModeIsActive()
