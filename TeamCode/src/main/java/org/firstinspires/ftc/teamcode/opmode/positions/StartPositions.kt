package org.firstinspires.ftc.teamcode.opmode.positions

import com.pedropathing.api.PoseFactory
import com.pedropathing.math.Pose
import org.firstinspires.ftc.teamcode.util.FieldMirror

object StartPositions {
    val poseFactory: PoseFactory = PoseFactory.degrees()

    // Flower Starts
    val blueAudienceFlower: Pose = poseFactory.of(107.75, 8.75, 90.0)
    val blueFarFlower: Pose = poseFactory.of(132.75, 81.75, 180.0)

    // Mirrored across the diagonal, so blue audience is red far.
    val redFarFlower: Pose = FieldMirror.mirrorPose(blueAudienceFlower)
    val redAudienceFlower: Pose = FieldMirror.mirrorPose(blueFarFlower)
}
