package yandex.sdk.ads

import gameSession
import korlibs.io.async.*
import korlibs.korge.scene.*
import session.*
import yandex.sdk.ads.js.bridge.*
import yandex.sdk.common.ysdk

fun showRewardedAd(
    onRewarded: () -> Unit,
    onClosed: () -> Unit = {},
    onError: (String) -> Unit = {},
    scene: Scene
) {
    val sdk = ysdk ?: return
    sdk.features.GameplayAPI?.stop()

    scene.launchImmediately {
        gameSession.pause(GameSession.PauseSwitch.ON, scene)
    }

    showRewardedAdJS(sdk,
        {
            onRewarded()
            //sdk.features.GameplayAPI?.start()
        },
        {
            onClosed()
            sdk.features.GameplayAPI?.start()
            scene.launchImmediately {
                gameSession.pause(GameSession.PauseSwitch.OFF)
            }
        },
        { e -> onError(e)
            sdk.features.GameplayAPI?.start()
        }
    )

}

fun showInterstitialAd(
    onClosed: () -> Unit = {},
    onError: (String) -> Unit = {}
) {
    val sdk = ysdk ?: return
    sdk.features.GameplayAPI?.stop()

    val callbacks = js("({})")
    callbacks["onClose"] = { _: dynamic ->
        onClosed()
        sdk.features.GameplayAPI?.start()
    }
    callbacks["onError"] = { error: dynamic ->
        onError(error.toString())
        sdk.features.GameplayAPI?.start()
    }

    sdk.adv.showFullscreenAdv(callbacks)
}
