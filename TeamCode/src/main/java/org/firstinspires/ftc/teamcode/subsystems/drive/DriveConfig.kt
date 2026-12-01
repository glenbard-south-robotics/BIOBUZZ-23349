package org.firstinspires.ftc.teamcode.subsystems.drive

import com.bylazar.configurables.annotations.Configurable
import com.qualcomm.robotcore.hardware.DcMotorSimple
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

@Configurable
object DriveConfig {
    @JvmField
    var maxSpeed: Double = 1.0

    @JvmField
    var strafeMultiplier: Double = 1.0

    @JvmField
    var turnMultiplier: Double = 1.0

    @JvmField
    var preciseMultiplier: Double = 0.25

    var preciseToggleRumbleDuration: Duration = 500.milliseconds
    var preciseToggleDebounce: Duration = 500.milliseconds

    @JvmField
    var maxTeleOpDeltaPower = 0.15

    @JvmField
    var frontLeftName: String = "frontLeft"

    @JvmField
    var frontRightName: String = "frontRight"

    @JvmField
    var backLeftName: String = "backLeft"

    @JvmField
    var backRightName: String = "backRight"

    @JvmField
    var frontLeftDirection: DcMotorSimple.Direction = DcMotorSimple.Direction.FORWARD

    @JvmField
    var frontRightDirection: DcMotorSimple.Direction = DcMotorSimple.Direction.FORWARD

    @JvmField
    var backLeftDirection: DcMotorSimple.Direction = DcMotorSimple.Direction.FORWARD

    @JvmField
    var backRightDirection: DcMotorSimple.Direction = DcMotorSimple.Direction.FORWARD
}
