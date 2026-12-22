package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "light test java")
public class LightTest extends LinearOpMode {

    private Servo lights;

    private double color;

    // This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
    // Comment Blocks show where to place Initialization code (runs once, after touching the
    // DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
    // touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
    // Stopped).
    @Override
    public void runOpMode() {
        lights = hardwareMap.get(Servo.class, "lights");

        // Put initialization blocks here.
        waitForStart();
        color = 0;
        if (opModeIsActive()) {
            // Put run blocks here.
            while (opModeIsActive()) {
                if (gamepad1.x) {
                    color -= 5;
                    lights.setPosition(color);
                } else if (gamepad1.y) {
                    color += 5;
                    lights.setPosition(color);
                }
                if (gamepad1.dpad_up) {
                    ((PwmControl) lights).setPulseWidth(10);
                } else if (gamepad1.dpad_down) {
                    ((PwmControl) lights).setPulseWidth(256);
                }
            }
        }
    }

    // // Put loop blocks here.
    // telemetry.update();

    // JavaUtil.rgbToHue(JavaUtil.rgbToHue(255, 0, 0), 0, 255)

    // RightBallStop.getPosition()

    // color += 1;

    // color -= 1;

    // sleep(10);

    // sleep(10);
}
