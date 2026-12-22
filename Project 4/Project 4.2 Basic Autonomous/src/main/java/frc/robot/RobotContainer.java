// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.RomiDrivetrain;

public class RobotContainer {
  private static final double kDriveSeconds = 5.0;
  private static final double kForwardInput = 0.5;

  private final RomiDrivetrain m_romiDrivetrain = new RomiDrivetrain();

  public Command getAutonomousCommand() {
    return Commands.sequence(
            m_romiDrivetrain.runOnce(() -> m_romiDrivetrain.arcadeDrive(kForwardInput, 0.0)),
            Commands.waitSeconds(kDriveSeconds))
        // Stop even if Disabled or Teleop cancels the wait halfway through.
        .finallyDo(m_romiDrivetrain::stop)
        .withName("Drive forward for five seconds");
  }
}
