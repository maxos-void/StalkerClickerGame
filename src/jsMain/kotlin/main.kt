
import characters.assets.*
import korlibs.korge.*
import korlibs.korge.scene.*
import korlibs.image.color.*
import korlibs.math.geom.*
import korlibs.math.interpolation.*
import korlibs.render.*
import korlibs.time.*
import kotlinx.browser.*
import kotlinx.coroutines.*
import scenes.*
import session.*
import yandex.sdk.common.*
import kotlin.time.*


val gameSession = GameSession()
lateinit var settings: Settings
    private set

suspend fun main() {
    Korge(
        virtualHeight = 800,
        virtualWidth = 450,
        backgroundColor = Colors["#000000"],
        scaleMode = ScaleMode.COVER,
        displayMode = KorgeDisplayMode.CENTER,
    ) {
        val sceneContainer = sceneContainer()
        settings = Settings(views)

        injector.mapSingleton {
            MainScene()
        }

        gameWindow.quality = settings.quality

        sceneContainer.changeTo {
            LoadingScene()
        }

        AssetLibrary.loadAll()

        val timeSpent: Duration = measureTime {
            launch {
                ySDKInit()
            }.apply { join() }

            sceneContainer.changeTo<MainScene>(
                transition = AlphaTransition.withEasing(Easing.SMOOTH),
                time = 2.seconds,
            )

            ysdk?.features?.LoadingAPI?.ready()

        }

        println(timeSpent)

       //// даём яндексу знать, что игра полностью инициализирована
       //launch {
       //    ysdk?.features?.LoadingAPI?.ready()
       //    ysdk?.features?.GameplayAPI?.start()
       //}

    }
}

private suspend fun ySDKInit() {

    val signal = CompletableDeferred<Unit>()

    YaGames.init().then(
        try {
            { sdk: dynamic ->
                ysdk = sdk
                println("sdk инициализировано")
                ysdk?.getPlayer().then { p: dynamic ->
                    ygNakedPlayer = p
                    gameSession.initActivePlayer()
                    println("player инициализирован")
                    signal.complete(Unit)
                }
            }
        } catch (e: Exception) {
            println(e)
            signal.complete(Unit)
        }
    )

    return signal.await()
}





