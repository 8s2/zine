package com.eightsidedsquare.zine.common.item.useonaction;

import com.eightsidedsquare.zine.common.util.codec.DispatchedCodecs;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import com.eightsidedsquare.zine.core.ZineBuiltinRegistries;
import com.eightsidedsquare.zine.core.ZineRegistries;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;

public interface ItemUseOnAction extends SyncedCodec.Type<ItemUseOnAction> {
    DispatchedCodecs<ItemUseOnAction> CODECS = DispatchedCodecs.of(ZineBuiltinRegistries.ITEM_USE_ON_ACTION_TYPE, ZineRegistries.ITEM_USE_ON_ACTION);

    InteractionResult useOn(UseOnContext context);
}
