package com.yichenxbohan.sdgs.items;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import java.util.Random;

public class ArmorRemoverItem extends Item {

    public ArmorRemoverItem(Properties properties) {
        super(properties);
    }

    private static float how_much;

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {

        ItemStack stack = player.getItemInHand(hand);

        ItemStack helmet = player.getItemBySlot(EquipmentSlot.HEAD);

        if (helmet.is(Items.GOLDEN_HELMET)) {
            player.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
            Die(hand, player);
            return InteractionResultHolder.success(player.getItemInHand(hand));
        }

        ItemStack chestplate = player.getItemBySlot(EquipmentSlot.CHEST);

        if (chestplate.is(Items.GOLDEN_CHESTPLATE)) {
            player.setItemSlot(EquipmentSlot.CHEST, ItemStack.EMPTY);
            Die(hand, player);
            return InteractionResultHolder.success(player.getItemInHand(hand));
        }

        ItemStack leggings = player.getItemBySlot(EquipmentSlot.LEGS);

        if (leggings.is(Items.GOLDEN_LEGGINGS)) {
            player.setItemSlot(EquipmentSlot.LEGS, ItemStack.EMPTY);
            Die(hand, player);
            return InteractionResultHolder.success(player.getItemInHand(hand));
        }

        ItemStack boots = player.getItemBySlot(EquipmentSlot.FEET);

        if (boots.is(Items.GOLDEN_BOOTS)) {
            player.setItemSlot(EquipmentSlot.FEET, ItemStack.EMPTY);
            Die(hand, player);
            return InteractionResultHolder.success(player.getItemInHand(hand));
        }

        return InteractionResultHolder.success(player.getItemInHand(hand));
    }

    private void Die(InteractionHand hand, Player player) {

        ItemStack stack = player.getItemInHand(hand);
        Random random = new Random();
        how_much = random.nextFloat(3,10);

        player.setHealth(player.getHealth()-how_much);
        if(player.getHealth()==0){
            player.sendSystemMessage(
                    player.getName()
                            .copy()
                            .append(Component.literal("卸裝時不小心把自己弄死了"))
            );
        }
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
    }
}
