package io.github.supernovaxts.mindscape.mixin;

import io.github.supernovaxts.mindscape.Mindscape;
import org.spongepowered.asm.mixin.Mixin;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

// scuffed workaround for https://github.com/architectury/architectury-loom/issues/189
@Mixin({
    net.minecraft.data.Main.class,
    net.minecraft.server.Main.class,
})
public abstract class MixinDatagenMain {
    @WrapMethod(method = "main", remap = false)
    private static void mindscape$systemExitAfterDatagenFinishes(String[] strings, Operation<Void> original) {
        try {
            original.call((Object) strings);
        } catch (Throwable throwable) {
            Mindscape.LOGGER.error("Datagen failed!", throwable);
            System.exit(1);
        }
        Mindscape.LOGGER.info("Datagen succeeded, terminating.");
        System.exit(0);
    }
}
