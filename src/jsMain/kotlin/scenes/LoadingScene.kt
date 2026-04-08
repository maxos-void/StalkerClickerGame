package scenes

import korlibs.image.format.*
import korlibs.image.text.*
import korlibs.io.file.std.*
import korlibs.korge.scene.*
import korlibs.korge.view.*
import korlibs.math.geom.*
import korlibs.time.*
import kotlinx.coroutines.*

class LoadingScene: Scene (
) {

    lateinit var loadScreen: Image
        private set

    override suspend fun SContainer.sceneInit() {

    }

    override suspend fun SContainer.sceneMain() {

        loadScreen = image(resourcesVfs["load/loadscreen.png"].readBitmap()) {
            anchor(.5, .5)
            position(views.virtualWidth / 2, views.virtualHeight / 2)
            smoothing = false

        }

        val fogBitmap = resourcesVfs["load/fog01.png"].readBitmap()

        val fog1 = image(fogBitmap) {
            alpha = 0.8
            y = views.virtualHeightDouble - fogBitmap.height.toDouble()
        }
        val fog2 = image(fogBitmap) {
            alpha = 0.8
            y = views.virtualHeightDouble - fogBitmap.height.toDouble()
            x = -fogBitmap.width.toDouble()
        }

        fog2.x = -fogBitmap.width.toDouble()

        val loader = image(resourcesVfs["load/loader.svg"].readBitmap()) {
            anchor(0.5, 0.5)
            position(views.virtualWidth / 2, views.virtualHeight / 2.7)
            scale = 1.3
            blendMode = BlendMode.ADD
        }


        val textLoader = text("ЗАГРУЗКА", 32) {
            alignment = TextAlignment.CENTER
            position(views.virtualWidth / 2, views.virtualHeight / 1.9)
            blendMode = BlendMode.ADD
        }

        val speed = 50.0
        var delay = false

        val updater = addUpdater { dt ->
            this.stage?.launch {
                if (delay) return@launch
                delay = true
                val text = textLoader.text
                if (text.contains("...")) {
                    textLoader.text = "ЗАГРУЗКА"
                } else textLoader.text = "$text."
                delay(0.5.seconds)
                delay = false
            }

            val delta = dt.seconds * speed

            loader.rotation += 1.degrees

            fog1.x += delta
            fog2.x += delta

            if (fog1.x >= views.virtualWidth) {
                fog1.x = fog2.x - fogBitmap.width
            }

            if (fog2.x >= views.virtualWidth) {
                fog2.x = fog1.x - fogBitmap.width
            }
        }
    }

    override suspend fun sceneAfterInit() {

    }

}
