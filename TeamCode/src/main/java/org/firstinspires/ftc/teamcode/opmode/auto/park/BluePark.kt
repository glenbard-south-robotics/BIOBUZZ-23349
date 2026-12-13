package org.firstinspires.ftc.teamcode.opmode.auto.park

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.opmode.auto.parkLinear
import org.firstinspires.ftc.teamcode.opmode.positions.ParkPositions
import org.firstinspires.ftc.teamcode.opmode.positions.StartPositions

@Autonomous(name = "BlueAudienceFlowerToAudience", group = "BluePark", preselectTeleOp = "BlueCompetition")
class BlueAudienceFlowerToAudience :
    BasePark(
        parkPath = parkLinear(StartPositions.blueAudienceFlower, ParkPositions.blueAudience),
        alliance = Alliance.BLUE,
    )

@Autonomous(name = "BlueAudienceFlowerToFar", group = "BluePark", preselectTeleOp = "BlueCompetition")
class BlueAudienceFlowerToFar :
    BasePark(
        parkPath = parkLinear(StartPositions.blueAudienceFlower, ParkPositions.blueFar),
        alliance = Alliance.BLUE,
    )

@Autonomous(name = "BlueFarFlowerToAudience", group = "BluePark", preselectTeleOp = "BlueCompetition")
class BlueFarFlowerToAudience :
    BasePark(
        parkPath = parkLinear(StartPositions.blueFarFlower, ParkPositions.blueAudience),
        alliance = Alliance.BLUE,
    )

@Autonomous(name = "BlueFarFlowerToFar", group = "BluePark", preselectTeleOp = "BlueCompetition")
class BlueFarFlowerToFar :
    BasePark(
        parkPath = parkLinear(StartPositions.blueFarFlower, ParkPositions.blueFar),
        alliance = Alliance.BLUE,
    )
