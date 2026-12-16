package io.github.frqnny.mostructures.init;

import io.github.frqnny.mostructures.MoStructures;
import io.github.frqnny.mostructures.processor.SimpleCobblestoneProcessor;
import io.github.frqnny.mostructures.processor.SimpleStoneStructureProcessor;
import net.minecraft.core.registries.Registries;

public class ProcessorTypes {

    public static void init() {
        var processors = MoStructures.MANAGER.get().get(Registries.STRUCTURE_PROCESSOR);
        processors.register(MoStructures.id("jungle_rot_processor"), () -> SimpleStoneStructureProcessor.CODEC);
        processors.register(MoStructures.id("simple_cobblestone"), () -> SimpleCobblestoneProcessor.CODEC);
    }
}
