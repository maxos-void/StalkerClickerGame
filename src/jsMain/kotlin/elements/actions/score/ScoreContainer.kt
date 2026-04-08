package elements.actions.score

import gameSession
import korlibs.image.color.*
import korlibs.image.font.*
import korlibs.image.format.*
import korlibs.image.text.*
import korlibs.io.async.*
import korlibs.io.file.std.*
import korlibs.io.resources.*
import korlibs.io.stream.*
import korlibs.korge.animate.*
import korlibs.korge.annotations.*
import korlibs.korge.tween.*
import korlibs.korge.ui.*
import korlibs.korge.view.*
import korlibs.korge.view.align.*
import korlibs.korge.view.filter.*
import korlibs.math.geom.*
import korlibs.time.*
import scenes.*

class ScoreContainer(
    private val scene: MainScene
) {

    var score: Text? = null
        private set


    fun update() {
        score?.text = "${gameSession.player.score} $"
    }

    suspend fun SContainer.getScoreContainer(): UIContainer {
        return uiContainer(Size(160, 85)) {
            alpha = 0.0
            this.visible = false

            var imgFilter: DropshadowFilter? = null
            val img = image(resourcesVfs["images/balance_layout.png"].readBitmap()) {
                size = Size(160, 85)
                anchor(.5, .5)
                position(80, 42.5)
                smoothing = true
                imgFilter = DropshadowFilter(
                    dropX = 0.5,
                    dropY = 0.5,
                    shadowColor = Colors["#aaff01"], // "#aaff00"
                    blurRadius = 3.5
                )
                filter = imgFilter
            }

            var i = 1.0
            var conv: Boolean = false
           //val fromR = 0xAA; val toR = 0xFF
           //val fromG = 0xFF; val toG = 0xEC
           //val fromB = 0x01; val toB = 0x00

            addUpdater {

                if (!conv) {
                    imgFilter?.blurRadius = i
                    i += 0.1
                    if (i >= 5.0) conv = true
                } else {
                    imgFilter?.blurRadius = i
                    i -= 0.1
                    if (i <= 1.0) conv = false
                }
            }

            val myFont = resourcesVfs["fonts/Shoemaker.ttf"].readTtfFont()

            val scoreText = text("${gameSession.player.score}J + $", textSize = 32.0) {
                font = myFont
                alignment = TextAlignment.MIDDLE_CENTER
                position(80, 44.5)
                //this.x = img.pos.x - 12
                //color = Colors.WHITE
                color = Colors["#aaff00"]

            }

            score = scoreText

            this.alignTopToTopOf(scene.sceneView, 6.0)
            this.alignLeftToLeftOf(scene.sceneView, 6.0)

        }
    }
}
