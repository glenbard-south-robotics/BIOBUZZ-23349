package org.firstinspires.ftc.teamcode.subsystems.intake

import com.bylazar.configurables.annotations.Configurable
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit
import org.firstinspires.ftc.teamcode.model.MotorDirection

@Configurable
object IntakeConfig {
    @JvmField
    var intakeMotorForwardPower: Double = 1.0

    @JvmField
    var intakeMotorReversePower: Double = -0.75

    @JvmField
    var transferMotorForwardPower = 1.0

    @JvmField
    var transferMotorReversePower = -0.75

    @JvmField
    var intakeMotorName: String = "intakeMotor"

    @JvmField
    var intakeMotorDirection: MotorDirection = MotorDirection.REVERSE

    @JvmField
    var transferMotorName = "transferMotor"

    @JvmField
    var transferMotorDirection: MotorDirection = MotorDirection.FORWARD

    @JvmField
    var gateServoName: String = "gate"

    @JvmField
    var gateServoOpenPosition: Double = 0.0

    @JvmField
    var gateServoClosedPosition: Double = 1.0

    @JvmField
    var bottomColorSensorName = "bottomColorSensor"

    @JvmField
    var distanceUnit = DistanceUnit.CM

    @JvmField
    var bottomDistanceThreshold = 4.0

    @JvmField
    var leftServoName = "leftIntakeServo"

    @JvmField
    var rightServoName = "rightIntakeServo"

    @JvmField
    var intakeUpPosition = 1.0

    @JvmField
    var intakeDownPosition = 0.3
}
