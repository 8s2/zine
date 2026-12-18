package com.eightsidedsquare.zine.common.item.tooltip;

import com.eightsidedsquare.zine.common.util.codec.CodecUtil;
import com.eightsidedsquare.zine.common.util.codec.SyncedCodec;
import com.eightsidedsquare.zine.common.util.network.StreamCodecUtil;
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public record ConditionTooltipImage(List<ConditionCase> cases, Optional<Holder<TooltipImage>> fallback) implements TooltipImage {
    public static final SyncedCodec<ConditionTooltipImage> TYPE = SyncedCodec.create(
            CodecUtil.nonEmptyListCodec(ConditionCase.CODEC).fieldOf("cases"),
            ConditionCase.STREAM_CODEC.apply(ByteBufCodecs.list()),
            ConditionTooltipImage::cases,
            TooltipImage.CODECS.holder().optionalFieldOf("fallback"),
            TooltipImage.CODECS.holderStream().apply(ByteBufCodecs::optional),
            ConditionTooltipImage::fallback,
            ConditionTooltipImage::new
    );

    public ConditionTooltipImage(List<ConditionCase> cases, Holder<TooltipImage> fallback) {
        this(cases, Optional.of(fallback));
    }

    public ConditionTooltipImage(List<ConditionCase> cases) {
        this(cases, Optional.empty());
    }

    @Override
    public @Nullable TooltipComponent getTooltip(ItemStack itemStack, TooltipDisplay display) {
        for (ConditionCase conditionCase : this.cases) {
            if (conditionCase.condition.test(itemStack)) {
                return conditionCase.image.value().getTooltip(itemStack, display);
            }
        }
        return TooltipImage.getTooltip(this.fallback, itemStack, display).orElse(null);
    }

    @Override
    public boolean canShow(TooltipDisplay display) {
        for (ConditionCase conditionCase : this.cases) {
            if (conditionCase.image.value().canShow(display)) {
                return true;
            }
        }
        return this.fallback.map(image -> image.value().canShow(display)).orElse(false);
    }

    @Override
    public SyncedCodec<? extends TooltipImage> type() {
        return TYPE;
    }

    public record ConditionCase(ItemPredicate condition, Holder<TooltipImage> image) {
        public static final Codec<ConditionCase> CODEC = RecordCodecBuilder.create(i -> i.group(
                ItemPredicate.CODEC.fieldOf("condition").forGetter(ConditionCase::condition),
                TooltipImage.CODECS.holder().fieldOf("image").forGetter(ConditionCase::image)
        ).apply(i, ConditionCase::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, ConditionCase> STREAM_CODEC = StreamCodec.composite(
                StreamCodecUtil.ITEM_PREDICATE,
                ConditionCase::condition,
                TooltipImage.CODECS.holderStream(),
                ConditionCase::image,
                ConditionCase::new
        );
    }

    public static class Builder implements TooltipImage.Builder {
        private final ImmutableList.Builder<ConditionCase> cases = ImmutableList.builder();
        @Nullable Holder<TooltipImage> fallback;

        public Builder addCase(ItemPredicate condition, Holder<TooltipImage> image)  {
            this.cases.add(new ConditionCase(condition, image));
            return this;
        }

        public Builder addCase(ItemPredicate.Builder conditionBuilder, TooltipImage.Builder imageBuilder) {
            return this.addCase(conditionBuilder.build(), Holder.direct(imageBuilder.build()));
        }

        public Builder addCase(ItemPredicate condition, TooltipImage.Builder imageBuilder) {
            return this.addCase(condition, Holder.direct(imageBuilder.build()));
        }

        public Builder addCase(ItemPredicate.Builder conditionBuilder, Holder<TooltipImage> image) {
            return this.addCase(conditionBuilder.build(), image);
        }

        public Builder fallback(@Nullable Holder<TooltipImage> fallback) {
            this.fallback = fallback;
            return this;
        }

        public Builder fallback(TooltipImage.Builder builder) {
            return this.fallback(Holder.direct(builder.build()));
        }

        @Override
        public TooltipImage build() {
            return new ConditionTooltipImage(this.cases.build(), Optional.ofNullable(this.fallback));
        }
    }
}
