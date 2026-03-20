// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.*;

public class RobotContainer {
  public Drivetrain drivetrain = new Drivetrain();
  public Intake intake = new Intake();

  Autos autos = new Autos();
  Command main = autos.MainAuto();

  public final CommandXboxController driverController = 
    new CommandXboxController(Constants.driverControllerPort);

  public final CommandXboxController manipulatorController = 
    new CommandXboxController(Constants.manipulatorControllerPort);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    driverController.povUp().whileFalse(drivetrain.runEnd(
      () -> drivetrain.Move(driverController.getLeftY(), driverController.getLeftX()),
      () -> drivetrain.Stop()));
    manipulatorController.x().whileTrue(intake.runEnd(
      () -> intake.Move(false),
      () -> intake.Stop()));
    manipulatorController.y().whileTrue(intake.runEnd(
      () -> intake.Move(true),
      () -> intake.Stop()));
  }

  public Command getAutonomousCommand() {
    return main;
  }
}
