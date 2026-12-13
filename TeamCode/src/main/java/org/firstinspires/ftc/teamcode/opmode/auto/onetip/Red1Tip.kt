package org.firstinspires.ftc.teamcode.opmode.auto.onetip

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.opmode.auto.parkCurve
import org.firstinspires.ftc.teamcode.opmode.positions.OneTipPositions
import org.firstinspires.ftc.teamcode.opmode.positions.ParkPositions
import org.firstinspires.ftc.teamcode.opmode.positions.ScorePositions
import org.firstinspires.ftc.teamcode.opmode.positions.StartPositions

@Autonomous(
    name = "Red1Tip",
    group = "Red1Tip",
    preselectTeleOp = "RedCompetition"
)
class Red1Tip :
    Base1Tip(
        startToScorePath = parkCurve(
            StartPositions.redAudienceFlower,
            OneTipPositions.redAudienceFlowerToAudienceScoreCP1,
            OneTipPositions.redAudienceFlowerToAudienceScoreCP2,
            ScorePositions.redScoreAudience
        ),
        scoreToParkPath = parkCurve(
            ScorePositions.redScoreAudience,
            OneTipPositions.redAudienceScoreToAudienceParkCP1,
            ParkPositions.redAudience
        ),
        alliance = Alliance.RED,
    )
