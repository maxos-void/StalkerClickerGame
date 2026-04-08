package session

import korlibs.audio.sound.*
import korlibs.korge.scene.*
import korlibs.korge.view.*
import korlibs.render.*

class Settings(
    val views: Views
) {
    var musicVolume: Double = 50.0
        private set
    var soundVolume: Double = 100.0
        private set
    var quality: GameWindow.Quality = GameWindow.Quality.AUTOMATIC
        private set

    fun changeQuality(quality: GameWindow.Quality) {
        views.gameWindow.quality = quality
    }

    fun changeMusicVolume(volume: Double) {
        change(AudioManager.musicGroup, volume)
    }

    fun changeSoundsVolume(volume: Double) {
        change(AudioManager.soundGroup, volume)
    }

    private fun change(group: SoundChannelGroup, volume: Double) {
        group.volume = volume / 100
    }

}
