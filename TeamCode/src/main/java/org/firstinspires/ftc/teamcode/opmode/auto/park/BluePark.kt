package org.firstinspires.ftc.teamcode.opmode.auto.park

import com.pedropathing.math.Pose
import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance

val startAudienceFlowerBlue = Pose(105.750, 7.750)
val startFarFlowerBlue = Pose(133.750, 83.750)

val parkAudienceBlue = Pose(130.750, 26.750)
val parkFarBlue = Pose(130.750, 45.750)

@Autonomous(name =  "BlueParkAudienceFlowerToAudience", group = "BluePark")
class BlueParkAudienceFlowerToAudience : BasePark(
    points = listOf(startAudienceFlowerRed, parkAudienceRed),
    alliance = Alliance.BLUE
)

@Autonomous(name =  "BlueParkAudienceFlowerToFar", group = "BluePark")
class BlueParkAudienceFlowerToFar : BasePark(
    points = listOf(startAudienceFlowerRed, parkFarRed),
    alliance = Alliance.BLUE
)

@Autonomous(name =  "BlueParkFarFlowerToAudience", group = "BluePark")
class BlueParkFarFlowerToAudience : BasePark(
    points = listOf(startFarFlowerRed, parkAudienceRed),
    alliance = Alliance.BLUE
)

@Autonomous(name =  "BlueParkFarFlowerToFar", group = "BluePark")
class BlueParkFarFlowerToFar : BasePark(
    points = listOf(startFarFlowerRed, parkFarRed),
    alliance = Alliance.BLUE
)