@file:JvmName("MindscapeAbstractionsImpl")

package io.github.supernovaxts.mindscape.fabric

import io.github.supernovaxts.mindscape.registry.MindscapeRegistrar
import net.minecraft.core.Registry

fun <T : Any> initRegistry(registrar: MindscapeRegistrar<T>) {
    val registry = registrar.registry
    registrar.init { id, value -> Registry.register(registry, id, value) }
}
