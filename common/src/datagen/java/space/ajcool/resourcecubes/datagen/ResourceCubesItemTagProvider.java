package space.ajcool.resourcecubes.datagen;

import io.netty.util.concurrent.CompleteFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BlockItemTagAppender;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;
import space.ajcool.resourcecubes.ResourceCubesItemTags;
import space.ajcool.resourcecubes.ResourceRarity;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ResourceCubesItemTagProvider extends TagsProvider<Item>
{
    protected ResourceCubesItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        CompletableFuture<TagLookup<Item>> lookupProvider = CompletableFuture.completedFuture(tag ->
                tag.location().getNamespace().equals(Identifier.DEFAULT_NAMESPACE) ? Optional.of(TagBuilder.create()) : Optional.empty());

        super(output, Registries.ITEM, registries, lookupProvider);
    }

    @Override
    protected BlockItemTagAppender<Item> tag(TagKey<Item> tag)
    {
        return new BlockItemTagAppender<>(super.tag(tag))
        {
            @Override
            protected ResourceKey<Item> convertElement(BlockItemId element)
            {
                return element.item();
            }
        };
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider registries)
    {
        // Modded Tags
        var farmable = tag(ResourceCubesItemTags.RESOURCE_CUBES_FARMABLE);
        for (ResourceRarity resourceRarity : ResourceRarity.values()) farmable.addTag(resourceRarity.tag);

        farmable.add(
                BlockItemIds.BEE_NEST,
                BlockItemIds.BEEHIVE
        );

        tag(ResourceCubesItemTags.RESOURCE_CUBES_DROP_EXPERIENCE)
                .add(
                        BlockItemIds.SCULK
                );

        tag(ResourceRarity.VERY_COMMON.tag)
                .add(
                        BlockItemIds.CLAY, // For Morgan :)
                        BlockItemIds.NETHER_QUARTZ_ORE,
                        BlockItemIds.MELON,
                        BlockItemIds.GRAVEL,
                        BlockItemIds.BROWN_MUSHROOM_BLOCK,
                        BlockItemIds.RED_MUSHROOM_BLOCK
                )
                .addTag(ItemTags.LEAVES)
                .addTag(ItemTags.COAL_ORES);

        tag(ResourceRarity.COMMON.tag)
                .add(
                        BlockItemIds.NETHER_GOLD_ORE,
                        BlockItemIds.SCULK,
                        BlockItemIds.BRITTLE_ICE
                )
                .addTag(ItemTags.COPPER_ORES)
                .addTag(ItemTags.IRON_ORES);

        tag(ResourceRarity.UNCOMMON.tag)
                .add(
                        BlockItemIds.AMETHYST_CLUSTER
                )
                .addTag(ItemTags.REDSTONE_ORES)
                .addTag(ItemTags.EMERALD_ORES);

        tag(ResourceRarity.RARE.tag)
                .add(
                        BlockItemIds.CREAKING_HEART,
                        BlockItemIds.GOLD_ORE,
                        BlockItemIds.DEEPSLATE_GOLD_ORE
                )
                .addTag(ItemTags.LAPIS_ORES);

        tag(ResourceRarity.VERY_RARE.tag)
                .addTag(ItemTags.DIAMOND_ORES);

        // Vanilla Tags

        tag(ItemTags.SULFUR_CUBE_SWALLOWABLE)
                .addTag(ResourceCubesItemTags.RESOURCE_CUBES_FARMABLE);

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_FAST_SLIDING)
                .add(
                        BlockItemIds.BRITTLE_ICE
                );

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_BOUNCY)
                .add(
                        BlockItemIds.CREAKING_HEART,
                        BlockItemIds.BEE_NEST,
                        BlockItemIds.BEEHIVE
                );

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_FAST_FLAT)
                .add(
                        BlockItemIds.SCULK
                )
                .addTag(
                        ItemTags.LEAVES
                );

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_REGULAR)
                .add(
                        BlockItemIds.GRAVEL
                );

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_BOUNCY)
                .add(
                        BlockItemIds.AMETHYST_CLUSTER
                );

    }
}