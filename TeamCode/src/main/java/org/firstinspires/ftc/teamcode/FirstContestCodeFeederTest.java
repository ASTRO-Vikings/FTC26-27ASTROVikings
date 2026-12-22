package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name = "first contest code feeder test java")
public class FirstContestCodeFeederTest extends LinearOpMode {

    private DcMotorEx Launcher;
    private DcMotorEx Feeder;
    private DcMotor Intake;
    private DcMotor leftfront;
    private DcMotor leftback;
    private DcMotor rightfront;
    private DcMotor rightback;
    private Servo ballStop;
    private Servo RightBallStop;

    private double flywheel_velocity;
    private double flywheelyellow;
    private ElapsedTime runtime;
    private double axial;
    private double lateral;
    private double yaw;
    private double frontLeftPower;
    private double frontRightPower;
    private double backLeftPower;
    private double backRightPower;
    private double max;
    private double feeder_idle;

    // This OpMode illustrates driving a 4-motor Omni-Directional (or Holonomic) robot.
    // This code will work with either a Mecanum-Drive or an X-Drive train.
    // Note that a Mecanum drive must display an X roller-pattern when viewed from above.
    //
    // Also note that it is critical to set the correct rotation direction for each motor.  See details below.
    //
    // Holonomic drives provide the ability for the robot to move in three axes (directions) simultaneously.
    // Each motion axis is controlled by one Joystick axis.
    //
    // 1) Axial -- Driving forward and backward -- Left-joystick Forward/Backward
    // 2) Lateral -- Strafing right and left -- Left-joystick Right and Left
    // 3) Yaw -- Rotating Clockwise and counter clockwise -- Right-joystick Right and Left
    //
    // This code is written assuming that the right-side motors need to be reversed for the robot to drive forward.
    // When you first test your robot, if it moves backward when you push the left stick forward, then you must flip
    // the direction of all 4 motors (see code below).
    @Override
    public void runOpMode() {
        Launcher = hardwareMap.get(DcMotorEx.class, "Launcher");
        Feeder = hardwareMap.get(DcMotorEx.class, "Feeder");
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        leftfront = hardwareMap.get(DcMotor.class, "leftfront");
        leftback = hardwareMap.get(DcMotor.class, "leftback");
        rightfront = hardwareMap.get(DcMotor.class, "rightfront");
        rightback = hardwareMap.get(DcMotor.class, "rightback");
        ballStop = hardwareMap.get(Servo.class, "ballStop");
        RightBallStop = hardwareMap.get(Servo.class, "RightBallStop");

        Launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheel_velocity = 1200;
        flywheelyellow = 0;
        runtime = new ElapsedTime();
        // ########################################################################################
        // !!!            IMPORTANT Drive Information. Test your motor directions.            !!!!!
        // ########################################################################################
        //
        // Most robots need the motors on one side to be reversed to drive forward.
        // The motor reversals shown here are for a "direct drive" robot (the wheels turn the same direction as the motor shaft).
        //
        // If your robot has additional gear reductions or uses a right-angled drive, it's important to ensure
        // that your motors are turning in the correct direction.  So, start out with the reversals here, BUT
        // when you first test your robot, push the left joystick forward and observe the direction the wheels turn.
        //
        // Reverse the direction (flip FORWARD <-> REVERSE ) of any wheel that runs backward.
        // Keep testing until ALL the wheels move the robot forward when you push the left joystick forward.
        // <--- Click blue icon to see important note re. testing motor directions.
        Feeder.setDirection(DcMotor.Direction.REVERSE);
        Intake.setDirection(DcMotor.Direction.REVERSE);
        leftfront.setDirection(DcMotor.Direction.REVERSE);
        leftback.setDirection(DcMotor.Direction.REVERSE);
        rightfront.setDirection(DcMotor.Direction.FORWARD);
        rightback.setDirection(DcMotor.Direction.FORWARD);
        Feeder.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        runtime.reset();
        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            // POV Mode uses left joystick to go forward & strafe, and right joystick to rotate.
            // Note: pushing stick forward gives negative value
            axial = -gamepad1.left_stick_y;
            lateral = gamepad1.left_stick_x;
            yaw = gamepad1.right_stick_x;
            // Combine the joystick requests for each axis-motion to determine each wheel's power.
            // Set up a variable for each drive wheel to save the power level for telemetry.
            frontLeftPower = axial + lateral + yaw;
            frontRightPower = axial - lateral - yaw;
            backLeftPower = axial - lateral + yaw;
            backRightPower = axial + lateral - yaw;
            // Normalize the values so no wheel power exceeds 100%
            // This ensures that the robot maintains the desired motion.
            max = Math.max(Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower)), Math.max(Math.abs(backLeftPower), Math.abs(backRightPower)));
            if (max > 0.4) {
                frontLeftPower = frontLeftPower / max;
                frontRightPower = frontRightPower / max;
                backLeftPower = backLeftPower / max;
                backRightPower = backRightPower / max;
            }
            // Send calculated power to wheels.
            leftfront.setPower(frontLeftPower);
            rightfront.setPower(frontRightPower);
            leftback.setPower(backLeftPower);
            rightback.setPower(backRightPower);
            // Show the elapsed game time and wheel power.
            telemetry.addData("Status", "Run Time: " + runtime);
            telemetry.addData("Front left/Right", String.format("%4.2f", frontLeftPower) + ", " + String.format("%4.2f", frontRightPower));
            telemetry.addData("Back  left/Right", String.format("%4.2f", backLeftPower) + ", " + String.format("%4.2f", backRightPower));
            telemetry.update();
            telemetry.addData("idle ticks", Feeder.getCurrentPosition());
            telemetry.addData("velocity", Launcher.getVelocity());
            launcher();
            intake();
            spititout();
        }
    }

    // Describe this function...
    private void launcher() {
        if (!gamepad2.left_bumper && !gamepad2.dpad_down) {
            if (gamepad2.right_bumper) {
                Launcher.setVelocity(flywheel_velocity);
                feeder_idle = 1;
                if (Launcher.getVelocity() >= flywheel_velocity - 20 && Launcher.getVelocity() <= flywheel_velocity + 20) {
                    Feeder.setPower(0.85);
                    ballStop.setPosition(0);
                    RightBallStop.setPosition(0.5);
                } else {
                    Feeder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                    ballStop.setPosition(0.4);
                    RightBallStop.setPosition(0.1);
                    if (!gamepad2.a) {
                        Feeder.setPower(0);
                    }
                    if (feeder_idle == 1) {
                        Feeder.setTargetPosition(1);
                        Feeder.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                        Feeder.setVelocity(3000);
                        feeder_idle = 0;
                    } else {
                        Feeder.setTargetPosition(5000);
                        Feeder.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                        Feeder.setVelocity(3000);
                        feeder_idle = 1;
                    }
                }
            } else {
                Launcher.setVelocity(0);
                ballStop.setPosition(0.4);
                RightBallStop.setPosition(0.1);
                if (!(gamepad2.left_bumper || gamepad2.right_bumper || gamepad2.a)) {
                    Feeder.setPower(0);
                }
            }
        }
    }

    // Describe this function...
    private void spititout() {
        if (!gamepad2.left_bumper || !gamepad2.right_bumper) {
            if (gamepad2.dpad_down) {
                Intake.setPower(-1);
                Feeder.setPower(-1);
            } else {
                if (!gamepad2.left_bumper || !gamepad2.right_bumper || !gamepad2.a) {
                    Feeder.setPower(0);
                }
            }
        }
    }

    // Describe this function...
    private void intake() {
        if (gamepad2.a) {
            Intake.setPower(1);
            if (!(gamepad2.left_bumper || gamepad2.right_bumper)) {
                Feeder.setPower(0.85);
            }
        } else {
            if (!(gamepad2.dpad_down && (gamepad2.left_bumper || gamepad2.right_bumper))) {
                Feeder.setPower(0);
            }
            Intake.setPower(0);
        }
    }
}
