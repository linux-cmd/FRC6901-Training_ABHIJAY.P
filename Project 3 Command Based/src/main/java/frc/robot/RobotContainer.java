// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystems.RomiDrivetrain;
import frc.robot.subsystems.RomiDrivetrain.DriveMode;

public class RobotContainer {
  private final RomiDrivetrain m_romiDrivetrain = new RomiDrivetrain();
  private final CommandXboxController m_controller = new CommandXboxController(0);

  public RobotContainer() {
    m_romiDrivetrain.setDefaultCommand(m_romiDrivetrain.runEnd(this::drive, m_romiDrivetrain::stop));
    configureButtonBindings();
  }

  private void drive() {
    if (DriverStation.isTeleopEnabled()) {
      m_romiDrivetrain.arcadeDrive(-m_controller.getLeftY(), -m_controller.getRightX());
    } else {
      m_romiDrivetrain.stop();
    }
  }

  private void configureButtonBindings() {
    Trigger teleop = new Trigger(DriverStation::isTeleopEnabled);
    Trigger slow = m_controller.x();
    Trigger normal = m_controller.a();
    teleop.onTrue(Commands.runOnce(() -> m_romiDrivetrain.setDriveMode(DriveMode.NORMAL)));

    // Match Project 2 when multiple speed buttons are held. The buttons only change the cap.
    slow.and(teleop).onTrue(Commands.runOnce(() -> m_romiDrivetrain.setDriveMode(DriveMode.SLOW)));
    normal.and(teleop).and(slow.negate())
        .onTrue(Commands.runOnce(() -> m_romiDrivetrain.setDriveMode(DriveMode.NORMAL)));
    m_controller.b().and(teleop).and(slow.negate()).and(normal.negate())
        .onTrue(Commands.runOnce(() -> m_romiDrivetrain.setDriveMode(DriveMode.FAST)));
  }

  public Command getAutonomousCommand() {
    return m_romiDrivetrain.run(m_romiDrivetrain::stop).withName("Idle autonomous");
  }
}
