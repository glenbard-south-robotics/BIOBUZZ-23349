package org.firstinspires.ftc.teamcode.opmode.positions

import com.pedropathing.api.PoseFactory
import com.pedropathing.math.Pose
import org.firstinspires.ftc.teamcode.util.FieldMirror

object ScorePositions {
    val poseFactory: PoseFactory = PoseFactory.degrees()

    val blueScoreAudience: Pose = poseFactory.of(82.75, 10.75, 90.0)
    val blueScoreFar: Pose = poseFactory.of(82.75, 130.75, -90.0)

    // Mirrored across the diagonal, so blue audience is red far.
    val redScoreFar: Pose = FieldMirror.mirrorPose(blueScoreAudience)
    val redScoreAudience: Pose = FieldMirror.mirrorPose(blueScoreFar)
}