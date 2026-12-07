package app.morphe.patches.pokecardex.disableCounter

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patches.pokecardex.shared.Constants.COMPATIBILITY_POKECARDEX

@Suppress("unused")
val disableScanCounterPatch = patch(
    name = "Disable scan counter",
    description = "Disables the scan counter increment, preventing the scan count from increasing",
) {
    compatibleWith(COMPATIBILITY_POKECARDEX)

    execute {
        // Return before the counter is incremented.
        DisableCounterFingerprint.method.addInstructions(
            0,
            """
                return-void
            """
        )
    }
}
