package com.eightsidedsquare.zine.common.item.useduration;

import com.eightsidedsquare.zine.common.util.codec.DispatchedCodecs;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import com.eightsidedsquare.zine.core.ZineBuiltinRegistries;
import com.eightsidedsquare.zine.core.ZineRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public interface ItemUseDuration extends SyncedCodec.Type<ItemUseDuration> {
    DispatchedCodecs<ItemUseDuration> CODECS = DispatchedCodecs.of(ZineBuiltinRegistries.ITEM_USE_DURATION_TYPE, ZineRegistries.ITEM_USE_DURATION);

    int getUseDuration(ItemStack itemStack, LivingEntity user);
}
