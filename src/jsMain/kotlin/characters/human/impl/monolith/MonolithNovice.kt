package characters.human.impl.monolith

import characters.assets.*
import characters.human.*
import korlibs.korge.scene.*

class MonolithNovice(
    scene: Scene,
    assets: CharacterAssets,
    override val onDestroy: () -> Unit,
    override val onDown: () -> Unit
) : Human(scene, assets) {

    override var hp: Int = 100

    override val moneyForMurder: Int = 10

    override val moneyForKick: Int = 1

}
