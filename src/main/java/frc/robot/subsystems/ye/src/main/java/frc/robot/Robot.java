// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.util.sendable.SendableRegistry;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
package frc.robot;



import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;

import edu.wpi.first.wpilibj.Joystick;

import edu.wpi.first.wpilibj.TimedRobot;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;



public class Robot extends TimedRobot {

    // Change these IDs to match your CAN IDs

    private static final int LEFT_MASTER_ID  = 1;

    private static final int RIGHT_MASTER_ID = 2;



    private WPI_TalonSRX leftMaster;

    private WPI_TalonSRX rightMaster;

    private DifferentialDrive drive;

    private Joystick driverJoystick;



    @Override

    public void robotInit() {

        leftMaster  = new WPI_TalonSRX(LEFT_MASTER_ID);

        rightMaster = new WPI_TalonSRX(RIGHT_MASTER_ID);



        // If your right side motors are physically inverted, flip this as needed

        rightMaster.setInverted(true);



        // Create WPILib DifferentialDrive with left and right leader motor controllers

        drive = new DifferentialDrive(leftMaster, rightMaster);



        // Joystick on USB port 0

        driverJoystick = new Joystick(0);



        // (Optional) configure neutral modes, ramp rates, etc. via CTRE API here

        // e.g. leftMaster.configOpenloopRamp(0.2);

    }



    @Override

    public void teleopPeriodic() {

        // Typical arcade drive: forward/back on axis 1, rotation on axis 2 (adjust axes as needed)

        double forward = -driverJoystick.getRawAxis(1); // invert joystick Y if needed

        double turn    =  driverJoystick.getRawAxis(2);



        // Deadband (simple)

        forward = Math.abs(forward) > 0.05 ? forward : 0.0;

        turn    = Math.abs(turn)    > 0.05 ? turn    : 0.0;



        // Drive the robot

        drive.arcadeDrive(forward, turn);

    }



    @Override

    public void disabledInit() { /* optional cleanup */ }



    @Override

    public void autonomousInit() { /* optional autonomous setup */ }



    @Override

    public void testPeriodic() { /* optional */ }

}


/**
 * This is a demo program showing the use of the DifferentialDrive class. Runs the motors with
 * arcade steering.
 */
public class Robot extends TimedRobot {
  private final PWMSparkMax m_leftMotor = new PWMSparkMax(0);
  private final PWMSparkMax m_rightMotor = new PWMSparkMax(1);
  private final DifferentialDrive m_robotDrive =
      new DifferentialDrive(m_leftMotor::set, m_rightMotor::set);
  private final Joystick m_stick = new Joystick(0);

  /** Called once at the beginning of the robot program. */
  public Robot() {
    SendableRegistry.addChild(m_robotDrive, m_leftMotor);
    SendableRegistry.addChild(m_robotDrive, m_rightMotor);

    // We need to invert one side of the drivetrain so that positive voltages
    // result in both sides moving forward. Depending on how your robot's
    // gearbox is constructed, you might have to invert the left side instead.
    m_rightMotor.setInverted(true);
  }

  @Override
  public void teleopPeriodic() {
    // Drive with arcade drive.
    // That means that the Y axis drives forward
    // and backward, and the X turns left and right.
    m_robotDrive.arcadeDrive(-m_stick.getY(), -m_stick.getX());
  }
}
