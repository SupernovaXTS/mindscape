package io.github.supernovaxts.mindscape

import net.minecraft.resources.ResourceLocation
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import io.github.supernovaxts.mindscape.config.MindscapeServerConfig
import io.github.supernovaxts.mindscape.networking.MindscapeNetworking
import io.github.supernovaxts.mindscape.registry.MindscapeActions

object Mindscape {
    const val MODID = "mindscape"

    @JvmField
    val LOGGER: Logger = LogManager.getLogger(MODID)

    @JvmStatic
    fun id(path: String) = ResourceLocation(MODID, path)

    fun init() {
        MindscapeServerConfig.init()
        initRegistries(
            MindscapeActions,
        )
        MindscapeNetworking.init()
    }

    fun initServer() {
        MindscapeServerConfig.initServer()
    }
}
