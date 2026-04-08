package session.player

import yandex.sdk.*
import yandex.sdk.ygplayer.*

class PlayerActive() {

    var score: Int = 0
        private set
    var money: Int = 0
        private set

    fun loadData(data: PlayerData) {
        data.let {
            score = it.score
        }
    }

    fun getActualData(): PlayerData {
        return PlayerData(score)
    }

    fun addPoints(points: Int) {
        score += points
        money += points
    }

    fun clearPoints() {
        score = 0
    }

    fun testAddPoints(points: Int) {
        score += points
    }

    fun initPoints(points: Int) {
        score = points
    }

}
