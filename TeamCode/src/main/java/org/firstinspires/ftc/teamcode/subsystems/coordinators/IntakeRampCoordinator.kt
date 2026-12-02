package org.firstinspires.ftc.teamcode.subsystems.coordinators

import com.pedropathing.ivy.Command
import com.pedropathing.ivy.commands.Commands
import org.firstinspires.ftc.teamcode.state.managers.bindings.BindingManager
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.intake.IntakeBindings
import org.firstinspires.ftc.teamcode.subsystems.intake.IntakePosition
import org.firstinspires.ftc.teamcode.subsystems.ramp.Ramp
import org.firstinspires.ftc.teamcode.subsystems.ramp.RampBindings
import org.firstinspires.ftc.teamcode.subsystems.ramp.RampState

class IntakeRampCoordinator(
    private val intake: Intake,
    private val ramp: Ramp,
) {
    fun setIntakePosition(position: IntakePosition) {
        if (position == IntakePosition.UP && ramp.state == RampState.DOWN) {
            ramp.setRampState(RampState.UP)
        }
        intake.setIntakePosition(position)
    }

    fun setRampState(state: RampState) {
        if (state == RampState.DOWN && intake.intakePosition == IntakePosition.UP) {
            intake.setIntakePosition(IntakePosition.DOWN)
        }
        ramp.setRampState(state)
    }

    fun setIntakePositionCommand(position: IntakePosition): Command = Commands.instant { setIntakePosition(position) }

    fun setRampStateCommand(state: RampState): Command = Commands.instant { setRampState(state) }

    fun raiseIntakeCommand(): Command = setIntakePositionCommand(IntakePosition.UP)

    fun lowerIntakeCommand(): Command = setIntakePositionCommand(IntakePosition.DOWN)

    fun raiseRampCommand(): Command = setRampStateCommand(RampState.UP)

    fun lowerRampCommand(): Command = setRampStateCommand(RampState.DOWN)

    fun teleopRun(bindingManager: BindingManager): Command =
        Commands.infinite {
            if (bindingManager.binaryWasPressed(IntakeBindings.toggleIntakePosition)) {
                if (intake.intakePosition == IntakePosition.UP) {
                    setIntakePosition(IntakePosition.DOWN)
                } else {
                    setIntakePosition(IntakePosition.UP)
                }
            }

            if (bindingManager.binaryWasPressed(RampBindings.toggleRamp)) {
                if (ramp.state == RampState.UP) {
                    setRampState(RampState.DOWN)
                } else {
                    setRampState(RampState.UP)
                }
            }
        }
}
