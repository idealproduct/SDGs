package com.yichenxbohan.sdgs.component;

import com.mojang.serialization.Codec;
import com.yichenxbohan.sdgs.Sdgs;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModDataComponents {

    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Sdgs.MODID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Long>> NEXT_TRIGGER =
            DATA_COMPONENTS.registerComponentType("next_trigger",
                    builder -> builder.persistent(Codec.LONG)
                            .networkSynchronized(ByteBufCodecs.VAR_LONG));
}
