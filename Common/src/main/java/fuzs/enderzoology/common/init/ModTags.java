package fuzs.enderzoology.common.init;

import fuzs.enderzoology.common.EnderZoology;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.Biome;

public class ModTags {

    public static class Entities {
        public static final TagKey<EntityType<?>> CONCUSSION_IMMUNE_ENTITY_TYPE_TAG = register("concussion_immune");
        public static final TagKey<EntityType<?>> FALLEN_MOUNT_TARGETS_ENTITY_TYPE_TAG = register("fallen_mount_targets");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, EnderZoology.id(name));
        }
    }

    public static class Biomes {
        public static final TagKey<Biome> IS_OVERWORLD = TagKey.create(Registries.BIOME,
                Identifier.fromNamespaceAndPath("c", "is_overworld"));
    }
}
