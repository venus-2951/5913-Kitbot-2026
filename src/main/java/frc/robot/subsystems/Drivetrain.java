// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants;

public class Drivetrain extends SubsystemBase {
  public boolean active = false;

  public final CommandXboxController driverController = 
    new CommandXboxController(Constants.driverControllerPort);

  private TalonSRX LFmotor = new TalonSRX(Constants.drivetrainLFID);
  private TalonSRX LBmotor = new TalonSRX(Constants.drivetrainLBID);
  private TalonSRX RFmotor = new TalonSRX(Constants.drivetrainRFID);
  private TalonSRX RBmotor = new TalonSRX(Constants.drivetrainRBID);

  public Drivetrain() {
    LFmotor.configFactoryDefault();
    LBmotor.configFactoryDefault();
    RFmotor.configFactoryDefault();
    RBmotor.configFactoryDefault();

    LFmotor.setInverted(false);
    LBmotor.setInverted(false);
    RFmotor.setInverted(true);
    RBmotor.setInverted(true);

    LFmotor.clearStickyFaults();
    LBmotor.clearStickyFaults();
    RFmotor.clearStickyFaults();
    RBmotor.clearStickyFaults();

    LFmotor.setNeutralMode(NeutralMode.Brake);
    LBmotor.setNeutralMode(NeutralMode.Brake);
    RFmotor.setNeutralMode(NeutralMode.Brake);
    RBmotor.setNeutralMode(NeutralMode.Brake);
  }

  @Override
  public void periodic() {
    SmartDashboard.putBoolean("Drive", active);
    SmartDashboard.putNumber("Left Stick X", driverController.getLeftX());
    SmartDashboard.putNumber("Left Stick Y", driverController.getLeftY());
  }

  public void Move(double y, double x) {
    LFmotor.set(ControlMode.PercentOutput, Constants.driveMaxSpeed * (y + x));
    LBmotor.set(ControlMode.PercentOutput, Constants.driveMaxSpeed * (y + x));
    RFmotor.set(ControlMode.PercentOutput, Constants.driveMaxSpeed * (y - x));
    RBmotor.set(ControlMode.PercentOutput, Constants.driveMaxSpeed * (y - x));
    active = true;
  }

  public void Stop() {
    LFmotor.set(ControlMode.PercentOutput, 0);
    LBmotor.set(ControlMode.PercentOutput, 0);
    RFmotor.set(ControlMode.PercentOutput, 0);
    RBmotor.set(ControlMode.PercentOutput, 0);
    active = false;
  }

  public Command moveCommand(double y, double x) {
    return this.run(() -> Move(y, x));
  }

  public Command stopCommand() {
    return this.run(() -> Stop());
  }
}