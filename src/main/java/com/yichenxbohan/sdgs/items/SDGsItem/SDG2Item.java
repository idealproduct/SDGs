package com.yichenxbohan.sdgs.items.SDGsItem;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class SDG2Item extends SDGInvItem{
    public SDG2Item(Properties properties) {
        super(properties);
    }

    @Override
    protected int getCooldown() {
        return 100;
    }

    @Override
    protected void execute(Player player, ItemStack itemStack) {
        player.addEffect(new MobEffectInstance(MobEffects.HUNGER, 40, 10));
    }
}
