package com.yichenxbohan.sdgs.items.SDGsItem;

import com.yichenxbohan.sdgs.Sdgs;
import com.yichenxbohan.sdgs.component.ModDataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

public abstract class SDGInvItem extends Item {

    public SDGInvItem(Properties properties) {
        super(properties);
    }

    protected abstract int getCooldown();

    protected abstract void execute(Player player, ItemStack itemStack);

    public void tick(Player player, ItemStack stack) {
        long now = player.level().getGameTime();

        long next = stack.getOrDefault(
                ModDataComponents.NEXT_TRIGGER.get(),
                0L
        );

        if (now < next)
            return;

        execute(player, stack);

        stack.set(
                ModDataComponents.NEXT_TRIGGER.get(),
                now + getCooldown()
        );
    }
}
