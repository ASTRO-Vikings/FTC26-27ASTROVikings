package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "servo test java")
public class ServoTest extends LinearOpMode {

    private Servo ballStop;
    private Servo RightBallStop;

    // This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
    // Comment Blocks show where to place Initialization code (runs once, after touching the
    // DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
    // touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
    // Stopped).
    @Override
    public void runOpMode() {
        ballStop = hardwareMap.get(Servo.class, "ballStop");
        RightBallStop = hardwareMap.get(Servo.class, "RightBallStop");

        // Put initialization blocks here.
        ballStop.setPosition(1);
        RightBallStop.setPosition(0);
        waitForStart();
        if (opModeIsActive()) {
            // Put run blocks here.
            while (opModeIsActive()) {
                if (gamepad1.a) {
                    ballStop.setPosition(0);
                    RightBallStop.setPosition(0.5);
                } else {
                    ballStop.setPosition(0.5);
                    RightBallStop.setPosition(0);
                }
            }
        }
    }

    // if (gamepad1.b) {
    // }

    // // Put loop blocks here.
    // telemetry.update();
}
