package org.firstinspires.ftc.teamcode.opmode.teleop.competition

import com.pedropathing.ivy.Scheduler.schedule
import com.pedropathing.ivy.commands.Commands.infinite
import com.pedropathing.ivy.groups.Groups.parallel
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.opmode.CompositeCommands
import org.firstinspires.ftc.teamcode.opmode.PedroCommandOpMode
import org.firstinspires.ftc.teamcode.state.RobotState
import org.firstinspires.ftc.teamcode.subsystems.coordinators.DriverAutomationBindings
import org.firstinspires.ftc.teamcode.subsystems.coordinators.IntakeRampCoordinator
import org.firstinspires.ftc.teamcode.subsystems.indicator.IndicatorConfig
import org.firstinspires.ftc.teamcode.subsystems.indicator.Indicators
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.intake.IntakeBindings
import org.firstinspires.ftc.teamcode.subsystems.intake.IntakeState
import org.firstinspires.ftc.teamcode.subsystems.ramp.Ramp
import org.firstinspires.ftc.teamcode.subsystems.shooter.FlywheelState
import org.firstinspires.ftc.teamcode.subsystems.shooter.Shooter
import org.firstinspires.ftc.teamcode.subsystems.turret.Turret
import org.firstinspires.ftc.teamcode.subsystems.turret.TurretMode

abstract class BaseCompetition(
    private val currentAlliance: Alliance,
) : PedroCommandOpMode() {
    private lateinit var intake: Intake
    private lateinit var ramp: Ramp
    private lateinit var turret: Turret
    private lateinit var shooter: Shooter
    private lateinit var indicators: Indicators

    private lateinit var coordinator: IntakeRampCoordinator

    override fun onPedroInit() {
        this.drive.follower.setPose(RobotState.currentPose)

        intake = Intake(hardware)
        ramp = Ramp(hardware)
        turret = Turret(hardware)
        shooter = Shooter(hardware)
        indicators = Indicators(hardware)

        coordinator = IntakeRampCoordinator(intake, ramp)

        schedule(drive.teleopRun(bindings, robotCentric = true))
        schedule(coordinator.teleopRun(bindings))
        schedule(shooter.teleopRun(bindings))
        schedule(intake.teleopRun(bindings))

        schedule(
            infinite {
                if (bindings.binaryWasPressed(DriverAutomationBindings.scoreMacro)) {
                    schedule(CompositeCommands.shoot(intake, shooter))
                }
            },
        )

        schedule(
            turret.teleopRun(
                bindings,
                currentPoseSupplier = { drive.follower.pose() },
                alliance = currentAlliance,
            ),
        )

        schedule(
            shooter.autoTrackHoodCommand(
                currentPoseSupplier = { drive.follower.pose() },
                targetPoseSupplier = {
                    turret.getClosestTarget(drive.follower.pose(), currentAlliance)
                },
            ),
        )
    }

    override fun onPedroStart() {
        schedule(
            parallel(
                intake.closeGate(),
                coordinator.lowerIntakeCommand(),
            ),
        )
    }

    override fun onPedroLoop() {
        val isFlywheelReady = shooter.flywheelState == FlywheelState.SPINNING
        val isTurretLocked = turret.mode == TurretMode.AUTO_AIM_CLOSEST
//        val isElementLoaded = intake.isElementDetectedAtBottom()

        val statusColor =
            when {
                isFlywheelReady && isTurretLocked -> IndicatorConfig.READY_TO_SHOOT

                //              isElementLoaded -> IndicatorConfig.INTAKE_FULL
                intake.intakeState == IntakeState.REVERSE -> IndicatorConfig.ERROR_OR_REVERSE

                shooter.flywheelState == FlywheelState.SPINNING -> IndicatorConfig.TELEOP_FLYWHEEL_SPINNING

                turret.mode == TurretMode.AUTO_AIM_CLOSEST -> IndicatorConfig.TELEOP_TURRET_AUTO_AIM

                else -> IndicatorConfig.allianceDefault(currentAlliance)
            }

        indicators.set(statusColor)
    }
}
