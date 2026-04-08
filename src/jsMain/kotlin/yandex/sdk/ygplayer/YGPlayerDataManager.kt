package yandex.sdk.ygplayer

import yandex.sdk.common.*
import yandex.sdk.ygplayer.js.bridge.*

fun saveScore(score: Int) {
    val player = ygNakedPlayer ?: return
    val stats = js("{}")
    stats["score"] = score
    saveStatsJS(player, stats)
}

fun setMark() {
    val player = ygNakedPlayer ?: return
    val data = js("{}")
    data["isFirst"] = 1
    saveDataJS(player, data) // Используем DATA вместо STATS
}

fun getMark(onLoaded: (Boolean) -> Unit) {
    val player = ygNakedPlayer ?: return
    getDataJS(player).then({ data: dynamic ->
        // Если в DATA нет ключа isFirst, значит игрок новый
        val isFirst = data["isFirst"] == null
        onLoaded(isFirst)
    })
}

fun saveCurrentEnemy(enemyId: String) {
    val player = ygNakedPlayer ?: return
    val data = js("{}")
    data["currentEnemy"] = enemyId
    saveDataJS(player, data)
}

fun getScore(onLoaded: (Int) -> Unit) {
    val player = ygNakedPlayer ?: return
    getStatsJS(player).then({ stats: dynamic ->
        val score = (stats["score"] as? Int) ?: 0
        onLoaded(score)
    }).catch({ e ->
        println("Ошибка загрузки счета: $e")
        onLoaded(0)
    })
}

fun loadProgress(onLoaded: (score: Int, currentEnemy: String) -> Unit) {
    val player = ygNakedPlayer ?: return

    getStatsJS(player).then({ stats: dynamic ->
        getDataJS(player).then({ data: dynamic ->
            val score = (stats["score"] as? Int) ?: 0
            val enemy = (data["currentEnemy"] as? String) ?: "none"
            onLoaded(score, enemy)
        })
    })
}
