package com.eightsidedsquare.zine.mixin.client.gui;

import com.eightsidedsquare.zine.client.gui.ItemSlotMouseActionInitializationCallback;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.function.Consumer;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin extends AbstractWidget {
    @Shadow
    public abstract Slot slot();

    @Shadow
    @Final
    private Slot slot;
    @Unique
    private final List<ItemSlotMouseAction> itemSlotMouseActions = new ObjectArrayList<>();

    public SlotWidgetMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void zine$initItemSlotMouseActions(Slot slot, Minecraft minecraft, int containerWidth, int leftPos, int topPos, SlotWidget.TooltipProvider tooltipProvider, CallbackInfo ci) {
        Consumer<ItemSlotMouseAction> consumer = this.itemSlotMouseActions::add;
        SlotWidget widget = (SlotWidget) (Object) this;
        ItemSlotMouseActionInitializationCallback.EVENT.invoker().addItemSlotMouseActions(new ItemSlotMouseActionInitializationCallback.Context() {
            @Override
            public void accept(ItemSlotMouseAction itemSlotMouseAction) {
                consumer.accept(itemSlotMouseAction);
            }

            @Override
            public SlotWidget widget() {
                return widget;
            }

            @Override
            public Slot slot() {
                return slot;
            }

            @Override
            public Minecraft minecraft() {
                return minecraft;
            }
        });
    }

    @Inject(method = "mouseScrolled", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/ItemSlotMouseAction;matches(Lnet/minecraft/world/inventory/Slot;)Z"), cancellable = true)
    private void zine$mouseScrolled(double x, double y, double scrollX, double scrollY, CallbackInfoReturnable<Boolean> cir) {
        for (ItemSlotMouseAction itemSlotMouseAction : this.itemSlotMouseActions) {
            if (itemSlotMouseAction.matches(this.slot()) && itemSlotMouseAction.onMouseScrolled(scrollX, scrollY, this.slot().index, this.slot().getItem())) {
                cir.setReturnValue(true);
                return;
            }
        }
    }

    @Inject(method = "clickSlot", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/ItemSlotMouseAction;matches(Lnet/minecraft/world/inventory/Slot;)Z"))
    private void zine$clickSlot(ContainerInput containerInput, CallbackInfo ci) {
        for (ItemSlotMouseAction itemSlotMouseAction : this.itemSlotMouseActions) {
            if (itemSlotMouseAction.matches(this.slot)) {
                itemSlotMouseAction.onSlotClicked(this.slot, containerInput);
            }
        }
    }

    @Inject(method = "onStopHovering", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/ItemSlotMouseAction;matches(Lnet/minecraft/world/inventory/Slot;)Z"))
    private void zine$onStopHovering(CallbackInfo ci) {
        for (ItemSlotMouseAction itemSlotMouseAction : this.itemSlotMouseActions) {
            if (itemSlotMouseAction.matches(this.slot)) {
                itemSlotMouseAction.onStopHovering(this.slot);
            }
        }
    }
}
