package com.eightsidedsquare.zinetest.datagen;

import com.eightsidedsquare.zine.common.item.useaction.ConstantUse;
import com.eightsidedsquare.zine.core.ZineRegistries;
import com.eightsidedsquare.zinetest.core.Testmod;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimPattern;

public class TestmodDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(TestmodSoundListProvider::new);
        pack.addProvider(TestmodRecipeProvider.Provider::new);
        pack.addProvider(TestmodItemTagProvider::new);
        pack.addProvider(TestmodDynamicProvider::new);
        pack.addProvider(TestmodModelProvider::new);
        pack.addProvider(TestmodMaterialMappingProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.TRIM_MATERIAL, context -> {
            context.register(Testmod.TOURMALINE_TRIM_MATERIAL, new TrimMaterial(
                    Testmod.TOURMALINE_TRIM_MATERIAL.identifier().withPrefix("trim/"),
                    Component.literal("Tourmaline").withStyle(Style.EMPTY.withColor(0x71f3bb))
            ));
            context.register(Testmod.OBSIDIAN_TRIM_MATERIAL, new TrimMaterial(
                    Testmod.OBSIDIAN_TRIM_MATERIAL.identifier().withPrefix("trim/"),
                    Component.literal("Obsidian").withStyle(Style.EMPTY.withColor(0x3b2754))
            ));
        });
        registryBuilder.add(Registries.TRIM_PATTERN, context -> {
            context.register(Testmod.CHECKERED_TRIM_PATTERN, new TrimPattern(
                    Testmod.CHECKERED_TRIM_PATTERN.identifier(),
                    Component.literal("Checkered Armor Trim"),
                    false
            ));
        });
        registryBuilder.add(ZineRegistries.ITEM_USE_ACTION, context -> {
            context.register(
                    ResourceKey.create(ZineRegistries.ITEM_USE_ACTION, Testmod.id("test")),
                    new ConstantUse(InteractionResult.SUCCESS)
            );
        });
    }
}
