package org.firstinspires.ftc.teamcode.subsystems.intake

import com.bylazar.configurables.annotations.Configurable
import org.firstinspires.ftc.teamcode.state.managers.bindings.BinaryAction
import org.firstinspires.ftc.teamcode.state.managers.bindings.BinaryBinding
import org.firstinspires.ftc.teamcode.state.managers.bindings.GamepadId

@Configurable
object IntakeBindings {
    @JvmField
    var toggleGate =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.CIRCLE,
        )

    @JvmField
    var toggleIntakeForward =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.RIGHT_BUMPER,
        )

    @JvmField
    var toggleIntakeReverse =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.LEFT_BUMPER,
        )

    @JvmField
    var toggleTransferForward =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.DPAD_UP,
        )

    @JvmField
    var toggleTransferReverse =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.DPAD_DOWN,
        )

    @JvmField
    var stopIntake =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.CROSS,
        )

    @JvmField
    var toggleIntakePosition =
        BinaryBinding(
            gamepad = GamepadId.ONE,
            action = BinaryAction.TRIANGLE,
        )
}
