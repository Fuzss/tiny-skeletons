package fuzs.tinyskeletons.common.data.tags;

import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import fuzs.tinyskeletons.common.init.ModRegistry;
import fuzs.tinyskeletons.common.init.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeTagProvider extends AbstractTagsProvider<EntityType<?>> {

    public ModEntityTypeTagProvider(DataProviderContext context) {
        super(Registries.ENTITY_TYPE, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(ModTags.EntityTypes.SKELETONS)
                .add(ModRegistry.BABY_SKELETON_ENTITY_TYPE,
                        ModRegistry.BABY_WITHER_SKELETON_ENTITY_TYPE,
                        ModRegistry.BABY_STRAY_ENTITY_TYPE,
                        ModRegistry.BABY_BOGGED_ENTITY_TYPE,
                        ModRegistry.BABY_PARCHED_ENTITY_TYPE);
        this.tag(EntityTypeTags.IMMUNE_TO_FREEZING).add(ModRegistry.BABY_STRAY_ENTITY_TYPE);
        this.tag(EntityTypeTags.SKELETONS).addTag(ModTags.EntityTypes.SKELETONS);
        this.tag(EntityTypeTags.BURN_IN_DAYLIGHT)
                .add(ModRegistry.BABY_SKELETON_ENTITY_TYPE,
                        ModRegistry.BABY_STRAY_ENTITY_TYPE,
                        ModRegistry.BABY_BOGGED_ENTITY_TYPE);
        this.tag(EntityTypeTags.NO_ANGER_FROM_WIND_CHARGE)
                .add(ModRegistry.BABY_SKELETON_ENTITY_TYPE,
                        ModRegistry.BABY_STRAY_ENTITY_TYPE,
                        ModRegistry.BABY_BOGGED_ENTITY_TYPE);
        this.tag(EntityTypeTags.IMPACT_PROJECTILES).add(ModRegistry.THROWN_ITEM_ENTITY_TYPE);
    }
}
