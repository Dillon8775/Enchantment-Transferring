package net.dillon.enchantmenttransferring.main;

import net.dillon.enchantmenttransferring.entity.ModBlockEntityTypes;
import net.dillon.enchantmenttransferring.event.ClientEvents;
import net.dillon.enchantmenttransferring.menu.ModMenus;
import net.dillon.enchantmenttransferring.render.EtRenderer;
import net.dillon.enchantmenttransferring.screen.EtScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;

public class EtClientInitializer implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientEvents.registerClientEvents();

        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?,?>>) BuiltInClientRegistries.MENU_SCREEN, ModMenus.ENCHANTMENT_TRANSFERRER, EtScreen::new);
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntityTypes.ENCHANTMENT_TRANSFERRER, EtRenderer::new);
    }
}