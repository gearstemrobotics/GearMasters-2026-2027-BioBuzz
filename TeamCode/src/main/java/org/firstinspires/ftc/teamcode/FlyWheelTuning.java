package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class FlyWheelTuning extends LinearOpMode {

    //ticks a second
    private double TargetVelocity = 1800.0;
    private static final double MARGIN = 75.0;
    private GamepadEx GP1;

    private DcMotorEx Shooter1;

    private DcMotor Intake;

    private DcMotor PassThrough;
    private Servo feed1;

    @Override
    public void runOpMode() {
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        PassThrough = hardwareMap.get(DcMotor.class,"PassThrough");
        feed1 = hardwareMap.get(Servo.class, "feed1");


        Shooter1 = hardwareMap.get(DcMotorEx.class, "Shooter1");
        Shooter1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Shooter1.setVelocityPIDFCoefficients(20.0, 0.0, 0.0, 12.0);
        GP1 = new GamepadEx(gamepad1);
        waitForStart();

        while (opModeIsActive()) {
            GP1.readButtons();
            Shooter1.setVelocity(TargetVelocity);

            double currentVelocity = Shooter1.getVelocity();
            boolean inGoodRange = Math.abs(TargetVelocity - currentVelocity) <= MARGIN;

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
                TargetVelocity += 100;
            }

            if(GP1.wasJustPressed(GamepadKeys.Button.DPAD_DOWN))
            {
                TargetVelocity -= 100;
            }
            Intake.setPower(GP1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER));
            PassThrough.setPower(GP1.getRightY());

            telemetry.addData("Current Velocity", currentVelocity);
            telemetry.addData("In Good Range", inGoodRange);
            telemetry.addData("velocity: ", TargetVelocity);
            telemetry.update();
        }
    }
}