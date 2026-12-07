package org.firstinspires.ftc.teamcode.subsystems.intake

import com.bylazar.configurables.annotations.Configurable
import org.firstinspires.ftc.teamcode.state.managers.bindings.AnalogAction
import org.firstinspires.ftc.teamcode.state.managers.bindings.AnalogBinding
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
    var toggleIntakePosition =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.START,
        )

    @JvmField
    var toggleIntakeForward =
        AnalogBinding(
            gamepad = GamepadId.TWO,
            action = AnalogAction.LEFT_TRIGGER,
        )

    @JvmField
    var toggleIntakeReverse =
        AnalogBinding(
            gamepad = GamepadId.TWO,
            action = AnalogAction.RIGHT_TRIGGER,
        )

    @JvmField
    var toggleTransferForward =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.DPAD_RIGHT,
        )

    @JvmField
    var toggleTransferReverse =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.DPAD_LEFT,
        )

    @JvmField
    var stopIntake =
        BinaryBinding(
            gamepad = GamepadId.TWO,
            action = BinaryAction.DPAD_DOWN,
        )
}
