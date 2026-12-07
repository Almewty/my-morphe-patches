package app.morphe.patches.pokecardex.disableCounter

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.opcode
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.Opcode

/**
 * Matches the ScanPreferences method that increments the scan counter:
 * `prefs.edit().putInt("scan_count", getScanCount() + 1).apply()`.
 *
 * Matched by its code rather than its obfuscated name, which changes between
 * app versions (`c()` in 8.7.2, `d()` in 8.20.2). The `+ 1` tells it apart
 * from the reset method, which also writes "scan_count".
 */
object DisableCounterFingerprint : Fingerprint(
    definingClass = "Lcom/application/pokecardex/managers/ScanPreferences;",
    returnType = "V",
    parameters = listOf(),
    filters = listOf(
        string("scan_count"),
        opcode(Opcode.ADD_INT_LIT8),
    ),
)
