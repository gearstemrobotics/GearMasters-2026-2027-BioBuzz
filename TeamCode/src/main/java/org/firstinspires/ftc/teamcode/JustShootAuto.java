package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous
public class JustShootAuto extends LinearOpMode {


    //ticks a second
    private static ElapsedTime stopWatch = new ElapsedTime();
    private double TargetVelocity = 1020.0;
    private static final double margin = 20.0;


    private DcMotorEx Shooter1;
    private DcMotorEx Shooter2;
    private DcMotor FrontLeft;
    private DcMotor FrontRight;
    private DcMotor BackLeft;
    private DcMotor BackRight;


    private DcMotor Intake;

    private DcMotor PassThrough;
    private Servo feed1;

    @Override
    public void runOpMode() {

        Intake = hardwareMap.get(DcMotor.class, "Intake");
        PassThrough = hardwareMap.get(DcMotor.class,"PassThrough");
        feed1 = hardwareMap.get(Servo.class, "feed1");
        FrontLeft = hardwareMap.get(DcMotor.class, "FrontLeft");
        FrontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        BackLeft = hardwareMap.get(DcMotor.class, "BackLeft");
        BackRight = hardwareMap.get(DcMotor.class, "BackRight");
        //FrontLeft.setDirection(DcMotor.Direction.REVERSE);
        FrontRight.setDirection(DcMotor.Direction.REVERSE);
        // BackLeft.setDirection(DcMotor.Direction.REVERSE);
        BackRight.setDirection(DcMotor.Direction.REVERSE);


        Shooter1 = hardwareMap.get(DcMotorEx.class, "Shooter1");
        Shooter2 = hardwareMap.get(DcMotorEx.class, "Shooter2");
        Shooter1.setDirection(DcMotorSimple.Direction.REVERSE);
        Shooter1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Shooter2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        //1940
        //f = 16.89 == 32767/MaxV
        //p = 1.689 = 0.1*f
        //i = 0.1689 = 0.1*p
        //d start at 0

        //2060
        //f 15.906
        // p 1.590
        // i 0.159

        //D dampens the movement

        //settles below increase F
        //slow to recover increase p
        //ociliats lower p and i
        //

        Shooter1.setVelocityPIDFCoefficients(1.689, 0.1689, 0.0, 10.89);
        waitForStart();

        while (opModeIsActive()) {

            feed1.setPosition(1);
            Shooter1.setVelocity(TargetVelocity);
            Shooter2.setVelocity(TargetVelocity);

            double currentVelocity = Shooter1.getVelocity();
            boolean inGoodRange = Math.abs(TargetVelocity - currentVelocity) <= margin;

            if (inGoodRange)
            {
                stopWatch.reset();
                while(stopWatch.seconds() < 10 && inGoodRange)
                {
                    telemetry.addData("current velocity: ", Shooter1.getVelocity());
                    telemetry.update();
                }
                PassThrough.setPower(-1);
                stopWatch.reset();
                while(stopWatch.seconds() < 15)
                {
                    telemetry.addData("current velocity: ", Shooter1.getVelocity());
                    telemetry.update();

                }

                stopWatch.reset();
                while(stopWatch.seconds() < 5)
                {
                    FrontLeft.setPower(-0.5);
                    FrontRight.setPower(-0.5);
                    BackRight.setPower(-0.5);
                    BackLeft.setPower(-0.5);
                }
                requestOpModeStop();


            }



            telemetry.addData("current velocity: ", currentVelocity);
            telemetry.addData("in good range: ", inGoodRange);
            telemetry.addData("velocity target: ", TargetVelocity);
            telemetry.update();
        }
    }
}