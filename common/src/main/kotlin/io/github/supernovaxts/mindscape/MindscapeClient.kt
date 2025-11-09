package io.github.supernovaxts.mindscape

import io.github.supernovaxts.mindscape.config.MindscapeClientConfig
import me.shedaniel.autoconfig.AutoConfig
import net.minecraft.client.gui.screens.Screen

object MindscapeClient {
    fun init() {
        MindscapeClientConfig.init()
    }

    fun getConfigScreen(parent: Screen): Screen {
        return AutoConfig.getConfigScreen(MindscapeClientConfig.GlobalConfig::class.java, parent).get()
    }
}
