package org.firstinspires.ftc.teamcode.opmode.positions

import com.pedropathing.api.PoseFactory
import com.pedropathing.math.Pose
import org.firstinspires.ftc.teamcode.util.FieldMirror

object OneTipPositions {
    val poseFactory: PoseFactory = PoseFactory.degrees()

    val blueFarFlowerToFarScoreCP1: Pose = poseFactory.of(112.23, 72.72, 0.0)
    val blueFarFlowerToFarScoreCP2: Pose = poseFactory.of(90.92, 127.16, 0.0)
    val blueFarScoreToFarParkCP1: Pose = poseFactory.of(109.98, 107.31, 0.0)

    val redAudienceFlowerToAudienceScoreCP1: Pose = FieldMirror.mirrorPose(blueFarFlowerToFarScoreCP1)
    val redAudienceFlowerToAudienceScoreCP2: Pose = FieldMirror.mirrorPose(blueFarFlowerToFarScoreCP2)
    val redAudienceScoreToAudienceParkCP1: Pose = FieldMirror.mirrorPose(blueFarScoreToFarParkCP1)

}