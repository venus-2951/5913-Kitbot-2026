// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants;

public class Intake extends SubsystemBase {
  public final CommandXboxController manipulatorController = 
    new CommandXboxController(Constants.manipulatorControllerPort);

  private TalonSRX motor1 = new TalonSRX(Constants.intake1ID);
  private TalonSRX motor2 = new TalonSRX(Constants.intake2ID);

  public Intake() {
    motor1.configFactoryDefault();
    motor2.configFactoryDefault();

    motor1.setInverted(false);
    motor2.setInverted(true);

    motor1.clearStickyFaults();
    motor2.clearStickyFaults();

    motor1.setNeutralMode(NeutralMode.Brake);
    motor2.setNeutralMode(NeutralMode.Brake);
  }

  @Override
  public void periodic() {}

  public void Move(boolean direction) {
    if(direction) {
      motor1.set(ControlMode.PercentOutput, Constants.intakeSpeed);
      motor2.set(ControlMode.PercentOutput, Constants.intakeSpeed);
    }
    else {
      motor1.set(ControlMode.PercentOutput, -Constants.intakeSpeed);
      motor2.set(ControlMode.PercentOutput, -Constants.intakeSpeed);
    }
  } 

  public void Stop() {
    motor1.set(ControlMode.PercentOutput, 0);
    motor2.set(ControlMode.PercentOutput, 0);
  }

  public Command intakeCommand(boolean direction) {
      return this.run(() -> Move(direction));
  }

  public Command stopCommand() {
    return this.run(() -> Stop());
  }
}
