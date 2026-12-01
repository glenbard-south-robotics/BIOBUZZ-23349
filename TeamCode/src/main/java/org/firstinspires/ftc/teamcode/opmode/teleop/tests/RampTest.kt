package org.firstinspires.ftc.teamcode.opmode.teleop.tests

import com.pedropathing.ivy.Scheduler.schedule
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import org.firstinspires.ftc.teamcode.opmode.CommandOpMode
import org.firstinspires.ftc.teamcode.opmode.PedroCommandOpMode
import org.firstinspires.ftc.teamcode.subsystems.blocker.Blocker
import org.firstinspires.ftc.teamcode.subsystems.ramp.Ramp

@TeleOp(name = "BlockerTest", group = "Tests")
class RampTest : CommandOpMode() {
    private lateinit var ramp: Blocker

    override fun onInit() {
        ramp = Blocker(hardware)

        schedule(ramp.teleopRun(bindings))
    }
}
