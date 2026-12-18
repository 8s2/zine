package com.eightsidedsquare.zine.core;

import com.eightsidedsquare.zine.common.item.destroyedaction.ItemDestroyedAction;
import com.eightsidedsquare.zine.common.item.tooltip.TooltipImage;
import com.eightsidedsquare.zine.common.item.useaction.ItemUseAction;
import com.eightsidedsquare.zine.common.item.useduration.ItemUseDuration;
import com.eightsidedsquare.zine.common.item.useonaction.ItemUseOnAction;
import com.eightsidedsquare.zine.common.item.usetickaction.ItemUseTickAction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Unit;
import net.minecraft.world.item.ItemUseAnimation;

public final class ZineDataComponents {
    public static final DataComponentType<Integer> ITEM_NAME_COLOR = ZineMod.REGISTRY.dataComponent(
            "item_name_color",
            b -> b.persistent(ExtraCodecs.STRING_RGB_COLOR).networkSynchronized(ByteBufCodecs.VAR_INT)
    );
    public static final DataComponentType<Holder<TooltipImage>> TOOLTIP_IMAGE = ZineMod.REGISTRY.dataComponent(
            "tooltip_image",
            TooltipImage.CODECS::configure
    );
    public static final DataComponentType<Holder<ItemUseAction>> USE_ACTION = ZineMod.REGISTRY.dataComponent(
            "use_action",
            ItemUseAction.CODECS::configure
    );
    public static final DataComponentType<Holder<ItemUseOnAction>> USE_ON_ACTION = ZineMod.REGISTRY.dataComponent(
            "use_on_action",
            ItemUseOnAction.CODECS::configure
    );
    public static final DataComponentType<Holder<ItemDestroyedAction>> DESTROYED_ACTION = ZineMod.REGISTRY.dataComponent(
            "destroyed_action",
            ItemDestroyedAction.CODECS::configure
    );
    public static final DataComponentType<Holder<ItemUseTickAction>> USE_TICK_ACTION = ZineMod.REGISTRY.dataComponent(
            "use_tick_action",
            ItemUseTickAction.CODECS::configure
    );
    public static final DataComponentType<Holder<ItemUseDuration>> USE_DURATION = ZineMod.REGISTRY.dataComponent(
            "use_duration",
            ItemUseDuration.CODECS::configure
    );
    public static final DataComponentType<ItemUseAnimation> USE_ANIMATION = ZineMod.REGISTRY.dataComponent(
            "use_animation",
            b -> b.persistent(ItemUseAnimation.CODEC).networkSynchronized(ItemUseAnimation.STREAM_CODEC)
    );
    public static final DataComponentType<Unit> USED_ON_RELEASE = ZineMod.REGISTRY.dataComponent(
            "used_on_release",
            b -> b.persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC)
    );

    static void init() {
    }

    private ZineDataComponents() {
    }
}
