package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "auto just moveing java", preselectTeleOp = "first contest code java")
public class AutoJustMoveing extends LinearOpMode {

    private DcMotor leftback;
    private DcMotor leftfront;
    private DcMotor rightback;
    private DcMotor rightfront;

    // This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
    // Comment Blocks show where to place Initialization code (runs once, after touching the
    // DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
    // touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
    // Stopped).
    @Override
    public void runOpMode() {
        leftback = hardwareMap.get(DcMotor.class, "leftback");
        leftfront = hardwareMap.get(DcMotor.class, "leftfront");
        rightback = hardwareMap.get(DcMotor.class, "rightback");
        rightfront = hardwareMap.get(DcMotor.class, "rightfront");

        leftback.setDirection(DcMotor.Direction.REVERSE);
        leftfront.setDirection(DcMotor.Direction.REVERSE);
        rightback.setDirection(DcMotor.Direction.FORWARD);
        rightfront.setDirection(DcMotor.Direction.FORWARD);
        // Put initialization blocks here.
        waitForStart();
        if (opModeIsActive()) {
            leftback.setPower(0.4);
            leftfront.setPower(0.4);
            rightback.setPower(0.4);
            rightfront.setPower(0.4);
            sleep(500);
            leftback.setPower(-0.5);
            leftfront.setPower(0.5);
            rightback.setPower(0.5);
            rightfront.setPower(-0.5);
            sleep(1950);
        }
    }

    // Feeder.setPower(1);
    // Intake.setPower(1);

    // while (/* empty */) {
    // }

    // while (/* empty */) {
    //     leftback.setPower(1);
    //     leftfront.setPower(1);
    //     rightback.setPower(1);
    //     rightfront.setPower(1);
    //     sleep(1000);
    // }

    // // Put run blocks here.
}
