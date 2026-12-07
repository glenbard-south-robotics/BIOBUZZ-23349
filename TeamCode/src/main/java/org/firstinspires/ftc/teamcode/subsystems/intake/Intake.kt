package org.firstinspires.ftc.teamcode.subsystems.intake

import com.pedropathing.ivy.Command
import com.pedropathing.ivy.CommandBuilder
import com.pedropathing.ivy.commands.Commands
import com.qualcomm.robotcore.hardware.ColorRangeSensor
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.ServoImplEx
import org.firstinspires.ftc.teamcode.state.managers.HardwareManager
import org.firstinspires.ftc.teamcode.state.managers.bindings.BindingManager
import org.firstinspires.ftc.teamcode.util.applyAxonSettings

class Intake(
    hardwareManager: HardwareManager,
) {
    private val intakeMotor =
        hardwareManager.requireHardware<DcMotorEx>(IntakeConfig.intakeMotorName).apply {
            direction = IntakeConfig.intakeMotorDirection.toDcMotorDirection()
        }

    private val transferMotor =
        hardwareManager.requireHardware<DcMotorEx>(IntakeConfig.transferMotorName).apply {
            direction = IntakeConfig.transferMotorDirection.toDcMotorDirection()
        }

    private val gateServo = hardwareManager.requireHardware<ServoImplEx>(IntakeConfig.gateServoName).applyAxonSettings()

    private val leftIntakeServo =
        hardwareManager.requireHardware<ServoImplEx>(IntakeConfig.leftServoName).applyAxonSettings()
    private val rightIntakeServo =
        hardwareManager
            .requireHardware<ServoImplEx>(IntakeConfig.rightServoName)
            .applyAxonSettings()

    private val bottomColorSensor =
        hardwareManager.requireHardware<ColorRangeSensor>(IntakeConfig.bottomColorSensorName)

    var gateOpen = true
        private set

    var intakeState = IntakeState.OFF
        private set

    var transferState = IntakeState.OFF
        private set

    var intakePosition = IntakePosition.UP
        private set

    fun toggleGate() {
        setGateOpen(!gateOpen)
    }

    fun setGateOpen(open: Boolean) {
        this.gateOpen = open
        gateServo.position =
            if (open) IntakeConfig.gateServoOpenPosition else IntakeConfig.gateServoClosedPosition
    }

    fun setIntakeState(state: IntakeState) {
        this.intakeState = state
        intakeMotor.power =
            when (state) {
                IntakeState.FORWARD -> IntakeConfig.intakeMotorForwardPower
                IntakeState.REVERSE -> IntakeConfig.intakeMotorReversePower
                IntakeState.OFF -> 0.0
            }
    }

    fun setIntakePosition(position: IntakePosition) {
        this.intakePosition = position

        leftIntakeServo.position =
            when (intakePosition) {
                IntakePosition.UP -> IntakeConfig.intakeUpPosition
                IntakePosition.DOWN -> IntakeConfig.intakeDownPosition
            }

        rightIntakeServo.position =
            when (intakePosition) {
                IntakePosition.UP -> IntakeConfig.intakeUpPosition
                IntakePosition.DOWN -> IntakeConfig.intakeDownPosition
            }
    }

    fun setTransferState(state: IntakeState) {
        this.transferState = state
        transferMotor.power =
            when (state) {
                IntakeState.FORWARD -> IntakeConfig.transferMotorForwardPower
                IntakeState.REVERSE -> IntakeConfig.transferMotorReversePower
                IntakeState.OFF -> 0.0
            }
    }

    fun stop() {
        setIntakeState(IntakeState.OFF)
        setTransferState(IntakeState.OFF)
    }

    fun isElementDetectedAtBottom(): Boolean {
        val distance = bottomColorSensor.getDistance(IntakeConfig.distanceUnit)

        return distance <= IntakeConfig.bottomDistanceThreshold
    }

    fun openGate(): CommandBuilder? = Commands.instant { setGateOpen(true) }

    fun closeGate(): CommandBuilder? = Commands.instant { setGateOpen(false) }

    fun intakeForward(): CommandBuilder? = Commands.instant { setIntakeState(IntakeState.FORWARD) }

    fun intakeReverse(): CommandBuilder? = Commands.instant { setIntakeState(IntakeState.REVERSE) }

    fun intakeOff(): CommandBuilder? = Commands.instant { setIntakeState(IntakeState.OFF) }

    fun transferForward(): CommandBuilder? = Commands.instant { setTransferState(IntakeState.FORWARD) }

    fun transferReverse(): CommandBuilder? = Commands.instant { setTransferState(IntakeState.REVERSE) }

    fun transferOff(): CommandBuilder? = Commands.instant { setTransferState(IntakeState.OFF) }

    fun raiseIntake(): CommandBuilder? = Commands.instant { setIntakePosition(IntakePosition.UP) }

    fun lowerIntake(): CommandBuilder? = Commands.instant { setIntakePosition(IntakePosition.DOWN) }

    fun teleopRun(bindingManager: BindingManager): Command {
        var wasForwardPressed = false
        var wasReversePressed = false

        return Commands.infinite {
            if (bindingManager.binaryWasPressed(IntakeBindings.toggleGate)) toggleGate()

            val isForwardPressed =
                bindingManager.readAnalog(IntakeBindings.toggleIntakeForward) > 0.25
            if (isForwardPressed && !wasForwardPressed) {
                if (intakeState == IntakeState.FORWARD) {
                    stop()
                } else {
                    setIntakeState(IntakeState.FORWARD)
                }
            }
            wasForwardPressed = isForwardPressed

            val isReversePressed =
                bindingManager.readAnalog(IntakeBindings.toggleIntakeReverse) > 0.25
            if (isReversePressed && !wasReversePressed) {
                if (intakeState == IntakeState.REVERSE) {
                    stop()
                } else {
                    setIntakeState(IntakeState.REVERSE)
                }
            }
            wasReversePressed = isReversePressed

            if (bindingManager.binaryWasPressed(IntakeBindings.toggleTransferForward)) {
                if (transferState == IntakeState.FORWARD) {
                    stop()
                } else {
                    setTransferState(
                        IntakeState.FORWARD,
                    )
                }
            }

            if (bindingManager.binaryWasPressed(IntakeBindings.toggleTransferReverse)) {
                if (transferState == IntakeState.REVERSE) {
                    stop()
                } else {
                    setTransferState(
                        IntakeState.REVERSE,
                    )
                }
            }

            if (bindingManager.binaryWasPressed(IntakeBindings.toggleIntakePosition)) {
                if (intakePosition == IntakePosition.UP) {
                    setIntakePosition(IntakePosition.DOWN)
                } else {
                    setIntakePosition(IntakePosition.UP)
                }
            }

            if (bindingManager.binaryWasPressed(IntakeBindings.stopIntake)) stop()
        }
    }
}
