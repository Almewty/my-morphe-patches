package app.morphe.patches.jambus.ads

import app.morphe.patcher.Fingerprint

/*
 * The native game asks for every ad through the static Java bridge AdUtils
 * (hidden in the com.facebook.appevents.a package), which hands it to one
 * AdAdapter per ad network (AppLovin MAX, AdMob, Unity, ironSource, ...).
 */
private const val AD_UTILS = "Lcom/facebook/appevents/a/AdUtils;"
private const val AD_ADAPTER = "Lcom/facebook/appevents/a/adapter/AdAdapter;"

/** AdUtils.show(String adapterKey): shows an interstitial. */
object ShowInterstitialFingerprint : Fingerprint(
    definingClass = AD_UTILS,
    name = "show",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

/** AdUtils.showBanner(String adapterKey). */
object ShowBannerFingerprint : Fingerprint(
    definingClass = AD_UTILS,
    name = "showBanner",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
)

/** AdUtils.showWithAlpha(String adapterKey, float alpha): shows a native ad. */
object ShowWithAlphaFingerprint : Fingerprint(
    definingClass = AD_UTILS,
    name = "showWithAlpha",
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "F"),
)

/**
 * AdAdapter.showRewarded(long lifecycleId): shows a rewarded ad. Runs on the
 * main thread, after the native call has returned, for every ad network.
 */
object ShowRewardedFingerprint : Fingerprint(
    definingClass = AD_ADAPTER,
    name = "showRewarded",
    returnType = "V",
    parameters = listOf("J"),
)
