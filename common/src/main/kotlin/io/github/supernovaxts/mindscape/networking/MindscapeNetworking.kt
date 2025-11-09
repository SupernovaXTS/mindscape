package io.github.supernovaxts.mindscape.networking

import dev.architectury.networking.NetworkChannel
import io.github.supernovaxts.mindscape.Mindscape
import io.github.supernovaxts.mindscape.networking.msg.MindscapeMessageCompanion

object MindscapeNetworking {
    val CHANNEL: NetworkChannel = NetworkChannel.create(Mindscape.id("networking_channel"))

    fun init() {
        for (subclass in MindscapeMessageCompanion::class.sealedSubclasses) {
            subclass.objectInstance?.register(CHANNEL)
        }
    }
}
