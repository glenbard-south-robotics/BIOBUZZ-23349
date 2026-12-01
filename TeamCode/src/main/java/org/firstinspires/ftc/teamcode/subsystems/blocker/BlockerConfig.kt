package org.firstinspires.ftc.teamcode.subsystems.blocker

import com.bylazar.configurables.annotations.Configurable

@Configurable
object BlockerConfig {
    @JvmField
    var blockerServoName = "blockerServo"

    @JvmField
    var downPosition = 0.0

    @JvmField
    var upPosition = 1.0
}
