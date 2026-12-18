package com.eightsidedsquare.zine.common.item.useonaction;

import com.eightsidedsquare.zine.common.util.InteractionResultSerialization;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;

public record SequenceUseOn(HolderSet<ItemUseOnAction> actions, InteractionResult fallback) implements ItemUseOnAction {
    public static final SyncedCodec<SequenceUseOn> TYPE = SyncedCodec.create(
            ItemUseOnAction.CODECS.holderSet().fieldOf("actions"),
            ItemUseOnAction.CODECS.holderSetStream(),
            SequenceUseOn::actions,
            InteractionResultSerialization.CODEC.optionalFieldOf("fallback", InteractionResult.PASS),
            InteractionResultSerialization.STREAM_CODEC,
            SequenceUseOn::fallback,
            SequenceUseOn::new
    );

    public SequenceUseOn(HolderSet<ItemUseOnAction> actions) {
        this(actions, InteractionResult.PASS);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        for (Holder<ItemUseOnAction> action : this.actions) {
            InteractionResult result = action.value().useOn(context);
            if (result != InteractionResult.PASS) {
                return result;
            }
        }
        return this.fallback;
    }

    @Override
    public SyncedCodec<? extends ItemUseOnAction> type() {
        return TYPE;
    }
}
