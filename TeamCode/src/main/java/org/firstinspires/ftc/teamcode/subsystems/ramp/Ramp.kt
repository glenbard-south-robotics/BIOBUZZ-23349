package org.firstinspires.ftc.teamcode.subsystems.ramp

import com.pedropathing.ivy.commands.Commands
import com.qualcomm.robotcore.hardware.PwmControl
import com.qualcomm.robotcore.hardware.Servo
import com.qualcomm.robotcore.hardware.ServoImplEx
import org.firstinspires.ftc.teamcode.state.managers.HardwareManager
import org.firstinspires.ftc.teamcode.state.managers.bindings.BindingManager
import org.firstinspires.ftc.teamcode.util.applyAxonSettings
import org.firstinspires.ftc.teamcode.util.setPositionAxonPwm

class Ramp(
    hardwareManager: HardwareManager,
) {
    private val leftRampServo =
        hardwareManager.requireHardware<ServoImplEx>(RampConfig.leftRampServoName)
            .applyAxonSettings()
    private val rightRampServo =
        hardwareManager.requireHardware<ServoImplEx>(RampConfig.rightRampServoName)
            .applyAxonSettings()

    var state: RampState = RampState.UP
        private set

    fun setRampState(state: RampState) {
        this.state = state
        when (this.state) {
            RampState.UP -> {
                leftRampServo.setPositionAxonPwm(RampConfig.leftRampServoUpPwm)
                rightRampServo.setPositionAxonPwm(RampConfig.rightRampServoUpPwm)
            }

            RampState.DOWN -> {
                leftRampServo.setPositionAxonPwm(RampConfig.leftRampServoDownPwm)
                rightRampServo.setPositionAxonPwm(RampConfig.rightRampServoDownPwm)
            }
        }
    }

    fun raiseRamp() = Commands.instant { setRampState(RampState.UP) }

    fun lowerRamp() = Commands.instant { setRampState(RampState.DOWN) }

    fun teleopRun(bindingManager: BindingManager) = Commands.infinite {
        if (bindingManager.binaryWasPressed(RampBindings.toggleRamp)) {
            setRampState(if (this.state == RampState.UP) RampState.DOWN else RampState.UP)
        }
    }
}
