package ru.smerk3r.mintmod;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;

public final class MintModItems {
    private MintModItems() {}

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(MintMod.MINT);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.add(MintMod.MINT_BLOCK_ITEM);
            entries.add(MintMod.MOJITO);
        });
    }
}