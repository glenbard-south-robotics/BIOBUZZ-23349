package org.firstinspires.ftc.teamcode.opmode.auto.park

import com.pedropathing.api.Paths
import com.pedropathing.api.PoseFactory
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance

val poseFactory: PoseFactory = PoseFactory.degrees()

val startAudienceFlowerBlue: Pose = poseFactory.of(105.750, 7.750, 90.0)
val startFarFlowerBlue: Pose = poseFactory.of(133.750, 83.750, 180.0)

val parkAudienceBlue: Pose = poseFactory.of(130.750, 26.750, 180.0)
val parkFarBlue: Pose = poseFactory.of(130.750, 45.750, 180.0)

fun parkLinear(
    start: Pose,
    end: Pose,
): Path = Paths.line(start, end).linear(start, end)

@Autonomous(name = "BlueParkAudienceFlowerToAudience", group = "BluePark", preselectTeleOp = "BlueCompetition")
class BlueParkAudienceFlowerToAudience :
    BasePark(
        parkPath = parkLinear(startAudienceFlowerBlue, parkAudienceBlue),
        alliance = Alliance.BLUE,
    )

@Autonomous(name = "BlueParkFarFlowerToAudience", group = "BluePark", preselectTeleOp = "BlueCompetition")
class BlueParkFarFlowerToAudience :
    BasePark(
        parkPath = parkLinear(startFarFlowerBlue, parkAudienceBlue),
        alliance = Alliance.BLUE,
    )

@Autonomous(name = "BlueParkAudienceFlowerToFar", group = "BluePark", preselectTeleOp = "BlueCompetition")
class BlueParkAudienceFlowerToFar :
    BasePark(
        parkPath = parkLinear(startAudienceFlowerBlue, parkFarBlue),
        alliance = Alliance.BLUE,
    )

@Autonomous(name = "BlueParkFarFlowerToFar", group = "BluePark", preselectTeleOp = "BlueCompetition")
class BlueParkFarFlowerToFar :
    BasePark(
        parkPath = parkLinear(startFarFlowerBlue, parkFarBlue),
        alliance = Alliance.BLUE,
    )
