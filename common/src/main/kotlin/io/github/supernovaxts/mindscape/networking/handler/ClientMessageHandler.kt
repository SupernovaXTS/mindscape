package io.github.supernovaxts.mindscape.networking.handler

import dev.architectury.networking.NetworkManager.PacketContext
import io.github.supernovaxts.mindscape.config.MindscapeServerConfig
import io.github.supernovaxts.mindscape.networking.msg.*

fun MindscapeMessageS2C.applyOnClient(ctx: PacketContext) = ctx.queue {
    when (this) {
        is MsgSyncConfigS2C -> {
            MindscapeServerConfig.onSyncConfig(serverConfig)
        }

        // add more client-side message handlers here
    }
}
