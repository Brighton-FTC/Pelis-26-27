package org.firstinspires.ftc.teamcode.TeleOp;

import com.arcrobotics.ftclib.drivebase.MecanumDrive;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.PSButtons;

@TeleOp(name = "TeleOp")
public class GenericDrivetrain extends LinearOpMode {
    public void runOpMode() {
        boolean fieldCentric = false;
        boolean intake_on = false;
        boolean outtake_on = false;
        boolean flush_on = false;
        double maxPower = 1;

        Motor[] motors = {
                new Motor(hardwareMap, "front_left_drive"),
                new Motor(hardwareMap, "front_right_drive"),
                new Motor(hardwareMap, "back_left_drive"),
                new Motor(hardwareMap, "back_right_drive")
        };

        Motor intake = new Motor(hardwareMap, "intake");
        Motor storage = new Motor(hardwareMap, "storage");
        Motor outtake = new Motor(hardwareMap, "outtake");


        MecanumDrive drive = new MecanumDrive(motors[0], motors[1], motors[2], motors[3]);

        GamepadEx gamepad = new GamepadEx(gamepad1);

        waitForStart();

        while (!isStopRequested()) {
            gamepad.readButtons();


            drive.driveRobotCentric((gamepad1.left_stick_x*maxPower), (gamepad1.left_stick_y*maxPower), (gamepad1.right_stick_x*maxPower), true);
            telemetry.addLine("Robot Centric");
            telemetry.addData("FrontLeft",motors[0].getCurrentPosition());
            telemetry.addData("BackLeft",motors[1].getCurrentPosition());
            telemetry.addData("FrontRight",motors[2].getCurrentPosition());
            telemetry.addData("BackRight",motors[3].getCurrentPosition());

            telemetry.update();
            sleep(20);
        }
    }
}
