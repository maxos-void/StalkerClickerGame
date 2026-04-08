package scenes.overlays

import characters.assets.*
import korlibs.image.color.*
import korlibs.image.font.*
import korlibs.image.text.*
import korlibs.io.file.std.*
import korlibs.korge.input.*
import korlibs.korge.render.*
import korlibs.korge.scene.*
import korlibs.korge.style.*
import korlibs.korge.ui.*
import korlibs.korge.view.*
import korlibs.korge.view.align.*
import korlibs.math.geom.*
import korlibs.render.*
import scenes.*
import session.*
import settings

class SettingsOverlay(override val scene: MainScene): GameOverlay(scene) {
    override lateinit var overlay: Container

    override suspend fun initOverlay() { super.initOverlay()

        overlay = scene.sceneView.container {

            visible = false

            var qualityBox: UIComboBox<String>? = null

            solidRect(scene.views.virtualWidth, scene.views.virtualHeight, Colors["#f5fff8aa"]) {
                onDown {
                    overlay.visible = false
                    qualityBox?.close(true)
                }
            }

            val musicVolume = uiSlider(settings.musicVolume) {
                size(100, 40)
                //position((scene.views.virtualWidth / 2), (scene.views.virtualHeight / 2) - 50)
                //value = 50.0
                min = 0.0
                max = 100.0
                step = 1.0
                onChange { volume ->
                    settings.changeMusicVolume(volume)
                }
            }.apply {
                centerXOn(scene.sceneView)
                centerYOn(scene.sceneView)
                y += 50
            }

            val soundVolume = uiSlider(settings.soundVolume)  {
                size(100, 40)
                this.colorMul = Colors["#00ff01"]
                //position((scene.views.virtualWidth / 2), (scene.views.virtualHeight / 2) + 50)
                //value = 50.0
                min = 0.0
                max = 100.0
                step = 1.0
                onChange { volume ->
                    settings.changeSoundsVolume(volume)
                }.apply {
                    centerXOn(scene.sceneView)
                    centerYOn(scene.sceneView)
                    y -= 50
                }
            }

            var expanded = false
            val items = listOf("Высокая", "Низкая")
            var selectedItem = items[0]
            val itemsContainer = container { visible = false }

            val comboButton = uiButton {
                richText = RichTextData(selectedItem, font = AssetLibrary.MAIN_FONT, textSize = 24.0)
                size(200.0, 40.0)
                onDown {
                    expanded = !expanded
                    itemsContainer.visible = expanded
                }
            }

            items.forEachIndexed { index, item ->
                uiButton {
                    richText = RichTextData(item, font = AssetLibrary.MAIN_FONT, textSize = 24.0)
                    size(200.0, 40.0)
                    y = (40 * (index + 1)).toDouble()
                    onDown {
                        selectedItem = item
                        comboButton.richText = RichTextData(item, font = AssetLibrary.MAIN_FONT, textSize = 24.0)
                        expanded = false
                        itemsContainer.visible = false
                        when(item) {
                            "Низкая" -> settings.changeQuality(GameWindow.Quality.PERFORMANCE)
                            "Высокая" -> settings.changeQuality(GameWindow.Quality.QUALITY)
                        }
                    }
                }
            }

        }

    }

    override fun open() { super.open()
        print("")
    }

}
