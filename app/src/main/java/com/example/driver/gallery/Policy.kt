package com.example.driver.gallery

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Rideshare driver check: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.82f
    const val LIVENESS = 0.60f
    const val COOLDOWN_SEC = 30
    const val MAX_FAILS = 3
    const val FRAME_GAP_MS = 600L
    const val NOUN = "driver"
    const val ID_LABEL = "driver id"

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
