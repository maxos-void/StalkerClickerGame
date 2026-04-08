package scenes.overlays

import elements.actions.click.*
import gameSession
import korlibs.image.color.*
import korlibs.image.format.*
import korlibs.image.text.*
import korlibs.io.file.std.*
import korlibs.korge.input.*
import korlibs.korge.scene.*
import korlibs.korge.view.*
import kotlinx.coroutines.*
import session.GameSession.PauseSwitch

class PauseOverlay(
    scene: Scene
): GameOverlay(scene) {

    override lateinit var overlay: Container

    public override suspend fun initOverlay() {
        overlay = scene.sceneView.container { super.initOverlay()
            visible = false
            val overlay = solidRect(scene.views.virtualWidth, scene.views.virtualHeight, Colors["#000000AA"])
            overlay.alpha = 0.7

            val textPause = text("ПАУЗА", textSize = 64.0) {
                alignment = TextAlignment.MIDDLE_CENTER
                position(scene.views.virtualWidth / 2, scene.views.virtualHeight / 3.3)
                color = Colors.WHITE
            }

            val subtextPause = text("(нажми для продолжения)", textSize = 24.0) {
                alignment = TextAlignment.MIDDLE_CENTER
                position(scene.views.virtualWidth / 2, scene.views.virtualHeight / 2.7)
                color = Colors.WHITE
            }

            val playIcon = image(resourcesVfs["images/arrow.svg"].readBitmap()) {
                anchor(0.5, 0.5)
                position(textPause.x, (scene.views.virtualHeight / 2))
            }

            playIcon.width = textPause.width / 1.4
            playIcon.height = textPause.width / 1.4

            onClick {
                println("Клик по оверлею паузы")
                scene.launch {
                    val anim = playIcon.animateScale(ClickPower.LOW)
                    anim.awaitComplete()
                    gameSession.pause(PauseSwitch.OFF)
                }
            }
        }
    }
}
