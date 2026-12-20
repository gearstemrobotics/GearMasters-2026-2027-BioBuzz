package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.gamepad.ButtonReader;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.TouchSensor;
import com.qualcomm.robotcore.hardware.CRServo;


import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@TeleOp()
public class motorTest extends OpMode {

    private boolean shootMode = false;
    private double TargetTarget = 0.0;
    private boolean onOff = false;
    private Servo feed1;

    private Servo ramp;
    private CRServo feed2;


    private double TargetVelocity = 1000.0;
    private static final double margin = 20.0;
    private DcMotorEx Shooter1;
    private DcMotorEx Shooter2;

    private DcMotor Intake;

    private DcMotor PassThrough;

    private DcMotor FrontLeft;
    private DcMotor FrontRight;
    private DcMotor BackLeft;
    private DcMotor BackRight;
    double shooterSpeed = 0.5;
    boolean shooterOn = false;
    // private ColorSensor color;
    // private DistanceSensor distance;
    //private TouchSensor touchSen;
    private GamepadEx GP1;
    private GamepadEx GP2;

    @Override
    public void init() {
        feed1 = hardwareMap.get(Servo.class, "feed1");
        ramp = hardwareMap.get(Servo.class, "ramp");
        feed2 = hardwareMap.get(CRServo.class, "feed2");

        Shooter1 = hardwareMap.get(DcMotorEx.class, "Shooter1");
        Shooter2 = hardwareMap.get(DcMotorEx.class, "Shooter2");

        Intake = hardwareMap.get(DcMotor.class, "Intake");
        PassThrough = hardwareMap.get(DcMotor.class,"PassThrough");

        FrontLeft = hardwareMap.get(DcMotor.class, "FrontLeft");
        FrontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        BackLeft = hardwareMap.get(DcMotor.class, "BackLeft");
        BackRight = hardwareMap.get(DcMotor.class, "BackRight");

        //  touchSen = hardwareMap.get(TouchSensor.class, "TouchSen");
        //  color = hardwareMap.get(ColorSensor.class, "Color");
        // distance = hardwareMap.get(DistanceSensor.class, "distance");
        GP1 = new GamepadEx(gamepad1);
        GP2 = new GamepadEx(gamepad2);
        GP1.readButtons();
        GP2.readButtons();


        Shooter1.setDirection(DcMotorSimple.Direction.REVERSE);
        Shooter1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Shooter2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

//1940
        //f = 16.89 == 32767/MaxV
        //p = 1.689 = 0.1*f
        //i = 0.1689 = 0.1*p
        //d start at 0

        //D dampens the movement

        //settles below increase F
        //slow to recover increase p
        //ociliats lower p and i
        //

        //2060
        //f 15.906
        // p 1.590
        // i 0.159

        //Shooter1.setVelocityPIDFCoefficients(1.090, 0.0, 0.0, 10.906);
        Shooter1.setVelocityPIDFCoefficients(15.906, 3.906, 0.0, 1.906);
        //15 3 1
        //11 2 1
        //10 3 5
        // 8 3 7
        //FrontLeft.setDirection(DcMotor.Direction.REVERSE);
        FrontRight.setDirection(DcMotor.Direction.REVERSE);
        // BackLeft.setDirection(DcMotor.Direction.REVERSE);
        BackRight.setDirection(DcMotor.Direction.REVERSE);

    }

