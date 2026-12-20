package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class FlyWheelTuning extends LinearOpMode {

    //ticks a second
    private double TargetVelocity = 700.0;
    private static final double margin = 20.0;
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
        GP1 = new GamepadEx(gamepad1);
        waitForStart();

        while (opModeIsActive()) {
            GP1.readButtons();
            Shooter1.setVelocity(TargetVelocity);
            Shooter2.setVelocity(TargetVelocity);

            double currentVelocity = Shooter1.getVelocity();
            boolean inGoodRange = Math.abs(TargetVelocity - currentVelocity) <= margin;

            PassThrough.setPower(GP1.getRightY());
            if(GP1.wasJustPressed(GamepadKeys.Button.X))
            {
                feed1.setPosition(1);
            }

            if(GP1.wasJustPressed(GamepadKeys.Button.Y))
            {
                feed1.setPosition(0);
            }

            if(GP1.wasJustPressed(GamepadKeys.Button.DPAD_UP))
            {
                TargetVelocity += 10;
            }

            if(GP1.wasJustPressed(GamepadKeys.Button.DPAD_DOWN))
            {
                TargetVelocity -= 10;
            }
            Intake.setPower(GP1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER));
            PassThrough.setPower(GP1.getRightY());

            telemetry.addData("current velocity: ", currentVelocity);
            telemetry.addData("in good range: ", inGoodRange);
            telemetry.addData("velocity target: ", TargetVelocity);
            telemetry.update();
        }
    }
}