
package org.firstinspires.ftc.teamcode;


import com.arcrobotics.ftclib.drivebase.MecanumDrive;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.geometry.Pose2d;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;


@TeleOp
public class BioBuzzDrive extends LinearOpMode {


    //  private GamepadEx gamepad;
    private boolean Moving = false;
    private VoltageSensor voltageSensor;
    private double powerScaler = 1;

    private double powerForShooter = 0.5;



    private DcMotor flinger;
    private DcMotor flinger2;

    private DcMotor kickStand;
    private static ElapsedTime stopWatch = new ElapsedTime();




    @Override
    public void runOpMode() {


        flinger = hardwareMap.get(DcMotor.class, "flinger");
        flinger2 = hardwareMap.get(DcMotor.class, "flinger2");


        voltageSensor = hardwareMap.get(VoltageSensor.class, "Control Hub");

        kickStand = hardwareMap.get(DcMotor.class, "kickStand");
        //TouchSensor touch = hardwareMap.get(TouchSensor.class, "touch");
        flinger.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        flinger2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


        waitForStart();
        if (opModeIsActive()) {
            while (opModeIsActive()) {


            }
        }

    }
}