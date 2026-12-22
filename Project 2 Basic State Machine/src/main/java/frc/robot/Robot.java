// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import frc.robot.RomiDrivetrain.DriveMode;

public class Robot extends TimedRobot {
  private final RomiDrivetrain mDrivetrain = new RomiDrivetrain();
  private final XboxController mController = new XboxController(0);

  @Override
  public void autonomousPeriodic() {
    mDrivetrain.arcadeDrive(0.0, 0.0);
  }

  @Override
  public void teleopInit() {
    mDrivetrain.setDriveMode(DriveMode.NORMAL);
  }

  @Override
  public void teleopPeriodic() {
    // If two buttons are down, give the slower mode priority.
    if (mController.getXButton()) {
      mDrivetrain.setDriveMode(DriveMode.SLOW);
    } else if (mController.getAButton()) {
      mDrivetrain.setDriveMode(DriveMode.NORMAL);
    } else if (mController.getBButton()) {
      mDrivetrain.setDriveMode(DriveMode.FAST);
    }

    mDrivetrain.arcadeDrive(-mController.getLeftY(), -mController.getRightX());
  }

  @Override
  public void teleopExit() {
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
