import korlibs.korge.gradle.*
import org.jetbrains.kotlin.gradle.targets.js.webpack.*

plugins {
	alias(libs.plugins.korge)
}

korge {
	id = "com.sample.demo"
    webBindPort = 9090
    webBindAddress = "localhost"

// To enable all targets at once

	//targetAll()

// To enable targets based on properties/environment variables
	//targetDefault()

// To selectively enable targets
	
    //targetJvm()
	targetJs()
    //targetWasm()
	//targetDesktop()
	//targetIos()
	//targetAndroid()

	serializationJson()
}

kotlin {
    js(IR) {
        browser {
            runTask {
                devServer = KotlinWebpackConfig.DevServer(
                    port = 9090
                )
            }
        }
        binaries.executable()
    }
    sourceSets {
        val commonMain by getting {

        }
        val jsMain by getting {
            dependencies {
                //implementation("com.soywiz.korge:korge-video:0.0.4")
                //implementation("com.soywiz.korge:korge-video:0.0.4")
                implementation(npm("@types/ysdk", "latest"))
            }
        }
    }
}


dependencies {
    add("commonMainApi", project(":deps"))
    //add("commonMainApi", "org.korlibs.korge2:korge-core:6.0.0")
    //add("commonMainApi", project(":korge-dragonbones"))
}

