package com.eightsidedsquare.zine.common.item.usecondition;

import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

public record AnyOfCondition(HolderSet<ItemUseCondition> conditions) implements ItemUseCondition {
    public static final SyncedCodec<AnyOfCondition> TYPE = SyncedCodec.create(
            ItemUseCondition.CODECS.holderSet().fieldOf("conditions"),
            ItemUseCondition.CODECS.holderSetStream(),
            AnyOfCondition::conditions,
            AnyOfCondition::new
    );

    @Override
    public boolean test(Level level, @Nullable LivingEntity livingEntity, ItemStack stack, Supplier<BlockHitResult> hitResultSupplier) {
        for (Holder<ItemUseCondition> condition : this.conditions) {
            if (condition.value().test(level, livingEntity, stack, hitResultSupplier)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public SyncedCodec<? extends ItemUseCondition> type() {
        return TYPE;
    }
}
