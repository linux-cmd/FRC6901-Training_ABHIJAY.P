// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.PIDCommand;
import frc.robot.subsystems.RomiDrivetrain;

public class RobotContainer {
  private static final double kGoalInches = 36.0;
  private static final double kMaxOutput = 0.55;
  private static final double kTimeoutSeconds = 5.0;
  private static final double kP = 0.05;
  private static final double kD = 0.003;

  private final RomiDrivetrain m_romiDrivetrain = new RomiDrivetrain();

  // The training exercise uses PIDCommand, which is deprecated in WPILib 2026.
  @SuppressWarnings("removal")
  public Command getAutonomousCommand() {
    PIDController controller = new PIDController(kP, 0.0, kD);
    controller.setTolerance(1.0, 3.0);

    return new PIDCommand(
            controller,
            m_romiDrivetrain::getDistanceInch,
            kGoalInches,
            output -> m_romiDrivetrain.setForwardSpeed(
                MathUtil.clamp(output, -kMaxOutput, kMaxOutput)),
            m_romiDrivetrain)
        .until(controller::atSetpoint)
        .withTimeout(kTimeoutSeconds)
        .finallyDo(m_romiDrivetrain::stop)
        .withName("Drive to encoder distance");
  }

  public void resetEncoders() {
    m_romiDrivetrain.resetEncoders();
  }
}
