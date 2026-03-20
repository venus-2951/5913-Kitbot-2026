// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.*;

public class Autos {
    Drivetrain drivetrain = new Drivetrain();
    Intake intake = new Intake();

    public Command MainAuto() {
        return Commands.sequence(
                drivetrain.moveCommand(0.5, 0).withTimeout(1),
                drivetrain.moveCommand(0, 0.5).withTimeout(0.5),
                drivetrain.moveCommand(0.5, 0).withTimeout(1),
                Commands.parallel(
                    drivetrain.moveCommand(0.2, 0),
                    intake.intakeCommand(false)).withTimeout(2.5),
                Commands.parallel(
                    drivetrain.moveCommand(-0.5, 0).withTimeout(1.5)),
                    intake.stopCommand());
    }

    public Command KillTheDrivers() {
        return Commands.sequence(
                drivetrain.moveCommand(0, -1).withTimeout(0.5),
                Commands.parallel(
                    drivetrain.moveCommand(1, 0),
                    intake.intakeCommand(false)).withTimeout(5));
                
    }
}
