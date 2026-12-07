package app.morphe.patches.pokecardex.increaseLimit

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.literal

/**
 * Matches the CameraScanViewModel.Companion getter that returns the free
 * scan limit (30).
 *
 * Matched by the constant rather than the obfuscated method name. The other
 * getters on this companion return different constants (2000, 5000).
 */
object IncreaseScanLimitFingerprint : Fingerprint(
    definingClass = "Lcom/application/pokecardex/ui/camera/viewmodel/CameraScanViewModel\$Companion;",
    returnType = "I",
    parameters = listOf(),
    filters = listOf(
        literal(30),
    ),
)
