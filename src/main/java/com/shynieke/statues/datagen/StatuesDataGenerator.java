package com.shynieke.statues.datagen;

import com.shynieke.statues.datagen.client.StatueLanguageProvider;
import com.shynieke.statues.datagen.client.StatueModelProvider;
import com.shynieke.statues.datagen.client.StatueSoundProvider;
import com.shynieke.statues.datagen.server.StatueAdvancementProvider;
import com.shynieke.statues.datagen.server.StatueBiomeModifiers;
import com.shynieke.statues.datagen.server.StatueBiomeTagProvider;
import com.shynieke.statues.datagen.server.StatueBlockTagProvider;
import com.shynieke.statues.datagen.server.StatueGLMProvider;
import com.shynieke.statues.datagen.server.StatueItemTagProvider;
import com.shynieke.statues.datagen.server.StatueLootProvider;
import com.shynieke.statues.datagen.server.StatueRecipeProvider;
import com.shynieke.statues.datagen.server.StatueVillagerTradesTagProvider;
import com.shynieke.statues.handlers.TraderHandler;
import com.shynieke.statues.registry.StatueJukeboxSongs;
import com.shynieke.statues.registry.StatuePatterns;
import com.shynieke.statues.registry.StatueTrims;
import com.shynieke.statues.registry.StatuesIntProviders;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber
public class StatuesDataGenerator {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.recipe(StatueRecipeProvider::new);
		event.lootTable(
				new LootTableProvider.SubProviderEntry(StatueLootProvider.StatueBlocks::new, LootContextParamSets.BLOCK),
				new LootTableProvider.SubProviderEntry(StatueLootProvider.StatueEntities::new, LootContextParamSets.ENTITY)
		);
		event.advancement(StatueAdvancementProvider.StatueAdvancementGenerator::new);

		event.add(Registries.TRIM_PATTERN, StatueTrims::bootstrap);
		event.add(Registries.JUKEBOX_SONG, StatueJukeboxSongs::bootstrap);
		event.add(Registries.VILLAGER_TRADE, TraderHandler::bootstrap);
		event.add(Registries.DECORATED_POT_PATTERN, StatuePatterns::bootstrap);
		event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, StatueBiomeModifiers::bootstrap);
		event.add(Registries.CONTEXT_INT_PROVIDER, StatuesIntProviders::bootstrap);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.addProvider(StatueLanguageProvider::new);
		event.addProvider(StatueSoundProvider::new);
		event.addProvider(StatueModelProvider::new);

		event.addProvider(StatueBlockTagProvider::new);
		event.addProvider(StatueItemTagProvider::new);
		event.addProvider(StatueBiomeTagProvider::new);
		event.addProvider(StatueVillagerTradesTagProvider::new);
		event.addProvider(StatueGLMProvider::new);

//		event.addProvider(StatuePatchouliProvider::new);
//		event.addProvider(StatueCurioProvider::new);
	}
}
