package org.firstinspires.ftc.teamcode.subsystems.blocker

import com.pedropathing.ivy.commands.Commands
import com.qualcomm.robotcore.hardware.Servo
import org.firstinspires.ftc.teamcode.state.managers.HardwareManager
import org.firstinspires.ftc.teamcode.state.managers.bindings.BindingManager

class Blocker(
    hardwareManager: HardwareManager,
) {
    private val blocker = hardwareManager.requireHardware<Servo>(BlockerConfig.blockerServoName)

    var state: BlockerState = BlockerState.UP
        private set

    fun setBlockerState(state: BlockerState) {
        this.state = state
        when (this.state) {
            BlockerState.UP -> {
                blocker.position = BlockerConfig.upPosition
            }

            BlockerState.DOWN -> {
                blocker.position = BlockerConfig.downPosition
            }
        }
    }

    fun raise() = Commands.instant { setBlockerState(BlockerState.UP) }

    fun lower() = Commands.instant { setBlockerState(BlockerState.DOWN) }

    fun teleopRun(bindingManager: BindingManager) =
        Commands.infinite {
            if (bindingManager.binaryWasPressed(BlockerBindings.toggleBlocker)) {
                setBlockerState(if (this.state == BlockerState.UP) BlockerState.DOWN else BlockerState.UP)
            }
        }
}
