package org.firstinspires.ftc.teamcode.pedroPathing

import com.bylazar.configurables.annotations.Configurable
import com.pedropathing.algorithm.Foresight
import com.pedropathing.algorithm.ForesightConfig
import com.pedropathing.controllers.Controller
import com.pedropathing.follower.Follower
import com.pedropathing.math.Matrix
import com.pedropathing.math.Vector2D
import com.pedropathing.revhub.drivetrains.Mecanum
import com.pedropathing.revhub.drivetrains.MecanumConfig
import com.pedropathing.revhub.localizers.PinpointConfig
import com.pedropathing.revhub.localizers.PinpointLocalizer
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit
import org.firstinspires.ftc.teamcode.subsystems.drive.DriveConfig

@Configurable
object Constants {
    @JvmStatic
    var drivetrainConfig: MecanumConfig =
        MecanumConfig { c: MecanumConfig? ->
            c!!.frontLeftName.set(DriveConfig.frontLeftName)
            c.frontRightName.set(DriveConfig.frontRightName)
            c.backLeftName.set(DriveConfig.backLeftName)
            c.backRightName.set(DriveConfig.backRightName)
            c.frontLeftDirection.set(DriveConfig.frontLeftDirection)
            c.frontRightDirection.set(DriveConfig.frontRightDirection)
            c.backLeftDirection.set(DriveConfig.backLeftDirection)
            c.backRightDirection.set(DriveConfig.backRightDirection)
        }

    @JvmStatic
    var localizerConfig: PinpointConfig =
        PinpointConfig({ c: PinpointConfig? ->
            c!!.name.set("pinpoint")
            c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
            c.xPodOffset.set(-6.592048584945558);
            c.yPodOffset.set(-3.284029021976501);
            c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
            c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
            c.globalDistanceUnit.set(DistanceUnit.INCH);
            c.offsetUnits.set(DistanceUnit.INCH);
           })

    @JvmStatic
    var foresightConfig: ForesightConfig =
        ForesightConfig { c: ForesightConfig? ->
            val primaryTranslationalForward = Controller.proportional(0.17779079188679267)
            val secondaryTranslationalForward = Controller.proportional(0.06568894694471655)
            val primaryTranslationalLateral = Controller.proportional(0.23738309332521354)
            val secondaryTranslationalLateral = Controller.proportional(0.08770670999059219)

            c!!.forwardTranslational.set(
                Controller
                    .piecewise(secondaryTranslationalForward)
                    .put(2.5, primaryTranslationalForward),
            )
            c.strafeTranslational.set(
                Controller
                    .piecewise(secondaryTranslationalLateral)
                    .put(2.5, primaryTranslationalLateral),
            )

            c.coast.set(Controller.proportionalFeedforward(0.01927789455832614))
            c.brake.set(Controller.proportionalFeedforward(0.016386210374577218))

            c.headingFeedback.set(Controller.proportional(2.8663723390380276))
            c.headingBrakeCoefficients.set(
                Vector2D.cartesian(
                    0.06788377611420383,
                    0.0036188441559596423,
                ),
            )

            c.linearBrakeCoefficients.set(Matrix.diag(0.12814206697942826, 0.09401134014814985))
            c.quadraticBrakeCoefficients.set(Matrix.diag(-1.0350679766822847E-4, 7.60970667571413E-4))

            c.maxAchievableForwardVelocity.set(59.677442917153144)
            c.maxAchievableStrafeVelocity.set(50.30516288773953)
            c.naturalForwardDeceleration.set(70.55238502239432)
            c.naturalStrafeDeceleration.set(75.87628075941961)
        }

    fun createFollower(h: HardwareMap): Follower =
        Follower(
            PinpointLocalizer(h, localizerConfig),
            Mecanum(h, drivetrainConfig),
            Foresight(foresightConfig),
        )
}
