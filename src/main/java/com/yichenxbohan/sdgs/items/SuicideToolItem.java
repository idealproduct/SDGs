package com.yichenxbohan.sdgs.items;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Random;

public class SuicideToolItem extends Item {

    private static int which;

    public SuicideToolItem(Properties properties) {
        super(properties);
    }

    public InteractionResultHolder<ItemStack> use(net.minecraft.world.level.Level level, net.minecraft.world.entity.player.Player player, net.minecraft.world.InteractionHand hand) {

        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            player.getPersistentData().putBoolean("suicide_tool", true);
            player.hurt(player.damageSources().generic(), Float.MAX_VALUE);

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }
        return InteractionResultHolder.success(player.getItemInHand(hand));
    }

    public static void SuicideToolDeathMessage(Player player) {

        Random random = new Random();

        which = random.nextInt(0,4);

        if(which == 0){
            player.sendSystemMessage(player.getName().copy().append(Component.translatable("message.suicide0")));
        } else if (which == 1) {
            player.sendSystemMessage(player.getName().copy().append(Component.translatable("message.suicide2")));
        } else if (which == 2) {
            player.sendSystemMessage(player.getName().copy().append(Component.translatable("message.suicide3")));
        } else if (which == 3) {
            player.sendSystemMessage(player.getName().copy().append(Component.translatable("message.suicide4")));
        } else if (which == 4) {
            player.sendSystemMessage(player.getName().copy().append(Component.translatable("message.suicide4")));
        }

    }
}
