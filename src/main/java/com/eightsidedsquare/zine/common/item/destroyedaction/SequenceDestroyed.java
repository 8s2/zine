package com.eightsidedsquare.zine.common.item.destroyedaction;

import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.entity.item.ItemEntity;

public record SequenceDestroyed(HolderSet<ItemDestroyedAction> actions) implements ItemDestroyedAction {
    public static final SyncedCodec<SequenceDestroyed> TYPE = SyncedCodec.create(
            ItemDestroyedAction.CODECS.holderSet().fieldOf("actions"),
            ItemDestroyedAction.CODECS.holderSetStream(),
            SequenceDestroyed::actions,
            SequenceDestroyed::new
    );

    @Override
    public void onDestroyed(ItemEntity itemEntity) {
        for (Holder<ItemDestroyedAction> action : this.actions) {
            action.value().onDestroyed(itemEntity);
        }
    }

    @Override
    public SyncedCodec<? extends ItemDestroyedAction> type() {
        return TYPE;
    }
}
