package com.eightsidedsquare.zine.core;

import com.eightsidedsquare.zine.common.item.destroyedaction.ItemDestroyedAction;
import com.eightsidedsquare.zine.common.item.tooltip.TooltipImage;
import com.eightsidedsquare.zine.common.item.useaction.ItemUseAction;
import com.eightsidedsquare.zine.common.item.usecondition.ItemUseCondition;
import com.eightsidedsquare.zine.common.item.useduration.ItemUseDuration;
import com.eightsidedsquare.zine.common.item.useonaction.ItemUseOnAction;
import com.eightsidedsquare.zine.common.item.usetickaction.ItemUseTickAction;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public final class ZineRegistries {
    public static final ResourceKey<Registry<TooltipImage>> TOOLTIP_IMAGE = ZineMod.REGISTRY.registryKey("tooltip_image");
    public static final ResourceKey<Registry<SyncedCodec<? extends TooltipImage>>> TOOLTIP_IMAGE_TYPE = ZineMod.REGISTRY.registryKey("tooltip_image_type");
    public static final ResourceKey<Registry<ItemUseAction>> ITEM_USE_ACTION = ZineMod.REGISTRY.registryKey("item_use_action");
    public static final ResourceKey<Registry<SyncedCodec<? extends ItemUseAction>>> ITEM_USE_ACTION_TYPE = ZineMod.REGISTRY.registryKey("item_use_action_type");
    public static final ResourceKey<Registry<ItemUseOnAction>> ITEM_USE_ON_ACTION = ZineMod.REGISTRY.registryKey("item_use_on_action");
    public static final ResourceKey<Registry<SyncedCodec<? extends ItemUseOnAction>>> ITEM_USE_ON_ACTION_TYPE = ZineMod.REGISTRY.registryKey("item_use_on_action_type");
    public static final ResourceKey<Registry<ItemDestroyedAction>> ITEM_DESTROYED_ACTION = ZineMod.REGISTRY.registryKey("item_destroyed_action");
    public static final ResourceKey<Registry<SyncedCodec<? extends ItemDestroyedAction>>> ITEM_DESTROYED_ACTION_TYPE = ZineMod.REGISTRY.registryKey("item_destroyed_action_type");
    public static final ResourceKey<Registry<ItemUseCondition>> ITEM_USE_CONDITION = ZineMod.REGISTRY.registryKey("item_use_condition");
    public static final ResourceKey<Registry<SyncedCodec<? extends ItemUseCondition>>> ITEM_USE_CONDITION_TYPE = ZineMod.REGISTRY.registryKey("item_use_condition_type");
    public static final ResourceKey<Registry<ItemUseTickAction>> ITEM_USE_TICK_ACTION = ZineMod.REGISTRY.registryKey("item_use_tick_action");
    public static final ResourceKey<Registry<SyncedCodec<? extends ItemUseTickAction>>> ITEM_USE_TICK_ACTION_TYPE = ZineMod.REGISTRY.registryKey("item_use_tick_action_type");
    public static final ResourceKey<Registry<ItemUseDuration>> ITEM_USE_DURATION = ZineMod.REGISTRY.registryKey("item_use_duration");
    public static final ResourceKey<Registry<SyncedCodec<? extends ItemUseDuration>>> ITEM_USE_DURATION_TYPE = ZineMod.REGISTRY.registryKey("item_use_duration_type");

    static void init() {
        DynamicRegistries.registerSynced(TOOLTIP_IMAGE, TooltipImage.CODECS.direct());
        DynamicRegistries.registerSynced(ITEM_USE_ACTION, ItemUseAction.CODECS.direct());
        DynamicRegistries.registerSynced(ITEM_USE_ON_ACTION, ItemUseOnAction.CODECS.direct());
        DynamicRegistries.registerSynced(ITEM_DESTROYED_ACTION, ItemDestroyedAction.CODECS.direct());
        DynamicRegistries.registerSynced(ITEM_USE_CONDITION, ItemUseCondition.CODECS.direct());
        DynamicRegistries.registerSynced(ITEM_USE_TICK_ACTION, ItemUseTickAction.CODECS.direct());
        DynamicRegistries.registerSynced(ITEM_USE_DURATION, ItemUseDuration.CODECS.direct());
    }

    private ZineRegistries() {
    }
}
