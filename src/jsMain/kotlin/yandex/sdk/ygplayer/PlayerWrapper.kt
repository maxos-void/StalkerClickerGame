package yandex.sdk.ygplayer

import korlibs.io.net.*
import yandex.sdk.common.*

class PlayerWrapper() {

    val isAuthorized: Boolean
        get() = ygNakedPlayer?.isAuthorized() ?: false

    val name: String
        get() = if (isAuthorized) ygNakedPlayer?.getName() ?: "Гость" else "Гость"

    val uid: String
        get() = ygNakedPlayer?.getUniqueID() ?: "none"

    fun getAvatar(size: PhotoSize = PhotoSize.MEDIUM): URL {
        return ygNakedPlayer?.getPhoto(size.value)?.let {
            URL.invoke(it)
        } ?: URL.invoke("")

    }

}
