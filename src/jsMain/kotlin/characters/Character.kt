package characters

import characters.assets.*

interface Character {
    val hp: Int // здоровье
    val moneyForMurder: Int // сколько денег даёт за убийство
    val moneyForKick: Int // сколько денег за удар
    val assets: CharacterAssets
}
