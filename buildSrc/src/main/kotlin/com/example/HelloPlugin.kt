package com.example

import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * @author wenfan.hu
 */
class HelloPlugin : Plugin<Project> {

    override fun apply(target: Project) {
        target.tasks.register("hello") {
            println("Hello from buildSrc Kotlin Plugin!")
        }
    }

}