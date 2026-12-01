package org.firstinspires.ftc.teamcode.subsystems.blocker

import com.bylazar.configurables.annotations.Configurable
import org.firstinspires.ftc.teamcode.state.managers.bindings.BinaryAction
import org.firstinspires.ftc.teamcode.state.managers.bindings.BinaryBinding
import org.firstinspires.ftc.teamcode.state.managers.bindings.GamepadId

@Configurable
object BlockerBindings {
    @JvmField
    val toggleBlocker =
        BinaryBinding(
            gamepad = GamepadId.ONE,
            action = BinaryAction.SQUARE,
        )
}
