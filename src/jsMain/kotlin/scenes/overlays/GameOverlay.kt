package scenes.overlays

import korlibs.io.async.*
import korlibs.korge.scene.*
import korlibs.korge.view.*
import scenes.*

abstract class GameOverlay(
    protected open val scene: Scene
) {
    private var isInitialized: Boolean = false

    abstract var overlay: Container
        protected set

    public open suspend fun initOverlay() {
        if (isInitialized) return
        isInitialized = true
    }

    open fun open() {
        overlay.bringToTop()
        overlay.visible = true
    }
}
