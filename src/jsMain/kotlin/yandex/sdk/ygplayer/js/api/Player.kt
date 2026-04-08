package yandex.sdk.ygplayer.js.api

external interface Player {
    fun isAuthorized(): Boolean
    fun getName(): String
    fun getPhoto(size: String): String
    fun getUniqueID(): String
}
