// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Motor extends SubsystemBase {

  private TalonFX m_motor;
  private DutyCycleOut dutyCycleOut;
  /** Creates a new ExampleSubsystem. */
  public Motor () {

  m_motor = new TalonFX(21);
  dutyCycleOut = new DutyCycleOut(0);
  }

  public void MotorMove(double speed) {
    m_motor.setControl(dutyCycleOut.withOutput(speed));
  }

  public void MotorStop() {
    m_motor.setControl(dutyCycleOut.withOutput(0));
  }

  /**
   * Example \command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    
    SmartDashboard.putNumber(
        "Motor speed", m_motor.getPosition().getValueAsDouble());
  
    SmartDashboard.putNumber(
        "Motor Voltage", m_motor.getMotorVoltage().getValueAsDouble());

    double end_time = Timer.getTimestamp();
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}

