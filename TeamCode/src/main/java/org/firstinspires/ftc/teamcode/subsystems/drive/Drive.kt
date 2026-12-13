package org.firstinspires.ftc.teamcode.subsystems.drive

import com.pedropathing.drivetrain.DrivePowers
import com.pedropathing.follower.ManualDrive
import com.pedropathing.ivy.Command
import com.pedropathing.ivy.CommandBuilder
import com.pedropathing.ivy.commands.Commands
import com.pedropathing.ivy.pedro.PedroCommands
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import org.firstinspires.ftc.teamcode.pedroPathing.Constants
import org.firstinspires.ftc.teamcode.state.managers.HardwareManager
import org.firstinspires.ftc.teamcode.state.managers.bindings.BindingManager
import org.firstinspires.ftc.teamcode.state.managers.bindings.GamepadId
import kotlin.time.Clock
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Instant

class Drive(
    hardwareManager: HardwareManager,
) {
    val follower = Constants.createFollower(hardwareManager.hardwareMap)

    val pose: Pose get() = follower.pose()

    private var fieldCentricHeadingOffset: Double = 0.0

    var preciseMode = false
    var preciseModeLastToggle: Instant = Instant.fromEpochSeconds(0)

    fun update() {
        follower.update()
    }

    fun setPowers(powers: DrivePowers) {
        follower.manual(powers)
    }

    fun setPowers(
        forward: Double,
        strafe: Double,
        turn: Double,
    ) {
        follower.manual(forward, strafe, turn)
    }

    fun setPowers(
        forward: Double,
        strafe: Double,
        turn: Double,
        robotCentric: Boolean = false,
    ) {
        if (robotCentric) {
            follower.manual(forward, strafe, turn)
        } else {
            follower.manual(
                ManualDrive.fieldCentric(
                    forward,
                    strafe,
                    turn,
                    pose.heading() - fieldCentricHeadingOffset,
                ),
            )
        }
    }

    fun stop() {
        setPowers(DrivePowers.zero())
        follower.stop()
    }

    fun follow(path: Path): CommandBuilder? = PedroCommands.follow(follower, path)

    fun hold(pose: Pose?): CommandBuilder? = PedroCommands.hold(follower, pose)

    fun togglePreciseMode(bindings: BindingManager) {
        val now = Clock.System.now()
        if (now - preciseModeLastToggle < DriveConfig.preciseToggleDebounce) return

        preciseModeLastToggle = now
        preciseMode = !preciseMode
        bindings.rumble(DriveConfig.preciseToggleRumbleDuration)
    }

    fun zeroHeading() {
        fieldCentricHeadingOffset = follower.pose().heading()
    }

    private var lastForward = 0.0

    fun teleopRun(
        bindingManager: BindingManager,
        robotCentric: Boolean = false,
    ): Command =
        Commands
            .infinite {
                var forward =
                    bindingManager.readAnalog(DriveBindings.driveY).toDouble() * DriveConfig.maxSpeed
                var strafe =
                    bindingManager
                        .readAnalog(DriveBindings.driveX)
                        .toDouble() * DriveConfig.maxSpeed * DriveConfig.strafeMultiplier
                var turn =
                    bindingManager
                        .readAnalog(DriveBindings.driveTurn)
                        .toDouble() * DriveConfig.maxSpeed * DriveConfig.turnMultiplier

                if (bindingManager.readBinary(DriveBindings.drivePreciseMode)) {
                    togglePreciseMode(bindingManager)
                }

                if (bindingManager.binaryWasPressed(DriveBindings.zeroHeading)) {
                    zeroHeading()
                    bindingManager.rumble(1000.milliseconds, GamepadId.ONE)
                }

                if (preciseMode) {
                    forward *= DriveConfig.preciseMultiplier
                    strafe *= DriveConfig.preciseMultiplier
                    turn *= DriveConfig.preciseMultiplier
                }

                // Prevent brown-outs by limiting how fast the motors can change direction.
                forward = lastForward +
                        (forward - lastForward).coerceIn(
                            -DriveConfig.maxTeleOpDeltaPower,
                            DriveConfig.maxTeleOpDeltaPower,
                        )
                lastForward = forward

                setPowers(forward, strafe, turn, robotCentric)
            }.setEnd { stop() }
            .requiring(this)
}