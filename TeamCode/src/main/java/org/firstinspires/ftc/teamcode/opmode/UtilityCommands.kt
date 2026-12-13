package org.firstinspires.ftc.teamcode.opmode

import com.pedropathing.ivy.Command
import com.pedropathing.ivy.CommandBuilder
import com.pedropathing.ivy.commands.Commands.instant
import com.pedropathing.ivy.commands.Commands.waitMs
import com.pedropathing.ivy.commands.Commands.waitUntil
import com.pedropathing.ivy.groups.Groups.parallel
import com.pedropathing.ivy.groups.Groups.race
import com.pedropathing.ivy.groups.Groups.sequential
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.subsystems.drive.Drive
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.shooter.Shooter
import org.firstinspires.ftc.teamcode.subsystems.shooter.ShooterConfig
import org.firstinspires.ftc.teamcode.subsystems.turret.Turret
import org.firstinspires.ftc.teamcode.subsystems.vision.Vision
import kotlin.math.abs

/**
 * Waits until the Shooter's flywheel is at a given `desiredVelocity`, or the `timeoutMs` has been reached.
 *
 * `threshold` - acceptable error over/under the `desiredVelocity`
 */
fun flywheelAtVelocityOrTimeout(
    shooter: Shooter,
    desiredVelocity: Double = ShooterConfig.flywheelVelocity,
    timeoutMs: Double = 1500.0,
    threshold: Double = 50.0,
): CommandBuilder =
    race(
        waitUntil { abs(desiredVelocity - shooter.getFlywheelVelocity()) <= threshold },
        waitMs(timeoutMs),
    )

/**
 * Waits until the hive is upright or the timeout is reached.
 */
fun waitForHiveUprightOrTimeout(
    vision: Vision,
    timeoutMs: Double = 5000.0
): Command = race(
    waitUntil { vision.isHiveUpright() },
    waitMs(timeoutMs)
)

object CompositeCommands {
    /**
     * Turns on the intake, transfer, and opens the gate to fire the balls.
     *
     * Will take `firingTimeMs` to complete.
     */
    private fun fireIntake(
        intake: Intake,
        firingTimeMs: Double = 2000.0,
    ): CommandBuilder =
        sequential(
            parallel(
                intake.intakeForward(),
                intake.transferForward(),
                intake.openGate(),
            ),
            waitMs(firingTimeMs),
            parallel(
                intake.intakeOff(),
                intake.transferOff(),
                intake.closeGate(),
            ),
        )

    fun shoot(
        intake: Intake,
        shooter: Shooter,
        spinupTimeoutMs: Double = 1500.0,
        firingTimeMs: Double = 2000.0,
        preSpinUp: Command = instant { },
        onFiringStart: Command = instant { },
        onFiringDone: Command = instant { },
        stopFlywheelAfter: Boolean = false,
    ): Command =
        sequential(
            preSpinUp,
            shooter.spinUp(), // if the flywheel is already spinning this does nothing
            flywheelAtVelocityOrTimeout(shooter, timeoutMs = spinupTimeoutMs),
            onFiringStart,
            fireIntake(intake, firingTimeMs),
            onFiringDone,
            if (stopFlywheelAfter) shooter.stopFlywheel() else instant { },
        )

    /**
     * Tell the turret and shooter to track from the drivetrain position.
     */
    fun autoTrack(
        turret: Turret,
        shooter: Shooter,
        drive: Drive,
        alliance: Alliance,
    ): Command =
        parallel(
            turret.autoAimCommand(
                currentPoseSupplier = { drive.follower.pose() },
                alliance,
            ),
            shooter.autoTrackHoodCommand(
                currentPoseSupplier = { drive.follower.pose() },
                targetPoseSupplier = {
                    turret.getClosestTarget(drive.follower.pose(), alliance)
                },
            ),
        )
}
