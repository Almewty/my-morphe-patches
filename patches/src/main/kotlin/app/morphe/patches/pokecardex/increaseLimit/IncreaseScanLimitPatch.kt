package app.morphe.patches.pokecardex.increaseLimit

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patches.pokecardex.shared.Constants.COMPATIBILITY_POKECARDEX

@Suppress("unused")
val increaseScanLimitPatch = patch(
    name = "Increase scan limit",
    description = "Increases the free scan limit from 30 to 50 scans",
) {
    compatibleWith(COMPATIBILITY_POKECARDEX)

    execute {
        // Return 50 instead of the original limit.
        IncreaseScanLimitFingerprint.method.addInstructions(
            0,
            """
                const/16 v0, 0x32
                return v0
            """
        )
    }
}
