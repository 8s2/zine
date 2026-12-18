package com.eightsidedsquare.zine.common.item.usetickaction;

import com.eightsidedsquare.zine.common.item.usecondition.ItemUseCondition;
import com.eightsidedsquare.zine.common.util.ClipContextSerialization;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import com.google.common.base.Suppliers;
import net.minecraft.core.Holder;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

import java.util.Optional;
import java.util.function.Supplier;

public record ConditionUseTick(
        Holder<ItemUseCondition> condition,
        Optional<Holder<ItemUseTickAction>> onTrue,
        Optional<Holder<ItemUseTickAction>> onFalse,
        ClipContext.Block blockShapeHandling,
        ClipContext.Fluid fluidShapeHandling
) implements ItemUseTickAction {
    public static final SyncedCodec<ConditionUseTick> TYPE = SyncedCodec.create(
            ItemUseCondition.CODECS.holder().fieldOf("condition"),
            ItemUseCondition.CODECS.holderStream(),
            ConditionUseTick::condition,
            ItemUseTickAction.CODECS.holder().optionalFieldOf("on_true"),
            ItemUseTickAction.CODECS.holderStream().apply(ByteBufCodecs::optional),
            ConditionUseTick::onTrue,
            ItemUseTickAction.CODECS.holder().optionalFieldOf("on_false"),
            ItemUseTickAction.CODECS.holderStream().apply(ByteBufCodecs::optional),
            ConditionUseTick::onFalse,
            ClipContextSerialization.BLOCK_CODEC.optionalFieldOf("block_shape_handling", ClipContext.Block.OUTLINE),
            ClipContextSerialization.BLOCK_STREAM_CODEC,
            ConditionUseTick::blockShapeHandling,
            ClipContextSerialization.FLUID_CODEC.optionalFieldOf("fluid_shape_handling", ClipContext.Fluid.NONE),
            ClipContextSerialization.FLUID_STREAM_CODEC,
            ConditionUseTick::fluidShapeHandling,
            ConditionUseTick::new
    );

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack itemStack, int ticksRemaining) {
        Supplier<BlockHitResult> hitResultSupplier = Suppliers.memoize(() -> this.getHitResult(level, livingEntity));
        (this.condition.value().test(level, livingEntity, itemStack, hitResultSupplier) ? this.onTrue : this.onFalse)
                .ifPresent(action -> action.value().onUseTick(level, livingEntity, itemStack, ticksRemaining));
    }

    private BlockHitResult getHitResult(Level level, LivingEntity livingEntity) {
        return ItemUseTickAction.getHitResult(level, livingEntity, this.blockShapeHandling, this.fluidShapeHandling);
    }

    @Override
    public SyncedCodec<? extends ItemUseTickAction> type() {
        return TYPE;
    }
}
