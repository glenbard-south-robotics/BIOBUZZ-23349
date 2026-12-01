package org.firstinspires.ftc.teamcode.opmode.teleop

import com.pedropathing.ivy.Scheduler.schedule
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import org.firstinspires.ftc.teamcode.opmode.PedroCommandOpMode
import org.firstinspires.ftc.teamcode.state.RobotState
import org.firstinspires.ftc.teamcode.subsystems.blocker.Blocker
import org.firstinspires.ftc.teamcode.subsystems.indicator.IndicatorColor
import org.firstinspires.ftc.teamcode.subsystems.indicator.Indicators
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.ramp.RampState

@TeleOp(name = "HorribleTeleOp")
class HorribleTeleOp(
) : PedroCommandOpMode() {
    private lateinit var indicators: Indicators
    private lateinit var blocker: Blocker
    private lateinit var intake: Intake

    override fun onPedroInit() {
        this.drive.follower.setPose(RobotState.currentPose)

        indicators = Indicators(hardware)
        blocker = Blocker(hardware)
        intake = Intake(hardware)

        schedule(drive.teleopRun(bindings, robotCentric = false))
        schedule(blocker.teleopRun(bindings))
        schedule(intake.teleopRun(bindings))
    }

    override fun onPedroLoop() {
        if (blocker.state == RampState.UP) {
            indicators.set(
                IndicatorColor.GREEN
            )
        } else {
            indicators.set(IndicatorColor.ORANGE)
        }
    }

}