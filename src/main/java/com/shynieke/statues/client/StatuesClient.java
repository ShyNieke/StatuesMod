package com.shynieke.statues.client;

import com.shynieke.statues.Reference;
import com.shynieke.statues.config.StatuesConfig;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Reference.MOD_ID, dist = Dist.CLIENT)
public class StatuesClient {
	public StatuesClient(IEventBus eventBus, ModContainer container) {
		container.registerConfig(ModConfig.Type.CLIENT, StatuesConfig.clientSpec);
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

		ClientHandler.MENU_SCREENS.register(eventBus);
		ClientHandler.ENTITY_RENDERS.register(eventBus);
		ClientHandler.BLOCKENTITY_RENDERS.register(eventBus);
		ClientHandler.RANGE_SELECT_ITEM_MODEL_PROPERTIES.register(eventBus);
		ClientHandler.SPECIAL_MODEL_RENDERER_TYPES.register(eventBus);
	}
}
