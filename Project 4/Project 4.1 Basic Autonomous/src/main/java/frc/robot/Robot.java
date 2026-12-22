// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.Timer;

public class Robot extends TimedRobot {
  private static final double kDriveSeconds = 5.0;
  private static final double kForwardInput = 0.5;

  private final RomiDrivetrain mDrivetrain = new RomiDrivetrain();
  private final Timer mAutoTimer = new Timer();

  @Override
  public void autonomousInit() {
    mAutoTimer.restart();
  }

  @Override
  public void autonomousPeriodic() {
    double forward = mAutoTimer.hasElapsed(kDriveSeconds) ? 0.0 : kForwardInput;
    mDrivetrain.arcadeDrive(forward, 0.0);
  }

  @Override
  public void autonomousExit() {
    mAutoTimer.stop();
    mDrivetrain.arcadeDrive(0.0, 0.0);
  }

  @Override
  public void teleopPeriodic() {
    // This exercise only drives during Autonomous.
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
