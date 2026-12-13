package org.firstinspires.ftc.teamcode.opmode.auto.onetip

import com.pedropathing.ivy.Scheduler.schedule
import com.pedropathing.ivy.commands.Commands.instant
import com.pedropathing.ivy.groups.Groups.parallel
import com.pedropathing.ivy.groups.Groups.race
import com.pedropathing.ivy.groups.Groups.sequential
import com.pedropathing.paths.Path
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.opmode.CompositeCommands
import org.firstinspires.ftc.teamcode.opmode.PedroCommandOpMode
import org.firstinspires.ftc.teamcode.state.RobotState
import org.firstinspires.ftc.teamcode.subsystems.coordinators.IntakeRampCoordinator
import org.firstinspires.ftc.teamcode.subsystems.indicator.IndicatorConfig
import org.firstinspires.ftc.teamcode.subsystems.indicator.Indicators
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.ramp.Ramp
import org.firstinspires.ftc.teamcode.subsystems.shooter.Shooter
import org.firstinspires.ftc.teamcode.subsystems.turret.Turret

private enum class Base1TipStatus {
    IDLE, TRAVELING, WAITING_FOR_FLYWHEEL, FIRING, DONE,
}

abstract class Base1Tip(
    val startToScorePath: Path,
    val scoreToParkPath: Path,
    val alliance: Alliance,
) : PedroCommandOpMode() {
    private var status = Base1TipStatus.IDLE

    private lateinit var shooter: Shooter
    private lateinit var turret: Turret
    private lateinit var intake: Intake
    private lateinit var ramp: Ramp
    private lateinit var indicators: Indicators

    private lateinit var coordinator: IntakeRampCoordinator

    override fun onPedroInit() {
        shooter = Shooter(hardware)
        turret = Turret(hardware)
        intake = Intake(hardware)
        ramp = Ramp(hardware)
        indicators = Indicators(hardware)

        coordinator = IntakeRampCoordinator(intake, ramp)

        drive.follower.setPose(startToScorePath.get(0.0))
    }

    override fun onPedroStart() {
        schedule(
            parallel(
                CompositeCommands.autoTrack(turret, shooter, drive, alliance),
                sequential(
                    coordinator.lowerIntakeCommand(),
                    coordinator.raiseRampCommand(),
                    instant { status = Base1TipStatus.TRAVELING },
                    parallel(
                        drive.follow(startToScorePath),
                        shooter.spinUp(),
                    ),
                    race(
                        CompositeCommands.shoot(
                            intake,
                            shooter,
                            preSpinUp = instant {
                                status = Base1TipStatus.WAITING_FOR_FLYWHEEL
                            },
                            onFiringStart = instant { status = Base1TipStatus.FIRING },
                            onFiringDone = instant {
                                status = Base1TipStatus.TRAVELING
                            },
                            stopFlywheelAfter = true,
                        ), drive.hold(startToScorePath.endPose())
                    ),
                    drive.follow(scoreToParkPath),
                    instant { status = Base1TipStatus.DONE },
                    drive.hold(scoreToParkPath.endPose())
                ),
            ),
        )
    }

    override fun onPedroLoop() {
        indicators.set(
            when (status) {
                Base1TipStatus.IDLE -> IndicatorConfig.allianceDefault(alliance)
                Base1TipStatus.TRAVELING -> IndicatorConfig.AUTO_TRAVELING
                Base1TipStatus.WAITING_FOR_FLYWHEEL -> IndicatorConfig.TELEOP_FLYWHEEL_SPINNING
                Base1TipStatus.FIRING -> IndicatorConfig.READY_TO_SHOOT
                Base1TipStatus.DONE -> IndicatorConfig.AUTO_DONE
            },
        )
    }

    override fun onStop() {
        RobotState.currentPose = drive.follower.pose()
    }
}
