package com.yichenxbohan.sdgs.events;

import com.yichenxbohan.sdgs.Sdgs;
import com.yichenxbohan.sdgs.items.SDGsItem.SDGInvItem;
import com.yichenxbohan.sdgs.items.SuicideToolItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = Sdgs.MODID)
public class PlayerEvents {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        Player player = event.getEntity();

        if (player.level().isClientSide()) {
            return;
        }

        for (ItemStack stack : player.getInventory().items) {

            if (stack.getItem() instanceof SDGInvItem item) {
                item.tick(player, stack);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerDeath(LivingDeathEvent event) {

        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        if (player.getPersistentData().getBoolean("suicide_tool")) {
            event.setCanceled(true);

            SuicideToolItem.SuicideToolDeathMessage(player);
        }
    }
}