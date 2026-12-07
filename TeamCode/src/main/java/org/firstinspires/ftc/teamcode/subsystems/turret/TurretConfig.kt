package org.firstinspires.ftc.teamcode.subsystems.turret

import com.bylazar.configurables.annotations.Configurable
import com.pedropathing.math.Pose
import com.qualcomm.robotcore.hardware.Servo

@Configurable
object TurretConfig {
    @JvmField
    var turretServoName: String = "turretServo"

    @JvmField
    var turretDirection = Servo.Direction.REVERSE

    @JvmField
    var turretMaxAngleLeft = 180.0

    @JvmField
    var turretMaxAngleRight = 180.0

    @JvmField
    var redHiveAudiencePose = Pose(58.75, 52.75)

    @JvmField
    var redHiveFarPose = Pose(58.75, 88.75)

    @JvmField
    var blueHiveAudiencePose = Pose(85.75, 52.75)

    @JvmField
    var blueHiveFarPose = Pose(85.75, 88.75)

    @JvmField
    var angleDeadbandDegrees = 0.5

    @JvmField
    var backlashOffsetDegrees = 1.5
}
