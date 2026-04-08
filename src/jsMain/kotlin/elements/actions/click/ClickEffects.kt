package elements.actions.click

import korlibs.korge.animate.*
import korlibs.korge.tween.*
import korlibs.korge.view.Image
import kotlin.time.Duration.Companion.milliseconds

fun Image.animateScale(power: ClickPower): Animator {
    this.simpleAnimator.complete()

    val baseScale = this.scale
    val targetScale = baseScale - powerScale(power)

    simpleAnimator.sequence {
        tween(
            this@animateScale::scale[targetScale],
            time = 100.milliseconds
        )
        tween(
            this@animateScale::scale[baseScale],
            time = 100.milliseconds
        )
    }
    return simpleAnimator
}

private fun powerScale(power: ClickPower): Double {
    return when(power) {
        ClickPower.LOW -> 0.05
        ClickPower.MEDIUM -> 0.1
        ClickPower.STRONG -> 0.2
    }
}


