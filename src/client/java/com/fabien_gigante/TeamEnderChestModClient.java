package com.fabien_gigante;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.ChestMenu;

public class TeamEnderChestModClient implements ClientModInitializer {
	public static final String MOD_ID = "team-ender-chest";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	
	// Client-side mod entry point
	@Override
	public void onInitializeClient() {
		LOGGER.info("Team Ender Chest - Mod starting (client)...");
		MenuScreens.ScreenConstructor<ChestMenu, TeamEnderChestScreen> constructor = TeamEnderChestScreen::new;
		Registry.register(BuiltInClientRegistries.MENU_SCREEN,
			Identifier.fromNamespaceAndPath(MOD_ID, "ender_chest"), constructor);
	}
}