package com.yichenxbohan.sdgs.items;

import com.yichenxbohan.sdgs.Sdgs;
import com.yichenxbohan.sdgs.items.SDGsItem.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItem {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Sdgs.MODID);

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Sdgs.MODID);

    public static final DeferredItem<Item> SDG1 = ITEMS.register("sdg1",
            () -> new SDG1Item(new Item.Properties()));
    public static final DeferredItem<Item> SDG2 = ITEMS.register("sdg2",
            () -> new SDG2Item(new Item.Properties()));
    public static final DeferredItem<Item> SDG3 = ITEMS.registerSimpleItem("sdg3", new Item.Properties());
    public static final DeferredItem<Item> SDG4 = ITEMS.registerSimpleItem("sdg4", new Item.Properties());
    public static final DeferredItem<Item> SDG5 = ITEMS.registerSimpleItem("sdg5", new Item.Properties());
    public static final DeferredItem<Item> SDG6 = ITEMS.registerSimpleItem("sdg6", new Item.Properties());
    public static final DeferredItem<Item> SDG7 = ITEMS.registerSimpleItem("sdg7", new Item.Properties());
    public static final DeferredItem<Item> SDG8 = ITEMS.registerSimpleItem("sdg8", new Item.Properties());
    public static final DeferredItem<Item> SDG9 = ITEMS.registerSimpleItem("sdg9", new Item.Properties());
    public static final DeferredItem<Item> SDG10 = ITEMS.registerSimpleItem("sdg10", new Item.Properties());
    public static final DeferredItem<Item> SDG11 = ITEMS.registerSimpleItem("sdg11", new Item.Properties());
    public static final DeferredItem<Item> SDG12 = ITEMS.registerSimpleItem("sdg12", new Item.Properties());
    public static final DeferredItem<Item> SDG13 = ITEMS.registerSimpleItem("sdg13", new Item.Properties());
    public static final DeferredItem<Item> SDG14 = ITEMS.registerSimpleItem("sdg14", new Item.Properties());
    public static final DeferredItem<Item> SDG15 = ITEMS.registerSimpleItem("sdg15", new Item.Properties());
    public static final DeferredItem<Item> SDG16 = ITEMS.registerSimpleItem("sdg16", new Item.Properties());
    public static final DeferredItem<Item> SDG17 = ITEMS.registerSimpleItem("sdg17", new Item.Properties());

    public static final DeferredItem<Item> ARMOR_REMOVER = ITEMS.register("armor_remover",
            () -> new ArmorRemoverItem(new Item.Properties()));

    public static final DeferredItem<Item> SUICIDE_TOOL = ITEMS.register("suicide_tool",
            () -> new SuicideToolItem(new Item.Properties()));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SDG_TAB = CREATIVE_MODE_TABS.register("sdgs", () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.sdgs")).withTabsBefore(CreativeModeTabs.COMBAT).icon(() -> SDG1.get().getDefaultInstance()).displayItems((parameters, output) -> {
        output.accept(SDG1.get());
        output.accept(SDG2.get());
        output.accept(SDG3.get());
        output.accept(SDG4.get());
        output.accept(SDG5.get());
        output.accept(SDG6.get());
        output.accept(SDG7.get());
        output.accept(SDG8.get());
        output.accept(SDG9.get());
        output.accept(SDG10.get());
        output.accept(SDG11.get());
        output.accept(SDG12.get());
        output.accept(SDG13.get());
        output.accept(SDG14.get());
        output.accept(SDG15.get());
        output.accept(SDG16.get());
        output.accept(SDG17.get());
        output.accept(ARMOR_REMOVER.get());
        output.accept(SUICIDE_TOOL.get());
    }).build());

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
