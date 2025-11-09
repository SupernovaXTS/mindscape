package io.github.supernovaxts.mindscape.forge

import io.github.supernovaxts.mindscape.Mindscape
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent

object ForgeMindscapeServer {
    @Suppress("UNUSED_PARAMETER")
    fun init(event: FMLDedicatedServerSetupEvent) {
        Mindscape.initServer()
    }
}
