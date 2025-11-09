package io.github.supernovaxts.mindscape.fabric.datagen

import io.github.supernovaxts.mindscape.datagen.MindscapeActionTags
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object FabricMindscapeDatagen : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(gen: FabricDataGenerator) {
        val pack = gen.createPack()

        pack.addProvider(::MindscapeActionTags)
    }
}
