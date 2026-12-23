package ru.smerk3r.mintmod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.BlockSoundGroup;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class MintMod implements ModInitializer {
    public static final String MOD_ID = "mintmod";

    public static final Block MINT_BLOCK = Registry.register(
        Registries.BLOCK, id("mint_block"),
        new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.GREEN)
            .strength(0.8f)
            .sounds(BlockSoundGroup.GRASS)
            .nonOpaque())
    );

    public static final Item MINT_BLOCK_ITEM = Registry.register(
        Registries.ITEM, id("mint_block"),
        new BlockItem(MINT_BLOCK, new Item.Settings())
    );

    public static final Item MINT = Registry.register(
        Registries.ITEM, id("mint"),
        new Item(new Item.Settings())
    );

    public static final Item MOJITO = Registry.register(
        Registries.ITEM, id("mojito"),
        new MojitoItem(new Item.Settings().maxCount(16))
    );

    private static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        MintModItems.register();
    }
}