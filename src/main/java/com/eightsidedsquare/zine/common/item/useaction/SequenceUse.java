package com.eightsidedsquare.zine.common.item.useaction;

import com.eightsidedsquare.zine.common.util.InteractionResultSerialization;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public record SequenceUse(HolderSet<ItemUseAction> actions, InteractionResult fallback) implements ItemUseAction {
    public static final SyncedCodec<SequenceUse> TYPE = SyncedCodec.create(
            ItemUseAction.CODECS.holderSet().fieldOf("actions"),
            ItemUseAction.CODECS.holderSetStream(),
            SequenceUse::actions,
            InteractionResultSerialization.CODEC.optionalFieldOf("fallback", InteractionResult.PASS),
            InteractionResultSerialization.STREAM_CODEC,
            SequenceUse::fallback,
            SequenceUse::new
    );

    public SequenceUse(HolderSet<ItemUseAction> actions) {
        this(actions, InteractionResult.PASS);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        for (Holder<ItemUseAction> action : this.actions) {
            InteractionResult result = action.value().use(level, player, hand);
            if (result != InteractionResult.PASS) {
                return result;
            }
        }
        return this.fallback;
    }

    @Override
    public SyncedCodec<? extends ItemUseAction> type() {
        return TYPE;
    }
}
