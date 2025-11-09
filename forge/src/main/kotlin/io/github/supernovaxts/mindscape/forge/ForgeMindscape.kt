package io.github.supernovaxts.mindscape.forge

import dev.architectury.platform.forge.EventBuses
import io.github.supernovaxts.mindscape.Mindscape
import io.github.supernovaxts.mindscape.forge.datagen.ForgeMindscapeDatagen
import net.minecraftforge.fml.common.Mod
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(Mindscape.MODID)
class ForgeMindscape {
    init {
        MOD_BUS.apply {
            EventBuses.registerModEventBus(Mindscape.MODID, this)
            addListener(ForgeMindscapeClient::init)
            addListener(ForgeMindscapeDatagen::init)
            addListener(ForgeMindscapeServer::init)
        }
        Mindscape.init()
    }
}
