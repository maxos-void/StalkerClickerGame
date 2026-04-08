package characters

import characters.assets.*
import elements.actions.click.*
import gameSession
import korlibs.audio.sound.*
import korlibs.image.color.*
import korlibs.io.async.*
import korlibs.korge.input.*
import korlibs.korge.scene.*
import korlibs.korge.view.*
import korlibs.korge.view.filter.*
import kotlinx.coroutines.*
import session.AudioManager.soundGroup
import kotlin.time.Duration.Companion.milliseconds

abstract class CharacterBase(
    protected val scene: Scene,
    final override val assets: CharacterAssets
): Character {

    companion object {
        private val RND = (1..100)
    }

    abstract override var hp: Int
        protected set

    abstract val onDestroy: (() -> Unit)
    abstract val onDown: (() -> Unit)

    val sprite = scene.sceneView.image(assets.skin) {
        println("СЦЕНА: ${scene.sceneContainer.size}")
        anchor(.5, 1.0)
        position(scene.views.virtualWidth / 2.0, scene.views.virtualHeight - 20.0)
        scale = 0.6
        smoothing = false
        onDown {
            val pain = kick(1)
            anim(this, pain)
            run(onDown)
        }
        println("БАНДИТ: ${this.scaledSize}")
    }

    fun anim(sprite: Image, pain: Boolean = false) {
        sprite.animateScale(if (pain) ClickPower.MEDIUM else ClickPower.LOW)
        sprite.stage?.launchImmediately {
            if (sprite.filter != null) return@launchImmediately
            sprite.filter = DropshadowFilter(
                dropX = 0.5,
                dropY = 0.5,
                shadowColor = Colors["#ff1000"], // "#aaff00"
                blurRadius = 3.5
            )
            delay(100.milliseconds)
            sprite.filter = null
        }

    }


    fun kick(damage: Int): Boolean {
        takeDamage(damage)
        gameSession.player.addPoints(moneyForKick)
        return isPain()
    }

    open fun death() {
        gameSession.player.addPoints(moneyForMurder)
        onDestroy
        playSound(assets.deathSound)
        sprite.removeFromParent()
    }

    open fun pain() {
        playSound(assets.painSound)
    }

    private fun takeDamage(damage: Int) {
        val result = hp - damage
        if (result <= 0) {
            hp = 0
            death()
        } else {
            hp = result
        }
    }

    private fun isPain(): Boolean {
        if (RND.random() <= 5) {
            pain()
            return true
        }
        return false
    }

    private fun playSound(s: Sound) {
        scene.launchImmediately {
            soundGroup.play(s)
        }
    }

    private fun sceneRun(u: suspend () -> Unit) {
        scene.launchImmediately {
            u.invoke()
        }
    }

}
