package app.morphe.patches.pokecardex.scans

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.literal
import app.morphe.patcher.opcode
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.Opcode

/**
 * Matches the ScanPreferences method that increments the saved scan counter:
 * `prefs.edit().putInt("scan_count", getScanCount() + 1).apply()`.
 *
 * Matched by its code rather than its obfuscated name, which changes between
 * app versions (`c()` in 8.7.2, `d()` in 8.20.2). The `+ 1` tells it apart
 * from the reset method, which also writes "scan_count".
 */
object IncrementScanCountFingerprint : Fingerprint(
    definingClass = "Lcom/application/pokecardex/managers/ScanPreferences;",
    returnType = "V",
    parameters = listOf(),
    // Filters must be in bytecode order: the count is incremented before
    // the "scan_count" key is loaded.
    filters = listOf(
        opcode(Opcode.ADD_INT_LIT8),
        string("scan_count"),
    ),
)

/**
 * Matches the CameraScanViewModel method that uses up one scan while
 * scanning. It increments the saved counter and a separate in-memory counter
 * for the current scan session, and flags the limit as reached at the free
 * limit. "scan_limit_reached" is the analytics event it logs then.
 */
object ConsumeScanFingerprint : Fingerprint(
    definingClass = "Lcom/application/pokecardex/ui/camera/viewmodel/CameraScanViewModel;",
    returnType = "Z",
    parameters = listOf(),
    strings = listOf("scan_limit_reached"),
)

/**
 * Matches the CameraScanViewModel.Companion getter that returns the free
 * scan limit (30).
 *
 * Matched by the constant rather than the obfuscated method name. The other
 * getters on this companion return different constants (2000, 5000).
 */
object ScanLimitFingerprint : Fingerprint(
    definingClass = "Lcom/application/pokecardex/ui/camera/viewmodel/CameraScanViewModel\$Companion;",
    returnType = "I",
    parameters = listOf(),
    filters = listOf(
        literal(30),
    ),
)
