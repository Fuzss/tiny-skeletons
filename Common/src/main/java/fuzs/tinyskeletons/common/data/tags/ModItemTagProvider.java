package fuzs.tinyskeletons.common.data.tags;

import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import fuzs.tinyskeletons.common.init.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

public class ModItemTagProvider extends AbstractTagsProvider<Item> {

    public ModItemTagProvider(DataProviderContext context) {
        super(Registries.ITEM, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(ModTags.Items.BABY_SKELETON_PRIMARY_WEAPONS).addOptionalTag("c:tools/bow");
        this.tag(ModTags.Items.BABY_SKELETON_SECONDARY_WEAPONS).addTag(ItemTags.SWORDS);
        this.tag(ModTags.Items.BABY_BOGGED_THROWABLES)
                .add(BlockItemIds.BROWN_MUSHROOM.item(), BlockItemIds.RED_MUSHROOM.item());
        this.tag(ModTags.Items.BABY_PARCHED_THROWABLES).add(BlockItemIds.SAND.item());
        this.tag(ModTags.Items.BABY_STRAY_THROWABLES).add(ItemIds.SNOWBALL);
        this.tag(ItemTags.KNOCKS_BACK_PLAYERS_EVEN_WITH_ZERO_DAMAGE)
                .addTag(ModTags.Items.BABY_BOGGED_THROWABLES,
                        ModTags.Items.BABY_PARCHED_THROWABLES,
                        ModTags.Items.BABY_STRAY_THROWABLES);
    }
}
