package org.firstinspires.ftc.teamcode.opmode.auto.twotip

import com.pedropathing.api.PoseFactory
import com.pedropathing.math.Pose

object Base2TipConfig {
    private val poseFactory: PoseFactory = PoseFactory.degrees()

    val startAudienceRed: Pose = poseFactory.of(58.75, 10.75, 90.0)
    val audienceFlowerRed: Pose = poseFactory.of(19.75, 46.75, 180.0)
    val inAudienceFlowerRed: Pose = poseFactory.of(10.75, 46.75, 180.0)

    val scoreAudienceRed: Pose = poseFactory.of(58.75, 124.75, -90.0)
    val scoreAudienceControlRed: Pose = poseFactory.of(28.75, 124.75, -90.0)
    val farFlowerRed: Pose = poseFactory.of(46.75, 121.75, 90.0)
    val inFarFlowerRed: Pose = poseFactory.of(46.75, 130.75, 90.0)

    val parkRedFar: Pose = poseFactory.of(10.75, 115.75, -90.0)
}
