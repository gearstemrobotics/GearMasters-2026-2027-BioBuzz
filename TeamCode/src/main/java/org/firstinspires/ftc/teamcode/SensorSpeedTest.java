package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.gamepad.ButtonReader;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.TouchSensor;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;



import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import android.graphics.Color;

import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp()
public class SensorSpeedTest extends OpMode {

    private static ElapsedTime stopWatch = new ElapsedTime();
    private NormalizedColorSensor color1;
    private NormalizedColorSensor color2;
    private NormalizedColorSensor color3;

    double tempTime = 0;



    @Override
    public void init() {
        color1 = hardwareMap.get(NormalizedColorSensor.class, "color1");
        color2 = hardwareMap.get(NormalizedColorSensor.class, "color2");
        color3 = hardwareMap.get(NormalizedColorSensor.class, "color3");


    }

    @Override
    public void loop() {
        stopWatch.reset();

        NormalizedRGBA colors1 = color1.getNormalizedColors();
        NormalizedRGBA colors2 = color2.getNormalizedColors();
        NormalizedRGBA colors3 = color3.getNormalizedColors();
        tempTime = stopWatch.milliseconds();



        telemetry.addData("color1: ", colors1.red);
        telemetry.addData("color2: ", colors2.red);
         telemetry.addData("color3: ", colors3.red);
        telemetry.addData("read time: " ,tempTime);


    }
}


