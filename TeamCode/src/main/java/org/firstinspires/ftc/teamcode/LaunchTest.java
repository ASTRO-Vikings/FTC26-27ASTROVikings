package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "LaunchTest java")
public class LaunchTest extends LinearOpMode {

    private DcMotor Launcher;
    private DcMotor Feeder;
    private DcMotor Intake;
    private Servo ballStop;

    // This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
    // Comment Blocks show where to place Initialization code (runs once, after touching the
    // DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
    // touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
    // Stopped).
    @Override
    public void runOpMode() {
        Launcher = hardwareMap.get(DcMotor.class, "Launcher");
        Feeder = hardwareMap.get(DcMotor.class, "Feeder");
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        ballStop = hardwareMap.get(Servo.class, "ballStop");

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
}
