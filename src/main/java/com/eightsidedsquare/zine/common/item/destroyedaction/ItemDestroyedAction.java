package com.eightsidedsquare.zine.common.item.destroyedaction;

import com.eightsidedsquare.zine.common.util.codec.DispatchedCodecs;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import com.eightsidedsquare.zine.core.ZineBuiltinRegistries;
import com.eightsidedsquare.zine.core.ZineRegistries;
import net.minecraft.world.entity.item.ItemEntity;

public interface ItemDestroyedAction extends SyncedCodec.Type<ItemDestroyedAction> {
    DispatchedCodecs<ItemDestroyedAction> CODECS = DispatchedCodecs.of(ZineBuiltinRegistries.ITEM_DESTROYED_ACTION_TYPE, ZineRegistries.ITEM_DESTROYED_ACTION);

    void onDestroyed(ItemEntity itemEntity);
}
