package org.firstinspires.ftc.teamcode.subsystems.coordinators

import com.bylazar.configurables.annotations.Configurable
import org.firstinspires.ftc.teamcode.state.managers.bindings.BinaryAction
import org.firstinspires.ftc.teamcode.state.managers.bindings.BinaryBinding
import org.firstinspires.ftc.teamcode.state.managers.bindings.GamepadId

@Configurable
object DriverAutomationBindings {
    @JvmField
    var scoreMacro =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.RIGHT_BUMPER,
        )

    @JvmField
    var intakeMacro =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.LEFT_BUMPER,
        )

    @JvmField
    var stowMacro =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.CROSS,
        )
}
