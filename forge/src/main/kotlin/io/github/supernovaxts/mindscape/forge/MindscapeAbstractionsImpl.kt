@file:JvmName("MindscapeAbstractionsImpl")

package io.github.supernovaxts.mindscape.forge

import io.github.supernovaxts.mindscape.registry.MindscapeRegistrar
import net.minecraftforge.registries.RegisterEvent
import thedarkcolour.kotlinforforge.forge.MOD_BUS

fun <T : Any> initRegistry(registrar: MindscapeRegistrar<T>) {
    MOD_BUS.addListener { event: RegisterEvent ->
        event.register(registrar.registryKey) { helper ->
            registrar.init(helper::register)
        }
    }
}
