package com.shynieke.statues.client;

import com.mojang.serialization.MapCodec;
import com.shynieke.statues.Reference;
import com.shynieke.statues.Statues;
import com.shynieke.statues.blocks.tint.FishBlockTint;
import com.shynieke.statues.client.ber.StatueTableBER;
import com.shynieke.statues.client.model.PlayerStatueModel;
import com.shynieke.statues.client.property.StatueCompassAngle;
import com.shynieke.statues.client.render.PlayerBlockRenderer;
import com.shynieke.statues.client.render.PlayerSpecialRenderer;
import com.shynieke.statues.client.render.PlayerStatueRenderer;
import com.shynieke.statues.client.render.StatueBatRenderer;
import com.shynieke.statues.client.screen.ShulkerStatueScreen;
import com.shynieke.statues.client.screen.StatueTableScreen;
import com.shynieke.statues.recipe.StatuesRecipeCache;
import com.shynieke.statues.recipe.StatuesRecipes;
import com.shynieke.statues.registry.StatueBlockEntities;
import com.shynieke.statues.registry.StatueRegistry;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@EventBusSubscriber(Dist.CLIENT)
public class ClientHandler {
	public static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(Reference.MOD_ID);
	public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERS = DependentDeferredRegister.createEntityRenderers(Reference.MOD_ID);
	public static final DependentDeferredRegister.BlockEntityRenderers BLOCKENTITY_RENDERS = DependentDeferredRegister.createBlockEntityRenderers(Reference.MOD_ID);
	public static final DeferredRegister<MapCodec<? extends RangeSelectItemModelProperty>> RANGE_SELECT_ITEM_MODEL_PROPERTIES = DeferredRegister.create(ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, Reference.MOD_ID);
	public static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERER_TYPES = DeferredRegister.create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Reference.MOD_ID);

	public static final ModelLayerLocation PLAYER_STATUE = new ModelLayerLocation(Reference.modLoc("player_statue"), "player_statue");
	public static final ModelLayerLocation PLAYER_STATUE_SLIM = new ModelLayerLocation(Reference.modLoc("player_statue_slim"), "player_statue_slim");
	public static final List<UUID> SUPPORTER = new ArrayList<>();
	public static final List<UUID> TRANSLATORS = new ArrayList<>();


	@SubscribeEvent
	public static void doClientStuff(final FMLClientSetupEvent event) {
		new Thread(() -> {
			Statues.LOGGER.info("Loading Statues supporter data...");
			try {
				URL url = new URL("https://raw.githubusercontent.com/ShyNieke/StatuesMod/1.19.x/Supporters.txt");
				try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()))) {
					String s;
					while ((s = reader.readLine()) != null) {
						String[] split = s.split(" ", 2);
						if (split.length != 2) {
							Statues.LOGGER.error("Invalid entry {} will be ignored.", s);
							continue;
						}
						SupporterType type = SupporterType.valueOf(split[1]);
						switch (type) {
							case TRANSLATOR -> TRANSLATORS.add(UUID.fromString(split[0]));
							default -> SUPPORTER.add(UUID.fromString(split[0]));
						}
					}
					reader.close();
				} catch (IOException ex) {
					Statues.LOGGER.error("Exception loading supporter data!");
					Statues.LOGGER.trace("Trace", ex);
				}
			} catch (Exception k) {
				//not possible
			}
			Statues.LOGGER.info("Loaded {} supporters.", SUPPORTER.size());
			Statues.LOGGER.info("Loaded {} translators.", TRANSLATORS.size());
		}, "Statues Perks Data Loader").start();

		if (ModList.get().isLoaded("curios")) {
			com.shynieke.statues.compat.curios.client.StatueCurioRenderer.setupRenderer();
		}
	}

	@SubscribeEvent
	public static void onRecipeReceived(RecipesReceivedEvent event) {
		StatuesRecipeCache.UPGRADE_RECIPES.clear();
		StatuesRecipeCache.UPGRADE_RECIPES.addAll(event.getRecipeMap().byType(StatuesRecipes.UPGRADE_RECIPE.get()));

		StatuesRecipeCache.LOOT_RECIPES.clear();
		StatuesRecipeCache.LOOT_RECIPES.addAll(event.getRecipeMap().byType(StatuesRecipes.LOOT_RECIPE.get()));
	}

	private static final DeferredHolder<?, ?> STATUE_COMPASS_ANGLE = RANGE_SELECT_ITEM_MODEL_PROPERTIES.register(
			"statue_compass_angle", () -> StatueCompassAngle.MAP_CODEC
	);

	private static final DeferredHolder<?, ?> STATUE_TABLE_MENU = MENU_SCREENS.registerScreen(StatueRegistry.STATUE_TABLE_MENU, StatueTableScreen::new);
	private static final DeferredHolder<?, ?> SHULKER_STATUE_MENU = MENU_SCREENS.registerScreen(StatueRegistry.SHULKER_STATUE_MENU, ShulkerStatueScreen::new);

	private static final DeferredHolder<?, ?> PLAYER_BE = BLOCKENTITY_RENDERS.registerRenderer(StatueBlockEntities.PLAYER, PlayerBlockRenderer::new);
	private static final DeferredHolder<?, ?> STATUE_TABLE = BLOCKENTITY_RENDERS.registerRenderer(StatueBlockEntities.STATUE_TABLE, StatueTableBER::new);

	private static final DeferredHolder<?, ?> PLAYER_STATUE_ENTITY = ENTITY_RENDERS.registerRenderer(StatueRegistry.PLAYER_STATUE_ENTITY, PlayerStatueRenderer::new);
	private static final DeferredHolder<?, ?> STATUE_BAT = ENTITY_RENDERS.registerRenderer(StatueRegistry.STATUE_BAT, StatueBatRenderer::new);

	private static final DeferredHolder<?, ?> PLAYER_SPECIAL_MODEL_RENDERER = SPECIAL_MODEL_RENDERER_TYPES.register("player", () -> PlayerSpecialRenderer.Unbaked.MAP_CODEC);

	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(PLAYER_STATUE, () -> LayerDefinition.create(PlayerStatueModel.createStatueMesh(CubeDeformation.NONE, false), 64, 64));
		event.registerLayerDefinition(PLAYER_STATUE_SLIM, () -> LayerDefinition.create(PlayerStatueModel.createStatueMesh(CubeDeformation.NONE, true), 64, 64));
	}

	@SubscribeEvent
	public static void registerBlockColors(final RegisterColorHandlersEvent.BlockTintSources event) {
		event.register(List.of(new FishBlockTint()), StatueRegistry.TROPICAL_FISH_B.get(), StatueRegistry.TROPICAL_FISH_BB.get(), StatueRegistry.TROPICAL_FISH_BE.get(),
				StatueRegistry.TROPICAL_FISH_BM.get(), StatueRegistry.TROPICAL_FISH_BMB.get(), StatueRegistry.TROPICAL_FISH_BMS.get(),
				StatueRegistry.TROPICAL_FISH_E.get(), StatueRegistry.TROPICAL_FISH_ES.get(), StatueRegistry.TROPICAL_FISH_HB.get(),
				StatueRegistry.TROPICAL_FISH_SB.get(), StatueRegistry.TROPICAL_FISH_SD.get(), StatueRegistry.TROPICAL_FISH_SS.get());
	}
}
