package org.firstinspires.ftc.teamcode.subsystems.ramp

import com.bylazar.configurables.annotations.Configurable

@Configurable
object RampConfig {
    @JvmField
    var leftRampServoName: String = "leftRamp"

    @JvmField
    var rightRampServoName: String = "rightRamp"

    @JvmField
    var leftRampServoDownPwm: Double = 2350.0

    @JvmField
    var leftRampServoUpPwm: Double = 500.0

    @JvmField
    var rightRampServoDownPwm: Double = 2350.0

    @JvmField
    var rightRampServoUpPwm: Double = 500.0
}
