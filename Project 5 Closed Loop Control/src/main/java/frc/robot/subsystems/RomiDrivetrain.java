// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj.simulation.DifferentialDrivetrainSim;
import edu.wpi.first.wpilibj.simulation.EncoderSim;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class RomiDrivetrain extends SubsystemBase {
  private static final double kCountsPerRevolution = 1440.0;
  private static final double kWheelDiameterInch = 2.75591; // 70 mm

  // The Romi's motor PWM channels and encoder DIO channels are built in.
  private final Spark m_leftMotor = new Spark(0);
  private final Spark m_rightMotor = new Spark(1);
  private final Encoder m_leftEncoder = new Encoder(4, 5);
  private final Encoder m_rightEncoder = new Encoder(6, 7);
  private final DifferentialDrive m_diffDrive = new DifferentialDrive(m_leftMotor, m_rightMotor);

  // Use the same desktop drivetrain model as Project 1.
  private final DifferentialDrivetrainSim m_sim =
      new DifferentialDrivetrainSim(
          LinearSystemId.identifyDrivetrainSystem(1.98, 0.2, 1.5, 0.3),
          DCMotor.getCIM(2), 8, 0.787, 0.0762, null);
  private final EncoderSim m_leftEncoderSim = new EncoderSim(m_leftEncoder);
  private final EncoderSim m_rightEncoderSim = new EncoderSim(m_rightEncoder);
  private final Field2d m_field = new Field2d();
  private double m_leftEncoderZeroMeters;
  private double m_rightEncoderZeroMeters;
  private double m_forwardSpeed;
  private double m_turnSpeed;

  public RomiDrivetrain() {
    // Let the PID output set motor effort directly, even for small corrections.
    m_diffDrive.setDeadband(0.0);
    double inchesPerPulse = Math.PI * kWheelDiameterInch / kCountsPerRevolution;
    m_leftEncoder.setDistancePerPulse(inchesPerPulse);
    m_rightEncoder.setDistancePerPulse(inchesPerPulse);
    resetEncoders();
    if (RobotBase.isSimulation()) {
      SmartDashboard.putData("Field", m_field);
    }
  }

  public void arcadeDrive(double forward, double turn) {
    setForwardSpeed(forward);
    setTurnSpeed(turn);
    m_diffDrive.arcadeDrive(m_forwardSpeed, m_turnSpeed, false);
  }

  public void setForwardSpeed(double speed) {
    m_forwardSpeed = speed;
  }

  public void setTurnSpeed(double speed) {
    m_turnSpeed = speed;
  }

  public void stop() {
    setForwardSpeed(0.0);
    setTurnSpeed(0.0);
    m_diffDrive.stopMotor();
  }

  public void resetEncoders() {
    m_leftEncoder.reset();
    m_rightEncoder.reset();
    if (RobotBase.isSimulation()) {
      // Zero the readings without moving the simulated robot back to the origin.
      m_leftEncoderZeroMeters = m_sim.getLeftPositionMeters();
      m_rightEncoderZeroMeters = m_sim.getRightPositionMeters();
    }
  }

  public double getLeftDistanceInch() {
    return m_leftEncoder.getDistance();
  }

  public double getRightDistanceInch() {
    return m_rightEncoder.getDistance();
  }

  public double getDistanceInch() {
    return (getLeftDistanceInch() + getRightDistanceInch()) / 2.0;
  }

  @Override
  public void periodic() {
    m_diffDrive.arcadeDrive(m_forwardSpeed, m_turnSpeed, false);
    SmartDashboard.putNumber("Distance", getDistanceInch());
  }

  @Override
  public void simulationPeriodic() {
    double batteryVoltage = RobotController.getInputVoltage();
    m_sim.setInputs(m_leftMotor.get() * batteryVoltage, m_rightMotor.get() * batteryVoltage);
    m_sim.update(0.02);

    m_leftEncoderSim.setDistance(
        Units.metersToInches(m_sim.getLeftPositionMeters() - m_leftEncoderZeroMeters));
    m_rightEncoderSim.setDistance(
        Units.metersToInches(m_sim.getRightPositionMeters() - m_rightEncoderZeroMeters));
    m_leftEncoderSim.setRate(Units.metersToInches(m_sim.getLeftVelocityMetersPerSecond()));
    m_rightEncoderSim.setRate(Units.metersToInches(m_sim.getRightVelocityMetersPerSecond()));
    m_field.setRobotPose(m_sim.getPose());
  }
}
