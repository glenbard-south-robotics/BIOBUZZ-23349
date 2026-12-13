package org.firstinspires.ftc.teamcode.opmode.auto.onetip

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.opmode.auto.parkCurve
import org.firstinspires.ftc.teamcode.opmode.positions.OneTipPositions
import org.firstinspires.ftc.teamcode.opmode.positions.ParkPositions
import org.firstinspires.ftc.teamcode.opmode.positions.ScorePositions
import org.firstinspires.ftc.teamcode.opmode.positions.StartPositions

@Autonomous(
    name = "Blue1Tip",
    group = "Blue1Tip",
    preselectTeleOp = "BlueCompetition"
)
class Blue1Tip :
    Base1Tip(
        startToScorePath = parkCurve(
            StartPositions.blueFarFlower,
            OneTipPositions.blueFarFlowerToFarScoreCP1,
            OneTipPositions.blueFarFlowerToFarScoreCP2,
            ScorePositions.blueScoreFar
        ),
        scoreToParkPath = parkCurve(
            ScorePositions.blueScoreFar,
            OneTipPositions.blueFarScoreToFarParkCP1,
            ParkPositions.blueFar
        ),
        alliance = Alliance.BLUE,
    )
