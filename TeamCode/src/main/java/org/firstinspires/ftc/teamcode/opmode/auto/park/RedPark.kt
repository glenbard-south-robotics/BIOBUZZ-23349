package org.firstinspires.ftc.teamcode.opmode.auto.park

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.util.FieldMirror

val startAudienceFlowerRed = FieldMirror.mirrorPose(startAudienceFlowerBlue)
val startFarFlowerRed = FieldMirror.mirrorPose(startFarFlowerBlue)

val parkAudienceRed = FieldMirror.mirrorPose(parkAudienceBlue)
val parkFarRed = FieldMirror.mirrorPose(parkFarBlue)

@Autonomous(name = "RedParkAudienceFlowerToAudience", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedParkAudienceFlowerToAudience :
    BasePark(
        parkPath = parkLinear(startAudienceFlowerRed, parkAudienceRed),
        alliance = Alliance.RED,
    )

@Autonomous(name = "RedParkFarFlowerToAudience", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedParkFarFlowerToAudience :
    BasePark(
        parkPath = parkLinear(startFarFlowerRed, parkAudienceRed),
        alliance = Alliance.RED,
    )

@Autonomous(name = "RedParkAudienceFlowerToFar", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedParkAudienceFlowerToFar :
    BasePark(
        parkPath = parkLinear(startAudienceFlowerRed, parkFarRed),
        alliance = Alliance.RED,
    )

@Autonomous(name = "RedParkFarFlowerToFar", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedParkFarFlowerToFar :
    BasePark(
        parkPath = parkLinear(startFarFlowerRed, parkFarRed),
        alliance = Alliance.RED,
    )
