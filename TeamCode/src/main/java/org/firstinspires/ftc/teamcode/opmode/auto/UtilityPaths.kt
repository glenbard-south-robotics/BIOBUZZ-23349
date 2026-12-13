package org.firstinspires.ftc.teamcode.opmode.auto

import com.pedropathing.api.Paths
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path

/**
 * Just a straight line from `start` to `end`
 */
fun parkLinear(
    start: Pose,
    end: Pose,
): Path = Paths.line(start, end).linear(start, end)

/**
 * Curve park from `start` to `end`
 */
fun parkCurve(
    start: Pose,
    end: Pose,
    vararg cps: Pose,
): Path = Paths.curve(start, *cps, end).linear(start, end)