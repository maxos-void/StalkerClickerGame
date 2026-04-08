package characters.assets

import korlibs.audio.sound.*
import korlibs.image.bitmap.*

data class CharacterAssets(
    val skin: Bitmap,
    val painSound: Sound,
    val deathSound: Sound
)
