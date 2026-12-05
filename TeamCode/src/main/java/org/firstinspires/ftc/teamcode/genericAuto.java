package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous (name = "auto")
public class genericAuto extends LinearOpMode {
    private Motor fl;
    private Motor fr;
    private Motor bl;
    private Motor br;


    @Override
    public void runOpMode(){
        fl = new Motor(hardwareMap,"front_left_drive");
        fr = new Motor(hardwareMap,"front_right_drive");
        bl = new Motor(hardwareMap,"back_left_drive");
        br = new Motor(hardwareMap,"back_right_drive");

        waitForStart();

        drive(-1,1,1,-1);
        sleep(1000);
        stopAll();
        sleep(200);
        drive(1,1,1,1);
        sleep(3000);
        stopAll();
    }

    public void drive(double fls,  double frs, double bls, double brs){
        fl.set(fls);
        fr.set(frs);
        bl.set(bls);
        br.set(brs);
    }

    public void stopAll(){
        fl.set(0);
        fr.set(0);
        bl.set(0);
        br.set(0);
    }
}
