// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.AnalogGyro;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.DifferentialDriveOdometry;
import edu.wpi.first.wpilibj.simulation.DifferentialDrivetrainSim;
import edu.wpi.first.wpilibj.simulation.EncoderSim;
import edu.wpi.first.wpilibj.simulation.DifferentialDrivetrainSim.KitbotGearing;
import edu.wpi.first.wpilibj.simulation.DifferentialDrivetrainSim.KitbotMotor;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.math.system.LinearSystem;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.numbers.N2;

public class RomiDrivetrain extends SubsystemBase {

  public enum DriveMode {
    SLOW,
    NORMAL,
    FAST
  }

  private DriveMode mDriveMode = DriveMode.NORMAL;

  // Romi Encoder Constants
  private static final double kCountsPerRevolution = 1440.0;
  private static final double kWheelDiameterInch = 2.75591; // 70 mm

  // The Romi has the left and right motors set to
  // PWM channels 0 and 1 respectively
  private final Spark mLeftMotor = new Spark(0);
  private final Spark mRightMotor = new Spark(1);

  // The Romi has onboard encoders that are hardcoded
  // to use DIO pins 4/5 and 6/7 for the left and right
  private final Encoder mLeftEncoder = new Encoder(4, 5);
  private final Encoder mRightEncoder = new Encoder(6, 7);

  // Set up the differential drive controller
  private final DifferentialDrive mDiffDrive = new DifferentialDrive(mLeftMotor, mRightMotor);


  // SIMULATION STUFF

  private final EncoderSim mLeftEncoderSim = new EncoderSim(mLeftEncoder);
  private final EncoderSim mRightEncoderSim = new EncoderSim(mRightEncoder);

  private final RomiGyro mGyro = new RomiGyro();
  private final LinearSystem<N2, N2, N2> mDrivetrainSystem = LinearSystemId.identifyDrivetrainSystem(1.98, 0.2, 1.5, 0.3);
  private final DifferentialDrivetrainSim mDrivetrainSimulator =new DifferentialDrivetrainSim(mDrivetrainSystem, DCMotor.getCIM(2), 8, 0.787, 0.0762, null);

  private Field2d mField = new Field2d();

  private final DifferentialDriveOdometry mOdometry =
      new DifferentialDriveOdometry(Rotation2d.fromDegrees(0), 0.0, 0.0);



  /** Creates a new RomiDrivetrain. */
  public RomiDrivetrain() {
    // The simulated wheel distances and Field2d pose both use meters.
    double metersPerPulse = Math.PI * Units.inchesToMeters(kWheelDiameterInch) / kCountsPerRevolution;
    mLeftEncoder.setDistancePerPulse(metersPerPulse);
    mRightEncoder.setDistancePerPulse(metersPerPulse);
    SmartDashboard.putData("Field", mField);
    resetEncoders();
  }

  /**
   * Commands the drivetrain through an arcade drive style.
   * @param xaxisSpeed The speed at which the robot goes forward and backward. Should be a number between -1 and 1.
   * @param zaxisRotate The turn input from -1 to 1. Positive turns counterclockwise.
   */
  public void arcadeDrive(double xaxisSpeed, double zaxisRotate) {
    // Cap the mixed wheel outputs so the same mode limits steering and forward travel.
    mDiffDrive.setMaxOutput(switch (mDriveMode) {
      case SLOW -> 0.50;
      case NORMAL -> 0.75;
      case FAST -> 1.00;
    });
    mDiffDrive.arcadeDrive(xaxisSpeed, zaxisRotate);
  }

  public void setDriveMode(DriveMode mode) {
    mDriveMode = mode;
  }

  public void resetEncoders() {
    mLeftEncoder.reset();
    mRightEncoder.reset();
  }

  public double getLeftDistanceInch() {
    return Units.metersToInches(mLeftEncoder.getDistance());
  }

  public double getRightDistanceInch() {
    return Units.metersToInches(mRightEncoder.getDistance());
  }

  @Override
  public void simulationPeriodic() {
    mDrivetrainSimulator.setInputs(mLeftMotor.get() * RobotController.getInputVoltage(), mRightMotor.get() * RobotController.getInputVoltage());
    mDrivetrainSimulator.update(0.02);
    
    mLeftEncoderSim.setDistance(mDrivetrainSimulator.getLeftPositionMeters());
    mRightEncoderSim.setDistance(mDrivetrainSimulator.getRightPositionMeters());
    mLeftEncoderSim.setRate(mDrivetrainSimulator.getLeftVelocityMetersPerSecond());
    mRightEncoderSim.setRate(mDrivetrainSimulator.getRightVelocityMetersPerSecond());

    mGyro.setPosY(-mDrivetrainSimulator.getHeading().getDegrees());
  }

  @Override
  public void periodic() {
    // The Romi gyro counts clockwise, while WPILib field headings count counterclockwise.
    Rotation2d heading = Rotation2d.fromDegrees(-mGyro.getAngleY());
    mOdometry.update(heading, mLeftEncoder.getDistance(), mRightEncoder.getDistance());
    mField.setRobotPose(mOdometry.getPoseMeters());
  }
}
