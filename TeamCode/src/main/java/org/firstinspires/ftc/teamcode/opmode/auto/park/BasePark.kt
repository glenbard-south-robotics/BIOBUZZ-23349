package org.firstinspires.ftc.teamcode.opmode.auto.park

import com.pedropathing.ivy.groups.Groups.sequential
import com.pedropathing.paths.Path
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.opmode.PedroCommandOpMode
import org.firstinspires.ftc.teamcode.state.RobotState
import org.firstinspires.ftc.teamcode.subsystems.indicator.IndicatorConfig
import org.firstinspires.ftc.teamcode.subsystems.indicator.Indicators

abstract class BasePark(
    val parkPath: Path,
    val alliance: Alliance,
) : PedroCommandOpMode() {

    private lateinit var indicators: Indicators

    override fun onPedroInit() {
        indicators = Indicators(hardware)

        drive.follower.setPose(parkPath.get(0.0))
    }

    override fun onPedroStart() {
        indicators.set(IndicatorConfig.allianceDefault(alliance))

        sequential(
            drive.follow(parkPath),
            drive.hold(parkPath.endPose()),
        ).schedule()
    }

    override fun onPedroLoop() {
        if (drive.follower.holding()) {
            indicators.set(IndicatorConfig.AUTO_DONE)
        } else {
            indicators.set(IndicatorConfig.AUTO_TRAVELING)
        }
    }

    override fun onStop() {
        RobotState.currentPose = drive.follower.pose()
    }
}
