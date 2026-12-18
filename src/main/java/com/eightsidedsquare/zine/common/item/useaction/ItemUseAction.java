package com.eightsidedsquare.zine.common.item.useaction;

import com.eightsidedsquare.zine.common.util.codec.DispatchedCodecs;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import com.eightsidedsquare.zine.core.ZineBuiltinRegistries;
import com.eightsidedsquare.zine.core.ZineRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public interface ItemUseAction extends SyncedCodec.Type<ItemUseAction> {
    DispatchedCodecs<ItemUseAction> CODECS = DispatchedCodecs.of(ZineBuiltinRegistries.ITEM_USE_ACTION_TYPE, ZineRegistries.ITEM_USE_ACTION);

    InteractionResult use(Level level, Player player, InteractionHand hand);

    static BlockHitResult getHitResult(Level level, Player player, ClipContext.Block block, ClipContext.Fluid fluid) {
        Vec3 from = player.getEyePosition();
        Vec3 to = from.add(Player.calculateViewVector(player.getXRot(), player.getYRot()).scale(player.blockInteractionRange()));
        return level.clip(new ClipContext(from, to, block, fluid, player));
    }
}
