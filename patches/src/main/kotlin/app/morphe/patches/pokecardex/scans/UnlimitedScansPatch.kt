package app.morphe.patches.pokecardex.scans

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patches.pokecardex.shared.Constants.COMPATIBILITY_POKECARDEX

// The scanner entry, adding several cards to a binder at once and the
// remaining-scans badge compare this limit against the saved scan count.
private const val SCAN_LIMIT = 1000

@Suppress("unused")
val unlimitedScansPatch = patch(
    name = "Unlimited scans",
    description = "Stops scans from being counted and raises the free scan limit from 30 to $SCAN_LIMIT",
) {
    compatibleWith(COMPATIBILITY_POKECARDEX)

    execute {
        // Return before the saved counter is incremented.
        IncrementScanCountFingerprint.method.addInstructions(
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

        ScanLimitFingerprint.method.addInstructions(
            0,
            """
                const/16 v0, $SCAN_LIMIT
                return v0
            """
        )
    }
}
