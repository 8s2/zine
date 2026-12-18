package com.eightsidedsquare.zine.common.item.useonaction;

import com.eightsidedsquare.zine.common.item.usecondition.ItemUseCondition;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import net.minecraft.core.Holder;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;

public record ConditionUseOn(Holder<ItemUseCondition> condition, Holder<ItemUseOnAction> onTrue, Holder<ItemUseOnAction> onFalse) implements ItemUseOnAction {
    public static final SyncedCodec<ConditionUseOn> TYPE = SyncedCodec.create(
            ItemUseCondition.CODECS.holder().fieldOf("condition"),
            ItemUseCondition.CODECS.holderStream(),
            ConditionUseOn::condition,
            ItemUseOnAction.CODECS.holder().fieldOf("on_true"),
            ItemUseOnAction.CODECS.holderStream(),
            ConditionUseOn::onTrue,
            ItemUseOnAction.CODECS.holder().fieldOf("on_false"),
            ItemUseOnAction.CODECS.holderStream(),
            ConditionUseOn::onFalse,
            ConditionUseOn::new
    );

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (this.condition.value().test(context.getLevel(), context.getPlayer(), context.getItemInHand(), context::getHitResult)) {
            return this.onTrue.value().useOn(context);
        }
        return this.onFalse.value().useOn(context);
    }

    @Override
    public SyncedCodec<? extends ItemUseOnAction> type() {
        return TYPE;
    }
}
