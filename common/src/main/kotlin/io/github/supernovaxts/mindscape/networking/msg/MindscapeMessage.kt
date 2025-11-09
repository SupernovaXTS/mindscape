package io.github.supernovaxts.mindscape.networking.msg

import dev.architectury.networking.NetworkChannel
import dev.architectury.networking.NetworkManager.PacketContext
import io.github.supernovaxts.mindscape.Mindscape
import io.github.supernovaxts.mindscape.networking.MindscapeNetworking
import io.github.supernovaxts.mindscape.networking.handler.applyOnClient
import io.github.supernovaxts.mindscape.networking.handler.applyOnServer
import net.fabricmc.api.EnvType
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.server.level.ServerPlayer
import java.util.function.Supplier

sealed interface MindscapeMessage

sealed interface MindscapeMessageC2S : MindscapeMessage {
    fun sendToServer() {
        MindscapeNetworking.CHANNEL.sendToServer(this)
    }
}

sealed interface MindscapeMessageS2C : MindscapeMessage {
    fun sendToPlayer(player: ServerPlayer) {
        MindscapeNetworking.CHANNEL.sendToPlayer(player, this)
    }

    fun sendToPlayers(players: Iterable<ServerPlayer>) {
        MindscapeNetworking.CHANNEL.sendToPlayers(players, this)
    }
}

sealed interface MindscapeMessageCompanion<T : MindscapeMessage> {
    val type: Class<T>

    fun decode(buf: FriendlyByteBuf): T

    fun T.encode(buf: FriendlyByteBuf)

    fun apply(msg: T, supplier: Supplier<PacketContext>) {
        val ctx = supplier.get()
        when (ctx.env) {
            EnvType.SERVER, null -> {
                Mindscape.LOGGER.debug("Server received packet from {}: {}", ctx.player.name.string, this)
                when (msg) {
                    is MindscapeMessageC2S -> msg.applyOnServer(ctx)
                    else -> Mindscape.LOGGER.warn("Message not handled on server: {}", msg::class)
                }
            }
            EnvType.CLIENT -> {
                Mindscape.LOGGER.debug("Client received packet: {}", this)
                when (msg) {
                    is MindscapeMessageS2C -> msg.applyOnClient(ctx)
                    else -> Mindscape.LOGGER.warn("Message not handled on client: {}", msg::class)
                }
            }
        }
    }

    fun register(channel: NetworkChannel) {
        channel.register(type, { msg, buf -> msg.encode(buf) }, ::decode, ::apply)
    }
}
