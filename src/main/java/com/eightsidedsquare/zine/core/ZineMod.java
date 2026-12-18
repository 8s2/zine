package com.eightsidedsquare.zine.core;

import com.eightsidedsquare.zine.common.block.ModifyBlockSoundSetContextImpl;
import com.eightsidedsquare.zine.common.network.ClientboundBlockEntitySyncPayload;
import com.eightsidedsquare.zine.common.registry.RegistryHelper;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.resources.Identifier;

public class ZineMod implements ModInitializer {
    public static final String MOD_ID = "zine";
    static final RegistryHelper REGISTRY = RegistryHelper.create(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ZineRegistries.init();
        ZineBuiltinRegistries.init();
        ZineTooltipImages.init();
        ZineItemUseConditions.init();
        ZineItemUseActions.init();
        ZineItemUseOnActions.init();
        ZineItemDestroyedActions.init();
        ZineItemUseTickActions.init();
        ZineItemUseDurations.init();
        ZineDataComponents.init();
        ZineSpawnConditions.init();

        ModifyBlockSoundSetContextImpl.registerEvents();

        PayloadTypeRegistry.clientboundPlay()
                .register(ClientboundBlockEntitySyncPayload.TYPE, ClientboundBlockEntitySyncPayload.STREAM_CODEC);
    }
}
