package yandex.sdk.common.js.api

import yandex.sdk.ads.js.api.*

external interface YandexSDK {
    val features: YandexFeatures
    val adv: YandexAdv

    fun getPlayer(): dynamic
    fun isAvailableMethod(method: String): dynamic
}
