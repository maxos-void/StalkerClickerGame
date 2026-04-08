package scenes.overlays

import characters.assets.*
import gameSession
import korlibs.datastructure.*
import korlibs.image.bitmap.*
import korlibs.image.color.*
import korlibs.image.format.*
import korlibs.image.text.*
import korlibs.io.async.*
import korlibs.io.file.std.*
import korlibs.korge.input.*
import korlibs.korge.scene.*
import korlibs.korge.tween.*
import korlibs.korge.ui.*
import korlibs.korge.view.*
import korlibs.math.interpolation.*
import korlibs.time.*
import kotlinx.coroutines.*
import scenes.*
import session.*

class MenuOverlay(
    override val scene: MainScene
): GameOverlay(scene) {

    override lateinit var overlay: Container

    private var isGame: Boolean = false

    public override suspend fun initOverlay() { super.initOverlay()

        overlay = scene.sceneView.container {
            visible = false
            onClick {  }

            val background = image(resourcesVfs["load/loadscreen.png"].readBitmap()) {
                anchor(.5, .5)
                position(scene.views.virtualWidth / 2, scene.views.virtualHeight / 2)
                smoothing = false
            }

            val fogBitmap = resourcesVfs["load/fog01.png"].readBitmap()

            val fog1 = image(fogBitmap) {
                alpha = 0.8
                y = scene.views.virtualHeightDouble - fogBitmap.height.toDouble()
            }
            val fog2 = image(fogBitmap) {
                alpha = 0.8
                y = scene.views.virtualHeightDouble - fogBitmap.height.toDouble()
                x = -fogBitmap.width.toDouble()
            }

            fog2.x = -fogBitmap.width.toDouble()


            val game = uiButton(if (!isGame) "НАЧАТЬ ИГРУ" else "ПРОДОЛЖИТЬ") {
                this.textSize = 32.0
                richText = RichTextData(
                    text = "НАЧАТЬ ИГРУ",
                    font = AssetLibrary.MAIN_FONT,
                    textSize = 32.0
                )
                this.size(300.0, 60.0)
                this.bgColorOut = Colors["#72541ef9"]
                val centerX = scene.views.virtualWidth / 2.0 - this.width / 2.0
                val centerY = scene.views.virtualHeight / 2.0 - this.height / 2.0 - 60

                this.position(centerX, centerY)
            }
            game.onDown {
                this.stage?.launchImmediately {
                    this.tween(this::alpha[0.0], time = 1.seconds)
                    if (!isGame) {
                        scene.startGame()
                        game.richText = game.richText.withText("ПРОДОЛЖИТЬ")
                        isGame = true
                    } else {
                        this.visible = false
                        gameSession.startGamePlay()
                    }
                }
            }

            val settings = uiButton {
                richText = RichTextData(
                    text = "НАСТРОЙКИ",
                    font = AssetLibrary.MAIN_FONT,
                    textSize = 32.0
                )
                this.size(300.0, 60.0)
                this.bgColorOut = Colors["#72541ef9"]
                val centerX = scene.views.virtualWidth / 2.0 - this.width / 2.0
                val centerY = scene.views.virtualHeight / 2.0 - this.height / 2.0

                this.position(centerX, centerY)

                onDown {
                    scene.settingsOverlay.open()
                }
            }

            val exit = uiButton {
                richText = RichTextData(
                    text = "ВЫЙТИ",
                    font = AssetLibrary.MAIN_FONT,
                    textSize = 32.0
                )

                this.size(300.0, 60.0)
                this.bgColorOut = Colors["#72541ef9"]
                val centerX = scene.views.virtualWidth / 2.0 - this.width / 2.0
                val centerY = scene.views.virtualHeight / 2.0 - this.height / 2.0 + 60

                this.position(centerX, centerY)
            }

            val speed = 50.0

            val updater = addUpdater { dt ->

                val delta = dt.seconds * speed

                fog1.x += delta
                fog2.x += delta

                if (fog1.x >= scene.views.virtualWidth) {
                    fog1.x = fog2.x - fogBitmap.width
                }

                if (fog2.x >= scene.views.virtualWidth) {
                    fog2.x = fog1.x - fogBitmap.width
                }
            }
        }
    }


}
