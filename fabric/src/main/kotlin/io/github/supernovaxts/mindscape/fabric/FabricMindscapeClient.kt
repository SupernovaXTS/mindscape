package io.github.supernovaxts.mindscape.fabric

import io.github.supernovaxts.mindscape.MindscapeClient
import net.fabricmc.api.ClientModInitializer

object FabricMindscapeClient : ClientModInitializer {
    override fun onInitializeClient() {
        MindscapeClient.init()
    }
}
