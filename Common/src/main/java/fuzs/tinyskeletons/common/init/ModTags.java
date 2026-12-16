package fuzs.tinyskeletons.common.init;

import fuzs.tinyskeletons.common.TinySkeletons;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> BABY_SKELETON_PRIMARY_WEAPONS = register("baby_skeleton_primary_weapons");
        public static final TagKey<Item> BABY_SKELETON_SECONDARY_WEAPONS = register(
                "baby_skeleton_secondary_weapons");
        public static final TagKey<Item> BABY_BOGGED_THROWABLES = register("baby_bogged_throwables");
        public static final TagKey<Item> BABY_PARCHED_THROWABLES = register("baby_parched_throwables");
        public static final TagKey<Item> BABY_STRAY_THROWABLES = register("baby_stray_throwables");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, TinySkeletons.id(name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> SKELETONS = register("baby_skeletons");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, TinySkeletons.id(name));
        }
    }
}
