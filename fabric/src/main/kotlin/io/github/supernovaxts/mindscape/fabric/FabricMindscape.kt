package io.github.supernovaxts.mindscape.fabric

import io.github.supernovaxts.mindscape.Mindscape
import net.fabricmc.api.ModInitializer

object FabricMindscape : ModInitializer {
    override fun onInitialize() {
        Mindscape.init()
    }
}
