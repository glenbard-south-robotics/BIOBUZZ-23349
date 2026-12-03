package org.firstinspires.ftc.teamcode.opmode.auto.twotip

import com.pedropathing.api.Paths
import com.pedropathing.paths.Path
import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance
import org.firstinspires.ftc.teamcode.opmode.auto.twotip.Base2TipConfig as C

val redStartToStartingFlower: Path =
    Paths.line(C.startAudienceRed, C.audienceFlowerRed).linear(C.startAudienceRed, C.audienceFlowerRed)
val redIntoStartingFlower: Path =
    Paths.line(C.audienceFlowerRed, C.inAudienceFlowerRed).constant(C.inAudienceFlowerRed)

val redToScore: Path =
    Paths.curve(C.audienceFlowerRed, C.scoreAudienceControlRed, C.scoreAudienceRed).linear(C.audienceFlowerRed, C.scoreAudienceRed)
val redScoreToFlower: Path = Paths.line(C.scoreAudienceRed, C.farFlowerRed).linear(C.scoreAudienceRed, C.farFlowerRed)
val redIntoScoreFlower: Path =
    Paths.line(C.farFlowerRed, C.inFarFlowerRed).constant(C.inFarFlowerRed)

val redScoreToPark: Path = Paths.line(C.scoreAudienceRed, C.parkRedFar).constant(C.parkRedFar)

@Autonomous(
    name = "Red2Tip",
    group = "2Tip",
    preselectTeleOp = "RedCompetition",
)
class Red2Tip :
    Base2Tip(
        redStartToStartingFlower,
        redIntoStartingFlower,
        redToScore,
        redScoreToFlower,
        redIntoScoreFlower,
        redScoreToPark,
        Alliance.RED,
    )
