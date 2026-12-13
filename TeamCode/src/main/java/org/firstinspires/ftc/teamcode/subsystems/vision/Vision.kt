package org.firstinspires.ftc.teamcode.subsystems.vision

import com.bylazar.telemetry.TelemetryManager
import com.qualcomm.hardware.limelightvision.Limelight3A
import org.firstinspires.ftc.teamcode.hiveVision.AprilTagConfig
import org.firstinspires.ftc.teamcode.hiveVision.AprilTagTargeting
import org.firstinspires.ftc.teamcode.hiveVision.LimelightBridge
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.state.managers.HardwareManager
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection

class Vision(hardwareManager: HardwareManager, val panelsTelemetry: TelemetryManager) {
    val limelight: Limelight3A = hardwareManager.requireHardware<Limelight3A>("limelight")
    val config = AprilTagConfig()

    init {
        limelight.pipelineSwitch(0)
        limelight.start()
    }

    fun stop() {
        limelight.stop()
    }

    fun setAlliance(alliance: Alliance) {
        config.applyJson("""{"alliance":"${alliance.name}"}""")
    }

    fun getDetections(): List<AprilTagDetection> =
        LimelightBridge.toDetections(limelight.latestResult, config)

    private fun nearestPoseDetection(): AprilTagDetection? =
        getDetections()
            .filter { it.ftcPose != null }
            .minByOrNull { it.ftcPose.range }

    fun hasHiveDetection(): Boolean = nearestPoseDetection() != null

    fun hiveTipped(): Boolean {
        val nearest = nearestPoseDetection() ?: return false

        return AprilTagConfig.isTipped(
            nearest.ftcPose.pitch,
            config.hiveBaselinePitchDeg,
            config.hiveTippedThresholdDeg,
        )
    }

    /**
     * Returns true only when a tag with a valid pose is actually detected AND
     * has not pitched past the tipped threshold from [config.hiveBaselinePitchDeg].
     */
    fun isHiveUpright(): Boolean = hasHiveDetection() && !hiveTipped()

    fun pollTarget(logToTelemetry: Boolean = true): AprilTagDetection? {
        val detections = getDetections()
        val target = AprilTagTargeting.bestTarget(detections, config)

        if (logToTelemetry) {
            if (target == null) {
                panelsTelemetry.addLine(
                    "[Vision] No Data Reason: " + AprilTagTargeting.noTargetReason(detections, config)
                )
            } else {
                panelsTelemetry.addLine("[Vision] target range: ${target.ftcPose.range}")
            }
        }

        return target
    }

    fun getTarget(): AprilTagDetection? = pollTarget(logToTelemetry = true)

    fun hasScorableTarget(): Boolean = pollTarget(logToTelemetry = false) != null

    fun bestTargetRangeInches(): Double? = pollTarget(logToTelemetry = false)?.ftcPose?.range
}