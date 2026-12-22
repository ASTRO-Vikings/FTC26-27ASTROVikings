package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name = "auto test shoot java", preselectTeleOp = "first contest code java")
public class AutoTestShoot extends LinearOpMode {

    private Servo RightBallStop;
    private Servo ballStop;
    private DcMotorEx Launcher;
    private DcMotor Feeder;

    private double flywheel_velocity;

    // This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
    // Comment Blocks show where to place Initialization code (runs once, after touching the
    // DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
    // touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
    // Stopped).
    @Override
    public void runOpMode() {
        RightBallStop = hardwareMap.get(Servo.class, "RightBallStop");
        ballStop = hardwareMap.get(Servo.class, "ballStop");
        Launcher = hardwareMap.get(DcMotorEx.class, "Launcher");
        Feeder = hardwareMap.get(DcMotor.class, "Feeder");

        flywheel_velocity = 1300;
        RightBallStop.setPosition(0.1);
        ballStop.setPosition(1);
        Launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Feeder.setDirection(DcMotor.Direction.REVERSE);
        // Put initialization blocks here.
        waitForStart();
        if (opModeIsActive()) {
            Launcher.setVelocity(flywheel_velocity);
            while (opModeIsActive() && !(Launcher.getVelocity() < flywheel_velocity + 80 && Launcher.getVelocity() > flywheel_velocity - 20)) {
                sleep(1);
            }
            if (Launcher.getVelocity() < flywheel_velocity + 80 && Launcher.getVelocity() > flywheel_velocity - 20) {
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
}
