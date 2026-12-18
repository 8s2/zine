package com.eightsidedsquare.zine.common.util.codec;

import com.eightsidedsquare.zine.common.util.network.StreamCodecUtil;
import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;

public record DispatchedCodecs<A>(
        Codec<A> direct,
        StreamCodec<RegistryFriendlyByteBuf, A> directStream,
        Codec<Holder<A>> holder,
        StreamCodec<RegistryFriendlyByteBuf, Holder<A>> holderStream,
        Codec<HolderSet<A>> holderSet,
        StreamCodec<RegistryFriendlyByteBuf, HolderSet<A>> holderSetStream
) {
    public DataComponentType.Builder<Holder<A>> configure(DataComponentType.Builder<Holder<A>> builder) {
        return builder.persistent(this.holder).networkSynchronized(this.holderStream).cacheEncoding();
    }

    public static <A extends SyncedCodec.Type<A>> DispatchedCodecs<A> of(
            Codec<A> directCodec,
            ResourceKey<? extends Registry<SyncedCodec<? extends A>>> typeRegistry,
            ResourceKey<? extends Registry<A>> registry
    ) {
        StreamCodec<RegistryFriendlyByteBuf, A> directStreamCodec = ByteBufCodecs.registry(typeRegistry)
                .dispatch(SyncedCodec.Type::type, SyncedCodec::streamCodec);
        Codec<Holder<A>> codec = RegistryCodecs.holder(registry, directCodec);
        StreamCodec<RegistryFriendlyByteBuf, Holder<A>> streamCodec = StreamCodecUtil.holder(registry, directStreamCodec);
        Codec<HolderSet<A>> setCodec = RegistryCodecs.holderSet(registry, directCodec);
        StreamCodec<RegistryFriendlyByteBuf, HolderSet<A>> setStreamCodec = StreamCodecUtil.holderSet(registry, directStreamCodec);
        return new DispatchedCodecs<>(directCodec, directStreamCodec, codec, streamCodec, setCodec, setStreamCodec);
    }

    public static <A extends SyncedCodec.Type<A>> DispatchedCodecs<A> of(
            Registry<SyncedCodec<? extends A>> builtinTypeRegistry,
            ResourceKey<? extends Registry<A>> registry
    ) {
        Codec<A> directCodec = builtinTypeRegistry.byNameCodec().dispatch(SyncedCodec.Type::type, SyncedCodec::codec);
        return of(directCodec, builtinTypeRegistry.key(), registry);
    }
}
