package io.github.frqnny.mostructures.mixin;

import io.github.frqnny.mostructures.init.Structures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LakeFeature.class)
public class LakeFeatureMixin {
    @Inject(at = @At("HEAD"), method = "place", cancellable = true)
    private void mostructures_lakeFix(WorldGenLevel level, ChunkGenerator generator, RandomSource random,
                                      BlockPos origin, CallbackInfoReturnable<Boolean> info) {
        var chunk = level.getChunk(origin);
        var registry = level.registryAccess().lookupOrThrow(Registries.STRUCTURE);
        var manager = level.getLevel().structureManager();
        for (var entry : registry.getOrThrow(Structures.NO_LAKES)) {
            var start = manager.getStartForStructure(entry.value(), chunk);
            if (start != null && start.isValid()) {
                info.setReturnValue(false);
                return;
            }
        }
    }
}
