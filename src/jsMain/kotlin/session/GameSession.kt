package session

import korlibs.korge.scene.*
import korlibs.korge.view.*
import scenes.overlays.*
import session.player.*
import yandex.sdk.common.*
import yandex.sdk.ygplayer.*

class GameSession {

    private var pauseOverlay: PauseOverlay? = null
    //private var menuOverlay: Container? = null


    enum class PauseSwitch { ON, OFF }

    var gamePlayActive: Boolean = false
        private set

    fun stopGamePlay() {
        ysdk?.features?.GameplayAPI?.stop()
        gamePlayActive = false
    }

    fun startGamePlay() {
        ysdk?.features?.GameplayAPI?.start()
        gamePlayActive = true
    }

    suspend fun pause(switch: PauseSwitch, scene: Scene? = null) {
        when (switch) {
            PauseSwitch.ON -> {
                if (scene == null) return
                if (pauseOverlay != null) {
                    pauseOverlay?.open()
                    //pauseOverlay?.overlay?.visible = true
                    return
                }
                pauseOverlay = PauseOverlay(scene).apply {
                    initOverlay()
                    open()
                }
                ysdk?.features?.GameplayAPI?.stop()
            }

            PauseSwitch.OFF -> {
                //pauseOverlay?.removeFromParent()
                pauseOverlay?.overlay?.visible = false
                pauseOverlay = null
                ysdk?.features?.GameplayAPI?.start()
            }
        }
    }

    val player = PlayerActive()
    var isFirstTime = true
        private set

    val ygPlayer = PlayerWrapper()

    fun initActivePlayer() {
        getMark { isFirstTime ->
            this.isFirstTime = isFirstTime
            if (isFirstTime) setMark()
            println("Впервые: $isFirstTime")
        }
        getScore { score ->
            player.initPoints(score)
            println("Очков: ${player.score}")
        }
    }



}
