import korlibs.time.*
import korlibs.korge.input.*
import korlibs.korge.tests.*
import korlibs.korge.tween.*
import korlibs.korge.view.*
import korlibs.image.color.*
import korlibs.io.async.*
import korlibs.math.geom.*
import kotlin.test.*

class MyTest : ViewsForTesting() {
    @Test
    fun test() = suspendTest {
        val volume1 = 100.0
        val volumeConv = 1.0
        val newVolume = 50.0
        val newVolumeConv = newVolume / 100

        assertEquals(0.5, newVolumeConv)
        assertEquals(true, newVolumeConv == 0.5)
    }
}
