package org.firstinspires.ftc.teamcode.opmode.auto.onetip

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.model.Alliance

@Autonomous(name = "Red1TipFar", group = "1Tip", preselectTeleOp = "RedCompetition")
class Red1TipFar : Base1Tip(Base1TipConfig.startAudienceFlowerRed, Base1TipConfig.score, Alliance.RED)

@Autonomous(name = "Red1TipClose", group = "1Tip", preselectTeleOp = "BlueCompetition")
class Red1TipClose : Base1Tip(Base1TipConfig.startCloseRed, Base1TipConfig.score, Alliance.RED)
