package io.github.supernovaxts.mindscape.fabric

import com.terraformersmc.modmenu.api.ConfigScreenFactory
import com.terraformersmc.modmenu.api.ModMenuApi
import io.github.supernovaxts.mindscape.MindscapeClient

object FabricMindscapeModMenu : ModMenuApi {
    override fun getModConfigScreenFactory() = ConfigScreenFactory(MindscapeClient::getConfigScreen)
}
