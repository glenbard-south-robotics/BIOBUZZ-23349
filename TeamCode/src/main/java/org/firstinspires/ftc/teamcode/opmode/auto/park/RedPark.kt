package org.firstinspires.ftc.teamcode.opmode.auto.park

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.util.FieldMirror

val startAudienceFlowerRed = FieldMirror.mirrorPose(startAudienceFlowerBlue)
val startFarFlowerRed = FieldMirror.mirrorPose(startFarFlowerBlue)

val parkAudienceRed = FieldMirror.mirrorPose(parkAudienceBlue)
val parkFarRed = FieldMirror.mirrorPose(parkFarBlue)

@Autonomous(name = "RedParkAudienceFlowerToAudience", group = "RedPark")
class RedParkAudienceFlowerToAudience :
    BasePark(
        parkPath = parkLinear(startAudienceFlowerRed, parkAudienceRed),
        alliance = Alliance.BLUE,
    )

@Autonomous(name = "RedParkFarFlowerToAudience", group = "RedPark")
class RedParkFarFlowerToAudience :
    BasePark(
        parkPath = parkLinear(startFarFlowerRed, parkAudienceRed),
        alliance = Alliance.BLUE,
    )

@Autonomous(name = "RedParkAudienceFlowerToFar", group = "RedPark")
class RedParkAudienceFlowerToFar :
    BasePark(
        parkPath = parkLinear(startAudienceFlowerRed, parkFarRed),
        alliance = Alliance.BLUE,
    )

@Autonomous(name = "RedParkFarFlowerToFar", group = "RedPark")
class RedParkFarFlowerToFar :
    BasePark(
        parkPath = parkLinear(startFarFlowerRed, parkFarRed),
        alliance = Alliance.BLUE,
    )
