package fuzs.enderzoology.common.data.tags;

import fuzs.enderzoology.common.init.ModEntityTypes;
import fuzs.enderzoology.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypeIds;

public class ModEntityTypeTagsProvider extends AbstractTagsProvider<EntityType<?>> {

    public ModEntityTypeTagsProvider(DataProviderContext context) {
        super(Registries.ENTITY_TYPE, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(EntityTypeTags.IMPACT_PROJECTILES).add(ModEntityTypes.OWL_EGG_ENTITY_TYPE);
        this.tag(ModTags.Entities.FALLEN_MOUNT_TARGETS_ENTITY_TYPE_TAG)
                .add(EntityTypeIds.HORSE, EntityTypeIds.DONKEY, EntityTypeIds.MULE);
        this.tag(ModTags.Entities.CONCUSSION_IMMUNE_ENTITY_TYPE_TAG)
                .add(EntityTypeIds.ENDERMAN, EntityTypeIds.ENDERMITE, EntityTypeIds.SHULKER)
                .add(ModEntityTypes.CONCUSSION_CREEPER_ENTITY_TYPE,
                        ModEntityTypes.ENDERMINY_ENTITY_TYPE,
                        ModEntityTypes.INFESTED_ZOMBIE_ENTITY_TYPE)
                .addOptionalTag("c:bosses");
        this.tag(EntityTypeTags.SKELETONS).add(ModEntityTypes.FALLEN_KNIGHT_ENTITY_TYPE);
        this.tag(EntityTypeTags.ZOMBIES).add(ModEntityTypes.INFESTED_ZOMBIE_ENTITY_TYPE);
        this.tag(EntityTypeTags.UNDEAD).add(ModEntityTypes.FALLEN_MOUNT_ENTITY_TYPE);
        this.tag(EntityTypeTags.IMMUNE_TO_WITHER)
                .add(ModEntityTypes.WITHER_CAT_ENTITY_TYPE, ModEntityTypes.WITHER_WITCH_ENTITY_TYPE);
        this.tag(EntityTypeTags.FALL_DAMAGE_IMMUNE)
                .add(ModEntityTypes.WITHER_CAT_ENTITY_TYPE, ModEntityTypes.OWL_ENTITY_TYPE);
        this.tag(EntityTypeTags.BURN_IN_DAYLIGHT)
                .add(ModEntityTypes.INFESTED_ZOMBIE_ENTITY_TYPE,
                        ModEntityTypes.FALLEN_MOUNT_ENTITY_TYPE,
                        ModEntityTypes.FALLEN_KNIGHT_ENTITY_TYPE);
    }
}
