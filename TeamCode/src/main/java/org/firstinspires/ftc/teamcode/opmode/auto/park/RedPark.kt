package org.firstinspires.ftc.teamcode.opmode.auto.park

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.opmode.auto.parkLinear
import org.firstinspires.ftc.teamcode.opmode.positions.ParkPositions
import org.firstinspires.ftc.teamcode.opmode.positions.StartPositions

@Autonomous(name = "RedAudienceFlowerToAudience", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedAudienceFlowerToAudience :
    BasePark(
        parkPath = parkLinear(StartPositions.redAudienceFlower, ParkPositions.redAudience),
        alliance = Alliance.RED,
    )

@Autonomous(name = "RedAudienceFlowerToFar", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedAudienceFlowerToFar :
    BasePark(
        parkPath = parkLinear(StartPositions.redAudienceFlower, ParkPositions.redFar),
        alliance = Alliance.RED,
    )

@Autonomous(name = "RedFarFlowerToAudience", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedFarFlowerToAudience :
    BasePark(
        parkPath = parkLinear(StartPositions.redFarFlower, ParkPositions.redAudience),
        alliance = Alliance.RED,
    )

@Autonomous(name = "RedFarFlowerToFar", group = "RedPark", preselectTeleOp = "RedCompetition")
class RedFarFlowerToFar :
    BasePark(
        parkPath = parkLinear(StartPositions.redFarFlower, ParkPositions.redFar),
        alliance = Alliance.RED,
    )
