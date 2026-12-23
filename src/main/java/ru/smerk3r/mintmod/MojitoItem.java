package ru.smerk3r.mintmod;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public final class MojitoItem extends Item {
    public MojitoItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        ItemStack result = super.finishUsing(stack, world, user);
        if (!world.isClient) {
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 20 * 30, 0));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 20 * 30, 0));
            world.playSound(null, user.getBlockPos(), SoundEvents.ENTITY_PLAYER_BURP,
                SoundCategory.PLAYERS, 0.6f, 1.2f);
        }
        if (stack.isEmpty()) return new ItemStack(Items.GLASS_BOTTLE);
        if (user.getAbilities().creativeMode) return stack;
        return result;
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 32;
    }

    @Override
    public net.minecraft.util.UseAction getUseAction(ItemStack stack) {
        return net.minecraft.util.UseAction.DRINK;
    }
}