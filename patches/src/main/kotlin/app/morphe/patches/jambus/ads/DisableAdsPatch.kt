package app.morphe.patches.jambus.ads

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patches.jambus.license.disableLicenseCheckPatch
import app.morphe.patches.jambus.shared.Constants.COMPATIBILITY_JAM_BUS

private const val AD_JNI_HELPER = "Lcom/facebook/appevents/a/AdJniHelper;"
private const val AD_ADAPTER = "Lcom/facebook/appevents/a/adapter/AdAdapter;"

@Suppress("unused")
val disableAdsPatch = bytecodePatch(
    name = "Disable ads",
    description = "Never shows ads, and gives \"watch an ad\" rewards, such as an extra parking slot, at once",
) {
    compatibleWith(COMPATIBILITY_JAM_BUS)

    dependsOn(disableLicenseCheckPatch)

    execute {
        // Interstitial: report it closed at once. AdUtils does the same itself
        // when it has no adapter for the key, so the game carries on normally.
        ShowInterstitialFingerprint.method.addInstructions(
            0,
            """
                const-string v0, ""
                invoke-static {p0, v0}, $AD_JNI_HELPER->onNonRewardedAdClosedSafe(Ljava/lang/String;Ljava/lang/String;)V
                return-void
            """,
        )
        ShowBannerFingerprint.method.addInstructions(0, "return-void")
        ShowWithAlphaFingerprint.method.addInstructions(0, "return-void")

        // Rewarded: instead of showing the ad, send the game the callbacks a
        // fully watched ad sends: shown, displayed, reward earned, dismissed.
        // p0 = this adapter, p1:p2 = the rewarded lifecycle id.
        ShowRewardedFingerprint.method.addInstructions(
            0,
            """
                invoke-virtual {p0}, $AD_ADAPTER->onSdkAdShowing()V
                invoke-virtual {p0}, $AD_ADAPTER->onSdkAdDisplayed()V
                invoke-virtual {p0, p1, p2}, $AD_ADAPTER->onSdkRewardedAdRewardEarned(J)V
                invoke-virtual {p0, p1, p2}, $AD_ADAPTER->onSdkRewardedAdDismissed(J)V
                return-void
            """,
        )
    }
}
