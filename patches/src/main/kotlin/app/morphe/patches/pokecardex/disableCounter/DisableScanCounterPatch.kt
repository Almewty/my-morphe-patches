package app.morphe.patches.pokecardex.disableCounter

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patches.pokecardex.shared.Constants.COMPATIBILITY_POKECARDEX

@Suppress("unused")
val disableScanCounterPatch = patch(
    name = "Disable scan counter",
    description = "Stops scans from being counted, both the saved count and the count while scanning",
) {
    compatibleWith(COMPATIBILITY_POKECARDEX)

    execute {
        // Return before the saved counter is incremented.
        DisableCounterFingerprint.method.addInstructions(
            0,
            """
                return-void
            """
        )

        // Allow every scan without counting it in the current scan session.
        ConsumeScanFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
