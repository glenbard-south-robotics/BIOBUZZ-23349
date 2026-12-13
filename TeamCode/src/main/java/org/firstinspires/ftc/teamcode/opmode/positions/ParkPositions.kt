package org.firstinspires.ftc.teamcode.opmode.positions

import com.pedropathing.api.PoseFactory
import com.pedropathing.math.Pose
import org.firstinspires.ftc.teamcode.util.FieldMirror

object ParkPositions {
    val poseFactory: PoseFactory = PoseFactory.degrees()

    val blueAudience: Pose =
        poseFactory.of(
            130.75,
            22.75,
            180.0,
        )

    val blueFar: Pose =
        poseFactory.of(
            130.75,
            46.75,
            180.0,
        )

    // Mirrored across the diagonal, so blue audience is red far.
    val redFar: Pose = FieldMirror.mirrorPose(blueAudience)
    val redAudience: Pose = FieldMirror.mirrorPose(blueFar)
}
