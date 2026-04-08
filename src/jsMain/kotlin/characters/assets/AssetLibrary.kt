package characters.assets

import korlibs.audio.sound.*
import korlibs.image.font.*
import korlibs.image.format.*
import korlibs.io.file.std.*

object AssetLibrary {
    // Lateinit, потому что мы не можем инициализировать их до запуска движка
    lateinit var BANDIT: CharacterAssets
        private set
    //lateinit var MUTANT_DOG: CharacterAssets
    lateinit var MAIN_FONT: TtfFont
        private set

    suspend fun loadAll() {
        MAIN_FONT = resourcesVfs["fonts/russianpunk.ttf"].readTtfFont()
        BANDIT = CharacterAssets(
            skin = resourcesVfs["images/characters/humans/bandits/bandit1.png"].readBitmap(),
            painSound = resourcesVfs["sounds/bandit.wav"].readSound(),
            deathSound = resourcesVfs["sounds/bandit.wav"].readSound()
        )

        //MUTANT_DOG = CharacterAssets(
        //    skin = resourcesVfs["chars/dog.png"].readBitmap(),
        //    painSound = resourcesVfs["sounds/dog_bark.mp3"].readSound(),
        //    deathSound = resourcesVfs["sounds/dog_die.mp3"].readSound()
        //)
    }
}
