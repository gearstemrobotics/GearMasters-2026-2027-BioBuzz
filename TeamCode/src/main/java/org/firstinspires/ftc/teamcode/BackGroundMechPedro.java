
/*
package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;

// Import your project's generated Constants file (commonly located in pedroPathing or pedro folder)
import org.firstinspires.ftc.teamcode.pedroPathing.Constants; // Adjust package if your Constants file is elsewhere

public class BackGroundMechPedro implements Runnable {
    private boolean isRunning = true;
    private Follower follower;
    private GamepadEx GP;

    public BackGroundMechPedro(GamepadEx gamepad1, HardwareMap hardwareMap) {
        GP = gamepad1;
        // In newer Pedro Pathing versions, the Follower is built using your Constants.create() method
        follower = Constants.create(hardwareMap);
    }

    @Override
    public void run() {
        while (isRunning) {
            // Reset position / heading to zero on button A
            if (GP.getButton(GamepadKeys.Button.A)) {
                follower.setPose(new Pose(0, 0, 0));
            }

            // Standard joystick values
            double forward = -GP.getLeftY();
            double lateral = GP.getLeftX();
            double turn = -GP.getRightX();

            // Slow-mode multiplier (Left Bumper)
            if (GP.getButton(GamepadKeys.Button.LEFT_BUMPER)) {
                forward *= 0.25;
                lateral *= 0.25;
                turn *= 0.25;
            }

            // Right Bumper held = Robot-Centric, Released = Field-Centric driving via Pedro
            if (GP.getButton(GamepadKeys.Button.RIGHT_BUMPER)) {
                follower.manual(forward, lateral, turn); // Robot centric
            } else {
                // Field centric manual drive command
                com.pedropathing.drivetrain.DrivePowers powers =
                        com.pedropathing.follower.ManualDrive.fieldCentric(forward, lateral, turn, follower.pose().heading());
                follower.manual(powers);
            }

            // Crucial: Must update the follower loop continuously
            follower.update();
        }
    }

    public void stop() {
        isRunning = false;
    }
}

 */