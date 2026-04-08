package characters.mutant.impl

import characters.assets.*
import characters.mutant.*
import korlibs.korge.scene.*

class BlindDog(scene: Scene, assets: CharacterAssets, override val onDown: () -> Unit) : Mutant(scene, assets) {
    override var hp: Int
        get() = TODO("Not yet implemented")
        set(value) {}
    override val onDestroy: () -> Unit
        get() = TODO("Not yet implemented")
    override val moneyForMurder: Int
        get() = TODO("Not yet implemented")
    override val moneyForKick: Int
        get() = TODO("Not yet implemented")

}
