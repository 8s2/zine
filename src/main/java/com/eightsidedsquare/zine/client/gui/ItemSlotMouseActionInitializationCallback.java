package com.eightsidedsquare.zine.client.gui;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;

public interface ItemSlotMouseActionInitializationCallback {
    Event<Callback> EVENT = EventFactory.create(Callback.class, EventFactory.Behavior.INVOKE_ALL);

    interface Context {
        void accept(ItemSlotMouseAction itemSlotMouseAction);

        SlotWidget widget();

        Slot slot();

        Minecraft minecraft();
    }

    @FunctionalInterface
    interface Callback {
        void addItemSlotMouseActions(Context ctx);
    }
}
