package scenes

import characters.*
import characters.assets.*
import characters.human.impl.bandit.*
import elements.actions.score.*
import elements.files.*
import gameSession
import korlibs.audio.format.*
import korlibs.audio.sound.*
import korlibs.image.color.*
import korlibs.image.format.*
import korlibs.image.text.*
import korlibs.io.async.*
import korlibs.io.async.launch
import korlibs.io.file.std.resourcesVfs
import korlibs.korge.animate.*
import korlibs.korge.input.*
import korlibs.korge.scene.Scene
import korlibs.korge.tween.*
import korlibs.korge.ui.*
import korlibs.korge.view.*
import korlibs.korge.view.align.*
import korlibs.math.geom.*
import korlibs.math.interpolation.*
import korlibs.time.*
import korlibs.time.measureTime
import kotlinx.coroutines.*
import scenes.overlays.*
import session.AudioManager.musicGroup
import session.AudioManager.soundGroup
import yandex.sdk.ygplayer.*
import kotlin.time.*

class MainScene : Scene() {

    private lateinit var elements: MainSceneFiles

    private lateinit var menuOverlay: MenuOverlay
    lateinit var settingsOverlay: SettingsOverlay
        private set

    private lateinit var character: CharacterBase

    private lateinit var score: ScoreContainer

    override suspend fun SContainer.sceneInit() {
        //visible = false
        //menuOverlay = MenuOverlay(this@MainScene)
        menuOverlay = MenuOverlay(this@MainScene).apply {
            initOverlay()
            open()
        }
        settingsOverlay = SettingsOverlay(this@MainScene).apply {
            initOverlay()
        }

        println("ИНИЦИАЛИЗАЦИЯ MAIN SCENE")

        score = ScoreContainer(this@MainScene)

        val t = launch {
            val background = image(resourcesVfs["back1.png"].readBitmap()) {
                this.visible = false
                anchor(.5, .5)
                position(views.virtualWidth / 2, views.virtualHeight / 2)
                smoothing = false
                alpha = 0.0
            }
            delay(0.5.seconds)
            val menuIcon = uiContainer(Size(60, 60)) {
                this.visible = false

                var imgScale: Double? = null

                val img = image(resourcesVfs["images/int_param_out.png"].readBitmap()) {
                    size = Size(60, 60)
                    anchor(.5, .5)
                    position(30, 30)
                    smoothing = true
                    alpha = 0.7
                    imgScale = scale
                }

                this.onDown {
                    menu()
                }

                this.onOver {
                    simpleAnimator.tween(img::alpha[1.0], time = 0.1.seconds)
                    simpleAnimator.tween(img::scale[(imgScale ?: return@onOver) + 0.02], time = 0.05.seconds)
                }
                this.onOut {
                    simpleAnimator.tween(img::alpha[0.7], time = 0.1.seconds)
                    simpleAnimator.tween(img::scale[imgScale ?: return@onOut], time = 0.05.seconds)
                }

                this.alignTopToTopOf(sceneView, 15.0)
                this.alignRightToRightOf(sceneView, 15.0)
                alpha = 0.0
            }
            delay(0.5.seconds)
            val scoreContainer = with(this@MainScene.score) {
                getScoreContainer()
            }//.apply { alpha = 0.0 }
            delay(0.5.seconds)
            val bgMusic = resourcesVfs["sounds/music/music_bg_1.wav"].readMusic()

            elements = MainSceneFiles(
                background = background,
                menuIcon = menuIcon,
                scoreContainer = scoreContainer,
                bgMusic = bgMusic
            )
        }

        t.join()
    }

    override suspend fun SContainer.sceneMain() {

        //menuOverlay.visible = true
        println("Индекс фона: ${elements.background.index}")

        score.update()

    }

    fun startGame() {

        this.launch {
            menuOverlay.overlay.tween(menuOverlay.overlay::alpha[0.0], time = 1.seconds)
            visibleElements()
            elements.let {
                this.launch {
                    it.background.tween(it.background::alpha[1.0], time = 1.seconds)
                    delay(1.seconds)
                    it.scoreContainer.tween(it.scoreContainer::alpha[1.0], time = 1.seconds)
                    delay(1.seconds)
                    it.menuIcon.tween(it.menuIcon::alpha[1.0], time = 1.seconds)
                    delay(1.seconds)
                }
            }
        }
        //this.sceneContainer.alpha = 1.0

        this.launchImmediately { playMusic(elements.bgMusic) }

        gameSession.startGamePlay()

        character = BanditNovice(
            this@MainScene,
            AssetLibrary.BANDIT,
            {},
            {
                score.update()
                saveScore(gameSession.player.score)
                //showRewardedAd(
                //    {}, { println("Реклама закрыта")}, {}, this@MainScene
                //)
            }
        )
        menuOverlay.overlay.visible = false
    }

    private suspend fun playMusic(m: Sound) {
        musicGroup.play(m, infinitePlaybackTimes)
    }

    private suspend fun playSound(s: Sound) {
        soundGroup.play(s)
    }

    private fun menu() {
        menuOverlay.open()
        //menuOverlay.overlay.addTo(this.sceneView)
        this.launchImmediately {
            menuOverlay.overlay.alpha = 0.0
            menuOverlay.overlay.visible = true
            menuOverlay.overlay.tween(
                menuOverlay.overlay::alpha[1.0],
                time = 0.5.seconds,
                easing = Easing.SMOOTH
            )
            gameSession.stopGamePlay()
        }
    }

    private fun visibleElements() {
        this@MainScene.elements.let {
            it.background.visible = true
            it.menuIcon.visible = true
            it.scoreContainer.visible = true
        }
    }

    override suspend fun sceneAfterInit() {
        //this.sceneView.visible = true
    }

}
