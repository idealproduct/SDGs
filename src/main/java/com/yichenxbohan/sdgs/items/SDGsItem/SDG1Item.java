package com.yichenxbohan.sdgs.items.SDGsItem;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Unbreakable;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.awt.*;

public class SDG1Item extends Item {

    public SDG1Item(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            equipIfEmpty(player, EquipmentSlot.HEAD, Items.GOLDEN_HELMET);
            equipIfEmpty(player, EquipmentSlot.CHEST, Items.GOLDEN_CHESTPLATE);
            equipIfEmpty(player, EquipmentSlot.LEGS, Items.GOLDEN_LEGGINGS);
            equipIfEmpty(player, EquipmentSlot.FEET, Items.GOLDEN_BOOTS);
        }
        // 在这里添加使用物品时的逻辑
        return InteractionResultHolder.success(itemStack);
    }

    private void equipIfEmpty(Player player, EquipmentSlot slot, Item item) {
        if (!player.getItemBySlot(slot).isEmpty()) {
            return;
        }

        ItemStack armor = new ItemStack(item);
        armor.setDamageValue(armor.getMaxDamage() - 1);// 剩 1 點耐久
        armor.enchant(    player.level().registryAccess()
                        .lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.BINDING_CURSE),
                1);
        armor.set(DataComponents.UNBREAKABLE, new Unbreakable(true));
        player.setItemSlot(slot, armor);
    }
}
