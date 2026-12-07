package org.firstinspires.ftc.teamcode.util

import com.qualcomm.robotcore.hardware.PwmControl
import com.qualcomm.robotcore.hardware.ServoImplEx

val axonPwmRange = PwmControl.PwmRange(500.0, 2500.0)

fun ServoImplEx.applyAxonSettings(): ServoImplEx {
    apply {
        pwmRange = axonPwmRange
    }

    return this
}


fun ServoImplEx.setPositionAxonPwm(pwm: Double) {
    position = ((pwm - 500.0) / 2000.0).coerceIn(0.0, 1.0)
}
