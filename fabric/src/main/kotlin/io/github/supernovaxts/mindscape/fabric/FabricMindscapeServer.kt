package io.github.supernovaxts.mindscape.fabric

import io.github.supernovaxts.mindscape.Mindscape
import net.fabricmc.api.DedicatedServerModInitializer

object FabricMindscapeServer : DedicatedServerModInitializer {
    override fun onInitializeServer() {
        Mindscape.initServer()
    }
}
