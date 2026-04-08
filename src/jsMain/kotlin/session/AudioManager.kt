package session

import korlibs.audio.sound.*
import settings

object AudioManager {
    val musicGroup = SoundChannelGroup(settings.musicVolume / 100)
    val soundGroup = SoundChannelGroup(settings.soundVolume / 100)
}
