// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.GenericHID.Hand;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;

public class Robot extends TimedRobot {
  private final RomiDrivetrain mDrivetrain = new RomiDrivetrain();
  private final XboxController mController = new XboxController(0);

  @Override
  public void teleopPeriodic() {
    double forward = -mController.getY(Hand.kLeft);
    // WPILib 2021 treats a clockwise turn as positive.
    double turn = mController.getX(Hand.kRight);
    mDrivetrain.arcadeDrive(forward, turn);
  }

  @Override
  public void autonomousPeriodic() {
    mDrivetrain.arcadeDrive(0.0, 0.0);
  }

  @Override
  public void disabledInit() {
    mDrivetrain.arcadeDrive(0.0, 0.0);
  }

  @Override
  public void testInit() {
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