    @Override
    public void loop() {
        GP1.readButtons();
        GP2.readButtons();

        if(GP1.wasJustPressed(GamepadKeys.Button.B))
        {
            if(onOff)
            {
                onOff = false;
            }
            else
            {
                onOff = true;
            }
        }

        if(GP1.isDown(GamepadKeys.Button.A))
        {
            shootMode = true;
        }
        else
        {
            shootMode = false;
        }

        if(GP1.wasJustReleased(GamepadKeys.Button.A))
        {
            feed1.setPosition(0);
        }




       // PassThrough.setPower(GP1.getRightY());
        if(GP1.wasJustPressed(GamepadKeys.Button.X))
        {
            feed1.setPosition(1);
        }

        if(GP1.wasJustPressed(GamepadKeys.Button.Y))
        {
            feed1.setPosition(0);
        }



        if(GP1.wasJustPressed(GamepadKeys.Button.RIGHT_BUMPER))
        {
            ramp.setPosition(1);
        }

        if(GP1.wasJustPressed(GamepadKeys.Button.LEFT_BUMPER))
        {
            ramp.setPosition(0);
        }
        //feed1.setPower(-GP1.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER));
       // feed2.setPower(-GP1.getRightY());

        Intake.setPower(GP1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER));
        PassThrough.setPower(GP1.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER));
        //Intake.setPower(-GP1.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER));


        /*
        if(GP1.wasJustPressed(GamepadKeys.Button.DPAD_UP))
        {
            shooterSpeed += 0.01;
        }

        if(GP1.wasJustPressed(GamepadKeys.Button.DPAD_DOWN))
        {
            shooterSpeed -= 0.01;
        }

        if(shooterOn)
        {
            Shooter1.setPower(shooterSpeed);
        }
        else
        {
            Shooter1.setPower(0);
        }

        if (GP1.wasJustPressed(GamepadKeys.Button.A))
    {
        if(shooterOn)
        {
            shooterOn = false;
        }
        else
        {
            shooterOn = true;
        }
    }
        
        if(GP1.wasJustPressed(GamepadKeys.Button.B))
        {
            shooterSpeed = -shooterSpeed;
        }

         */
        if(onOff){
            Shooter1.setVelocity(TargetVelocity);
            Shooter2.setVelocity(TargetVelocity);

        }
        else
        {
            Shooter1.setVelocity(0);
            Shooter2.setVelocity(0);
           // Shooter1.setVelocity(TargetVelocity);
           // Shooter2.setVelocity(TargetVelocity);

        }



        double currentVelocity = Shooter1.getVelocity();
        boolean inGoodRange = Math.abs(TargetVelocity - currentVelocity) <= margin;

        PassThrough.setPower(GP1.getRightY());
       // Shooter1.setPower(GP1.getLeftY());
       // Shooter2.setPower(GP1.getRightX());

        if(GP1.wasJustPressed(GamepadKeys.Button.DPAD_UP))
        {
            TargetVelocity += 10;
        }

        if(GP1.wasJustPressed(GamepadKeys.Button.DPAD_DOWN))
        {
            TargetVelocity -= 10;
        }

            double pivot = GP2.getRightX();
            double horizontal = GP2.getLeftX();
            double vertical = GP2.getLeftY();

            if (GP2.isDown(GamepadKeys.Button.RIGHT_STICK_BUTTON))
            {
                FrontRight.setPower((-pivot + (vertical - horizontal)) * 0.5);
                BackRight.setPower((-pivot + vertical + horizontal) * 0.5);
                FrontLeft.setPower((pivot + vertical + horizontal) * 0.5);
                BackLeft.setPower((pivot + (vertical - horizontal)) * 0.5);
            }
            else if (GP2.isDown(GamepadKeys.Button.LEFT_STICK_BUTTON))
             {
                FrontRight.setPower((-pivot + (vertical - horizontal)) * 0.25);
                BackRight.setPower((-pivot + vertical + horizontal) * 0.25);
                FrontLeft.setPower((pivot + vertical + horizontal) * 0.25);
                BackLeft.setPower((pivot + (vertical - horizontal)) * 0.25);
            }
            else
            {
                FrontRight.setPower((-pivot + (vertical - horizontal)) * 1);
                BackRight.setPower((-pivot + vertical + horizontal) * 1);
                FrontLeft.setPower((pivot + vertical + horizontal) * 1);
                BackLeft.setPower((pivot + (vertical - horizontal)) * 1);
            }

        if(GP2.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0)

        {
            FrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            FrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            BackRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            BackLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        }
        else
        {
            FrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
            FrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
            BackRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
            BackLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        }



        if (shootMode)
        {
            feed1.setPosition(1);
            if(inGoodRange)
            {

                PassThrough.setPower(-1);

            }
        }





        // Arm.setPower(power);
        // telemetry.addData("power1", power);
        // telemetry.addData("Touched", touchSen.getValue());
        //telemetry.addData("Red", color.red());
        //telemetry.addData("Green", color.green());
        telemetry.addData("current velocity: ", currentVelocity);
        telemetry.addData("in good range: ", inGoodRange);
        telemetry.addData("velocity target: ", TargetVelocity);
        //telemetry.addData("speed", shooterSpeed);
        //telemetry.addData("Distance", distance.getDistance(DistanceUnit.CM));
    }
}


