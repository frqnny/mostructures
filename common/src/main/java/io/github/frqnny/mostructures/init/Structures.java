package io.github.frqnny.mostructures.init;

import dev.architectury.registry.registries.RegistrySupplier;
import io.github.frqnny.mostructures.MoStructures;
import io.github.frqnny.mostructures.structure.ModStructure;
import io.github.frqnny.mostructures.structure.ModStructurePlacement;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

public class Structures {
    public static final TagKey<Structure> NO_LAKES = TagKey.create(Registries.STRUCTURE, MoStructures.id("no_lakes"));

    public static RegistrySupplier<StructureType<ModStructure>> GENERIC;

    public static void init() {
        var structureTypes = MoStructures.MANAGER.get().get(Registries.STRUCTURE_TYPE);
        StructureType<ModStructure> generic = () -> ModStructure.CODEC;
        GENERIC = structureTypes.register(MoStructures.id("generic"), () -> generic);

        var structurePlacements = MoStructures.MANAGER.get().get(Registries.STRUCTURE_PLACEMENT);
        structurePlacements.register(MoStructures.id("type"), () -> ModStructurePlacement.CODEC);
    }
}
