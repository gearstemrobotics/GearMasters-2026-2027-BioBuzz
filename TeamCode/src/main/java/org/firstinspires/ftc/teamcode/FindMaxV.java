package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class FindMaxV extends LinearOpMode {

    //ticks a second
    private double TargetVelocity = 1800.0;
    private static final double margin = 75.0;
    private GamepadEx GP1;

    private DcMotorEx Shooter1;
    private DcMotorEx Shooter2;


    private DcMotor Intake;

    private DcMotor PassThrough;
    private Servo feed1;

    @Override
    public void runOpMode() {
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        PassThrough = hardwareMap.get(DcMotor.class,"PassThrough");
        feed1 = hardwareMap.get(Servo.class, "feed1");


        Shooter1 = hardwareMap.get(DcMotorEx.class, "Shooter1");
        Shooter2 = hardwareMap.get(DcMotorEx.class, "Shooter2");
        Shooter1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        Shooter2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
       // Shooter1.setVelocityPIDFCoefficients(20.0, 1.0, 1.0, 12.0);
        GP1 = new GamepadEx(gamepad1);
        waitForStart();

        while (opModeIsActive()) {
            //1940
            //2060
           Shooter1.setPower(-1);
            Shooter2.setPower(1);
            double currentVelocity = Shooter1.getVelocity();

            telemetry.addData("current velocity: ", currentVelocity);

            telemetry.update();
        }
    }
}