// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;

/** Drives the Romi with the gamepad during Teleop. */
public class Robot extends TimedRobot {

  private final RomiDrivetrain mDrivetrain = new RomiDrivetrain();
  private final XboxController mController = new XboxController(0);

  @Override
  public void autonomousPeriodic() {
    // This lesson is driver control only. Keep the watchdog fed with zero output.
    mDrivetrain.arcadeDrive(0.0, 0.0);
  }

  @Override
  public void teleopPeriodic() {
    // The stick calls up negative. The Romi calls it forward.
    double forward = -mController.getLeftY();
    // Right on the stick is positive, but the drivetrain counts left turns as positive.
    double turn = -mController.getRightX();
    mDrivetrain.arcadeDrive(forward, turn);
  }

  @Override
  public void teleopExit() {
    // Clear the last drive command when driver control ends.
    mDrivetrain.arcadeDrive(0.0, 0.0);
  }

  @Override
  public void robotPeriodic() {
    mDrivetrain.periodic();
  }

  @Override
  public void simulationPeriodic() {
    mDrivetrain.simulationPeriodic();
  }
}
