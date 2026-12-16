package fuzs.tinyskeletons.common.init;

import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import fuzs.tinyskeletons.common.TinySkeletons;
import fuzs.tinyskeletons.common.world.entity.monster.skeleton.*;
import fuzs.tinyskeletons.common.world.entity.projectile.throwableitemprojectile.HurtingItemProjectile;
import net.minecraft.core.Holder;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(TinySkeletons.MOD_ID);
    public static final Holder.Reference<EntityType<BabySkeleton>> BABY_SKELETON_ENTITY_TYPE = REGISTRIES.registerEntityType(
            "baby_skeleton",
            () -> EntityType.Builder.of(BabySkeleton::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .eyeHeight(1.74F)
                    .ridingOffset(-0.7F)
                    .clientTrackingRange(8)
                    .notInPeaceful());
    public static final Holder.Reference<EntityType<BabyWitherSkeleton>> BABY_WITHER_SKELETON_ENTITY_TYPE = REGISTRIES.registerEntityType(
            "baby_wither_skeleton",
            () -> EntityType.Builder.of(BabyWitherSkeleton::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(0.7F, 2.4F)
                    .eyeHeight(2.1F)
                    .ridingOffset(-0.875F)
                    .clientTrackingRange(8)
                    .notInPeaceful());
    public static final Holder.Reference<EntityType<BabyStray>> BABY_STRAY_ENTITY_TYPE = REGISTRIES.registerEntityType(
            "baby_stray",
            () -> EntityType.Builder.of(BabyStray::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .eyeHeight(1.74F)
                    .ridingOffset(-0.7F)
                    .immuneTo(BlockTags.STRAY_IMMUNE_TO)
                    .clientTrackingRange(8)
                    .notInPeaceful());
    public static final Holder.Reference<EntityType<BabyBogged>> BABY_BOGGED_ENTITY_TYPE = REGISTRIES.registerEntityType(
            "baby_bogged",
            () -> EntityType.Builder.of(BabyBogged::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .eyeHeight(1.74F)
                    .ridingOffset(-0.7F)
                    .clientTrackingRange(8)
                    .notInPeaceful());
    public static final Holder.Reference<EntityType<BabyParched>> BABY_PARCHED_ENTITY_TYPE = REGISTRIES.registerEntityType(
            "baby_parched",
            () -> EntityType.Builder.of(BabyParched::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .eyeHeight(1.74F)
                    .ridingOffset(-0.7F)
                    .clientTrackingRange(8)
                    .notInPeaceful());
    public static final Holder.Reference<EntityType<HurtingItemProjectile>> THROWN_ITEM_ENTITY_TYPE = REGISTRIES.registerEntityType(
            "thrown_item",
            () -> EntityType.Builder.<HurtingItemProjectile>of(HurtingItemProjectile::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10));

    public static void bootstrap() {
        // NO-OP
    }
}
