package com.eightsidedsquare.zine.client.registry;

import com.eightsidedsquare.zine.client.atlas.gradient.Gradient;
import com.eightsidedsquare.zine.common.registry.holder.BlockEntityTypeHolder;
import com.eightsidedsquare.zine.common.registry.holder.EntityTypeHolder;
import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.client.model.loading.v1.CustomUnbakedBlockStateModel;
import net.fabricmc.fabric.api.client.model.loading.v1.ExtraModelKey;
import net.fabricmc.fabric.api.client.model.loading.v1.UnbakedModelDeserializer;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.function.BiConsumer;

public interface ClientRegistryHelper {
    /**
     * Creates an instance of the default implementation of {@link ClientRegistryHelper}.
     */
    static ClientRegistryHelper create(String namespace) {
        return new ClientRegistryHelperImpl(namespace);
    }

    /**
     * @param name the Identifier's path
     * @return an {@link Identifier} with the {@link ClientRegistryHelper}'s namespace
     */
    Identifier id(String name);

    /**
     * Registers a value to a given registry callback
     * @param name the path of the registered value's identifier
     * @param value the value to register
     * @param registryCallback the registry callback, usually a method reference that accepts an identifier and value
     * @return the registered value
     */
    default <T> T register(String name, T value, BiConsumer<Identifier, T> registryCallback) {
        registryCallback.accept(this.id(name), value);
        return value;
    }

    /**
     * Registers a value to the given registry.
     * @param registry the static registry to register {@code value} to
     * @param name the path of the registered value's identifier
     * @param value the value to register
     * @return {@code value}, now registered
     */
    default <T, V extends T> V register(Registry<T> registry, String name, V value) {
        return Registry.register(registry, this.id(name), value);
    }

    /**
     * @param name the name of the sprite source
     * @param codec the holder of the sprite source
     * @return the registered sprite source holder
     */
    default <T extends SpriteSource> MapCodec<T> spriteSource(String name, MapCodec<T> codec) {
        return this.register(BuiltInClientRegistries.SPRITE_SOURCE_TYPE, name, codec);
    }

    /**
     * @param name the name of the block state model
     * @param codec the holder of the block state model
     * @return the registered block state model holder
     */
    default <T extends CustomUnbakedBlockStateModel> MapCodec<T> blockStateModel(String name, MapCodec<T> codec) {
        return this.register(name, codec, CustomUnbakedBlockStateModel::register);
    }

    /**
     * @param name the name of the conditional property
     * @param codec the holder of the conditional property
     * @return the registered conditional property holder
     */
    default <T extends ConditionalItemModelProperty> MapCodec<T> conditionalProperty(String name, MapCodec<T> codec) {
        return this.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, name, codec);
    }

    /**
     * @param name the name of the debug screen entry
     * @param debugScreenEntry the debug screen entry
     * @return the registered debug screen entry
     * @param <T> the type of the debug screen entry
     */
    default <T extends DebugScreenEntry> T debugScreenEntry(String name, T debugScreenEntry) {
        return this.register(BuiltInClientRegistries.DEBUG_SCREEN_ENTRY, name, debugScreenEntry);
    }

    /**
     * @param name the name of the extra model key
     * @return an {@link ExtraModelKey} with the {@link ClientRegistryHelper}'s namespace
     * @param <T> type of the extra model
     */
    default <T> ExtraModelKey<T> extraModelKey(String name) {
        return ExtraModelKey.create(() -> this.id(name).toString());
    }

    /**
     * @param name the name of the gradient
     * @param codec the holder of the gradient
     * @return the registered gradient holder
     */
    default <T extends Gradient> MapCodec<T> gradient(String name, MapCodec<T> codec) {
        return this.register(name, codec, Gradient.ID_MAPPER::put);
    }

    /**
     * @param name the name of the item model
     * @param codec the holder of the item model
     * @return the registered item model holder
     */
    default <T extends ItemModel.Unbaked> MapCodec<T> itemModel(String name, MapCodec<T> codec) {
        return this.register(BuiltInClientRegistries.ITEM_MODEL_TYPE, name, codec);
    }

    /**
     * @param name the name of the entity model layer
     * @param type the sub-name or type of the entity model layer
     * @return the instantiated entity model layer
     */
    default ModelLayerLocation modelLayer(String name, String type) {
        return new ModelLayerLocation(this.id(name), type);
    }

    /**
     * @param name the name of the entity model layer
     * @return the instantiated entity model layer
     */
    default ModelLayerLocation modelLayer(String name) {
        return this.modelLayer(name, "main");
    }

    /**
     * @param name the name of the range select property
     * @param codec the holder of the range select property
     * @return the registered range select property holder
     */
    default <T extends RangeSelectItemModelProperty> MapCodec<T> rangeSelectProperty(String name, MapCodec<T> codec) {
        return this.register(BuiltInClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, name, codec);
    }

    /**
     * @param name the name of the select property
     * @param type the type of the select property
     * @return the registered select property type
     */
    default <P extends SelectItemModelProperty<T>, T> SelectItemModelProperty.Type<P, T> selectProperty(String name, SelectItemModelProperty.Type<P, T> type) {
        return this.register(BuiltInClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, name, type);
    }

    /**
     * @param name the name of the unbaked special model renderer
     * @param codec the holder of the unbaked special model renderer
     * @return the registered unbaked special model renderer holder
     */
    default <T extends SpecialModelRenderer.Unbaked<?>> MapCodec<T> specialModel(String name, MapCodec<T> codec) {
        return this.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, name, codec);
    }

    /**
     * @param name the name of the tint source
     * @param codec the holder of the tint source
     * @return the registered tint source holder
     */
    default <T extends ItemTintSource> MapCodec<T> tintSource(String name, MapCodec<T> codec) {
        return this.register(BuiltInClientRegistries.ITEM_TINT_SOURCE_TYPE, name, codec);
    }

    /**
     * @param name the name of the unbaked model deserializer
     * @param deserializer the unbaked model deserializer to register
     * @return the registered unbaked model deserializer
     */
    default <T extends UnbakedModelDeserializer> T modelDeserializer(String name, T deserializer) {
        return this.register(name, deserializer, UnbakedModelDeserializer::register);
    }

    /**
     * @param type the block entity type holder
     * @param renderer the block entity renderer provider
     * @param <T> the type of block entity
     */
    default <T extends BlockEntity> void blockEntityRenderer(BlockEntityTypeHolder<T> type, BlockEntityRendererProvider<T, ?> renderer) {
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, type.type(), renderer);
    }

    /**
     * @param type the entity type holder
     * @param renderer the entity renderer provider
     * @param <T> the type of entity
     */
    default <T extends Entity> void entityRenderer(EntityTypeHolder<T> type, EntityRendererProvider<T> renderer) {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, type.type(), renderer);
    }

    /**
     * @param type the menu type
     * @param factory the menu screen constructor
     * @param <M> the type of menu
     */
    default <M extends AbstractContainerMenu> void menuScreen(MenuType<? extends M> type, MenuScreens.ScreenConstructor<M, ?> factory) {
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN, type, factory);
    }
}
