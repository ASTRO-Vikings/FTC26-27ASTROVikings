// This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
// Comment Blocks show where to place Initialization code (runs once, after touching the
// DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
// touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
// Stopped).
void runOpMode() {
    if (opModeIsActive()) {
        // Put run blocks here.
    }
    // Put initialization blocks here.
    Launcher.setDirection(DcMotor.Direction.REVERSE);
    Feeder.setDirection(DcMotor.Direction.REVERSE);
    Intake.setDirection(DcMotor.Direction.REVERSE);
    ballStop.setPosition(1);
    waitForStart();
    while (opModeIsActive()) {
        // Put loop blocks here.
        telemetry.update();
        if (gamepad1.a) {
            Launcher.setPower(0.75);
        } else {
            Launcher.setPower(0);
        }
        if (gamepad1.b) {
            Feeder.setPower(0.85);
        } else {
            Feeder.setPower(0);
        }
        if (gamepad1.b) {
            Intake.setPower(1);
        } else {
            Intake.setPower(0);
        }
        if (gamepad1.left_bumper) {
            ballStop.setPosition(0);
        } else {
            ballStop.setPosition(1);
        }
    }
}
