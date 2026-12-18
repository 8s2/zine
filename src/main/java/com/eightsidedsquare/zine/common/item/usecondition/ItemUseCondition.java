package com.eightsidedsquare.zine.common.item.usecondition;

import com.eightsidedsquare.zine.common.util.codec.DispatchedCodecs;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import com.eightsidedsquare.zine.core.ZineBuiltinRegistries;
import com.eightsidedsquare.zine.core.ZineRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

public interface ItemUseCondition extends SyncedCodec.Type<ItemUseCondition> {
    DispatchedCodecs<ItemUseCondition> CODECS = DispatchedCodecs.of(ZineBuiltinRegistries.ITEM_USE_CONDITION_TYPE, ZineRegistries.ITEM_USE_CONDITION);

    boolean test(Level level, @Nullable LivingEntity livingEntity, ItemStack stack, Supplier<BlockHitResult> hitResultSupplier);
}
