package org.firstinspires.ftc.teamcode.opmode.auto.park

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.util.FieldMirror

val startAudienceFlowerRed = FieldMirror.mirrorPose(startAudienceFlowerBlue)
val startFarFlowerRed = FieldMirror.mirrorPose(startFarFlowerBlue)

val parkAudienceRed = FieldMirror.mirrorPose(parkAudienceBlue)
val parkFarRed = FieldMirror.mirrorPose(parkFarBlue)

@Autonomous(name =  "RedParkAudienceFlowerToAudience", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedParkAudienceFlowerToAudience : BasePark(
    points = listOf(startAudienceFlowerRed, parkAudienceRed),
    alliance = Alliance.RED
)

@Autonomous(name =  "RedParkAudienceFlowerToFar", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedParkAudienceFlowerToFar : BasePark(
    points = listOf(startAudienceFlowerRed, parkFarRed),
    alliance = Alliance.RED
)

@Autonomous(name =  "RedParkFarFlowerToAudience", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedParkFarFlowerToAudience : BasePark(
    points = listOf(startFarFlowerRed, parkAudienceRed),
    alliance = Alliance.RED
)

@Autonomous(name =  "RedParkFarFlowerToFar", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedParkFarFlowerToFar : BasePark(
    points = listOf(startFarFlowerRed, parkFarRed),
    alliance = Alliance.RED
)