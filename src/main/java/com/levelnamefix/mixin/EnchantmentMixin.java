package com.levelnamefix.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.*;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(Enchantment.class)
public class EnchantmentMixin {
    @Overwrite
    public static Component getFullname(Holder<Enchantment> enchantment, int level) {
        MutableComponent mutablecomponent = enchantment.value().description().copy();
        if (enchantment.is(EnchantmentTags.CURSE)) {
            ComponentUtils.mergeStyles(mutablecomponent, Style.EMPTY.withColor(ChatFormatting.RED));
        } else {
            ComponentUtils.mergeStyles(mutablecomponent, Style.EMPTY.withColor(ChatFormatting.GRAY));
        }
        if (level != 1 || enchantment.value().getMaxLevel() != 1) {
            mutablecomponent.append(CommonComponents.SPACE).append(level > 10 ? Component.literal(String.valueOf(level)) : Component.translatable("enchantment.level." + level));
        }
        return mutablecomponent;
    }
}