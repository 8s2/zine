package com.eightsidedsquare.zine.common.item.tooltip;

import com.eightsidedsquare.zine.common.util.codec.DispatchedCodecs;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import com.eightsidedsquare.zine.core.ZineRegistries;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.function.Function;

public interface TooltipImage extends SyncedCodec.Type<TooltipImage> {
    DispatchedCodecs<TooltipImage> CODECS = createCodecs();

    @Nullable
    TooltipComponent getTooltip(ItemStack itemStack, TooltipDisplay display);

    default boolean canShow(TooltipDisplay display) {
        return true;
    }

    static Optional<TooltipComponent> getTooltip(Optional<Holder<TooltipImage>> optional, ItemStack itemStack, TooltipDisplay display) {
        return optional.flatMap(image -> Optional.ofNullable(image.value().getTooltip(itemStack, display)));
    }

    private static DispatchedCodecs<TooltipImage> createCodecs() {
        Codec<TooltipImage> direct = Codec.recursive("tooltip_image", codec -> {
            Codec<TooltipImage> compositeOrSingle = Codec.either(RegistryCodecs.holderSet(ZineRegistries.TOOLTIP_IMAGE, codec), codec).xmap(
                    either -> either.map(CompositeTooltip.Image::new, Function.identity()),
                    image -> image instanceof CompositeTooltip.Image(HolderSet<TooltipImage> contents) ?
                            Either.left(contents) : Either.right(image)
            );
            return Codec.either(
                    compositeOrSingle,
                    ComponentSerialization.CODEC
            ).xmap(
                    either -> either.map(Function.identity(), TextTooltip.Image::new),
                    image -> image instanceof TextTooltip.Image(Component text) ? Either.right(text) : Either.left(image)
            );
        });
        return DispatchedCodecs.of(direct, ZineRegistries.TOOLTIP_IMAGE_TYPE, ZineRegistries.TOOLTIP_IMAGE);
    }

    @FunctionalInterface
    interface Builder {
        TooltipImage build();
    }
}
