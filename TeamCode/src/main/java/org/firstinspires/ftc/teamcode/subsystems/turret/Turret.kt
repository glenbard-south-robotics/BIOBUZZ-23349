package org.firstinspires.ftc.teamcode.subsystems.turret

import com.pedropathing.ivy.Command
import com.pedropathing.ivy.commands.Commands
import com.pedropathing.math.Pose
import com.qualcomm.robotcore.hardware.ServoImplEx
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.state.managers.HardwareManager
import org.firstinspires.ftc.teamcode.state.managers.bindings.BindingManager
import org.firstinspires.ftc.teamcode.util.applyAxonSettings
import org.firstinspires.ftc.teamcode.util.setPositionAxonPwm
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.hypot

class Turret(
    hardwareManager: HardwareManager,
) {
    private val turretServo =
        hardwareManager
            .requireHardware<ServoImplEx>(TurretConfig.turretServoName)
            .applyAxonSettings()
            .apply {
                this.direction = TurretConfig.turretDirection
            }

    var mode = TurretMode.AUTO_AIM_CLOSEST
        private set

    private var lastCommandedAngle = 0.0
    private var lastDirectionSign = 0

    fun setTurretServoPosition(angleDegrees: Double) {
        val delta = angleDegrees - lastCommandedAngle

        if (abs(delta) < TurretConfig.angleDeadbandDegrees) return

        lastDirectionSign = if (delta > 0.0) 1 else -1
        lastCommandedAngle = angleDegrees

        val compensatedAngle =
            angleDegrees + (lastDirectionSign * TurretConfig.backlashOffsetDegrees)

        val clampedAngle =
            compensatedAngle.coerceIn(
                -TurretConfig.turretMaxAngleLeft,
                TurretConfig.turretMaxAngleRight,
            )

        val servoPosition =
            (clampedAngle + TurretConfig.turretMaxAngleLeft) / (TurretConfig.turretMaxAngleLeft + TurretConfig.turretMaxAngleRight)

        turretServo.position = servoPosition.coerceIn(0.0, 1.0)
    }

    fun getClosestTarget(
        robotPose: Pose,
        alliance: Alliance,
    ): Pose {
        val closeHive =
            if (alliance == Alliance.RED) TurretConfig.redHiveAudiencePose else TurretConfig.blueHiveAudiencePose
        val farHive =
            if (alliance == Alliance.RED) TurretConfig.redHiveFarPose else TurretConfig.blueHiveFarPose

        val distClose = hypot(closeHive.x() - robotPose.x(), closeHive.y() - robotPose.y())
        val distFar = hypot(farHive.x() - robotPose.x(), farHive.y() - robotPose.y())

        return if (distClose <= distFar) closeHive else farHive
    }

    fun aimAtTarget(
        robotPose: Pose,
        targetPose: Pose,
    ) {
        val deltaX = targetPose.x() - robotPose.x()
        val deltaY = targetPose.y() - robotPose.y()

        val fieldAngleDegrees = Math.toDegrees(atan2(deltaY, deltaX))

        var relativeAngle = fieldAngleDegrees - Math.toDegrees(robotPose.heading())

        while (relativeAngle > 180.0) relativeAngle -= 360.0
        while (relativeAngle < -180.0) relativeAngle += 360.0

        setTurretServoPosition(relativeAngle)
    }

    fun updateAutoAim(
        robotPose: Pose,
        alliance: Alliance,
    ) {
        val target = getClosestTarget(robotPose, alliance)
        aimAtTarget(robotPose, target)
    }

    fun home() =
        Commands.instant {
            mode = TurretMode.HOME
            turretServo.setPositionAxonPwm(1500.0)
        }

    fun autoAimCommand(
        currentPoseSupplier: () -> Pose,
        alliance: Alliance,
    ): Command =
        Commands.infinite {
            updateAutoAim(currentPoseSupplier(), alliance)
        }

    fun teleopRun(
        bindingManager: BindingManager,
        currentPoseSupplier: () -> Pose,
        alliance: Alliance,
    ): Command =
        Commands.infinite {
            if (bindingManager.binaryWasPressed(TurretBindings.toggleTurretMode)) {
                mode =
                    if (mode == TurretMode.AUTO_AIM_CLOSEST) {
                        TurretMode.HOME
                    } else {
                        TurretMode.AUTO_AIM_CLOSEST
                    }
            }

            if (mode == TurretMode.AUTO_AIM_CLOSEST) {
                updateAutoAim(currentPoseSupplier(), alliance)
            } else {
                turretServo.setPositionAxonPwm(1500.0)
            }
        }
}
