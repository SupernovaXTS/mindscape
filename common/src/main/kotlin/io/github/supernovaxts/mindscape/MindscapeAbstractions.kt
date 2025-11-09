@file:JvmName("MindscapeAbstractions")

package io.github.supernovaxts.mindscape

import dev.architectury.injectables.annotations.ExpectPlatform
import io.github.supernovaxts.mindscape.registry.MindscapeRegistrar

fun initRegistries(vararg registries: MindscapeRegistrar<*>) {
    for (registry in registries) {
        initRegistry(registry)
    }
}

@ExpectPlatform
fun <T : Any> initRegistry(registrar: MindscapeRegistrar<T>) {
    throw AssertionError()
}
