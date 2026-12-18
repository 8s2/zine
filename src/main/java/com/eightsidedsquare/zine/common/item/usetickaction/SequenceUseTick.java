package com.eightsidedsquare.zine.common.item.usetickaction;

import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public record SequenceUseTick(HolderSet<ItemUseTickAction> actions) implements ItemUseTickAction {
    public static SyncedCodec<SequenceUseTick> TYPE = SyncedCodec.create(
            ItemUseTickAction.CODECS.holderSet().fieldOf("actions"),
            ItemUseTickAction.CODECS.holderSetStream(),
            SequenceUseTick::actions,
            SequenceUseTick::new
    );

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack itemStack, int ticksRemaining) {
        for (Holder<ItemUseTickAction> action : this.actions) {
            action.value().onUseTick(level, livingEntity, itemStack, ticksRemaining);
        }
    }

    @Override
    public SyncedCodec<? extends ItemUseTickAction> type() {
        return TYPE;
    }
}
