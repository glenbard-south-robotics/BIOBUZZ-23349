package org.firstinspires.ftc.teamcode.subsystems.coordinators

import com.pedropathing.ivy.CommandBuilder
import com.pedropathing.ivy.commands.Commands.waitMs
import com.pedropathing.ivy.commands.Commands.waitUntil
import com.pedropathing.ivy.groups.Groups.parallel
import com.pedropathing.ivy.groups.Groups.race
import com.pedropathing.ivy.groups.Groups.sequential
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.shooter.Shooter
import org.firstinspires.ftc.teamcode.subsystems.shooter.ShooterConfig
import kotlin.math.abs

class DriverAutomations(
    val intake: Intake,
    val coordinator: IntakeRampCoordinator,
    val shooter: Shooter,
) {
    fun shoot(): CommandBuilder =
        sequential(
            race(
                waitUntil { abs(ShooterConfig.flywheelVelocity - shooter.getFlywheelVelocity()) <= 50 },
                waitMs(1500.0),
            ), // make sure the flywheel is at speed
            intake.intakeForward(),
            intake.transferForward(),
            intake.openGate(),
            waitMs(2000.0),
            intake.closeGate(),
            intake.intakeOff(),
            intake.transferOff(),
        )

    fun intakeSequence(): CommandBuilder =
        sequential(
            coordinator.lowerIntakeCommand(),
            coordinator.lowerRampCommand(),
            intake.intakeForward(),
            intake.transferForward(),
            parallel(
                waitUntil { intake.isElementDetectedAtBottom() },
                waitMs(3000.0),
            ),
            intake.intakeOff(),
            intake.transferOff(),
        )

    fun stowSequence(): CommandBuilder =
        sequential(
            intake.intakeOff(),
            intake.transferOff(),
            coordinator.raiseRampCommand(),
            coordinator.raiseIntakeCommand(),
        )
}
