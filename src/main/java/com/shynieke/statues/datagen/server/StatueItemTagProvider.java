package com.shynieke.statues.datagen.server;

import com.shynieke.statues.registry.StatueRegistry;
import com.shynieke.statues.registry.StatueTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.concurrent.CompletableFuture;

public class StatueItemTagProvider extends ItemTagsProvider {

	public StatueItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider);
	}

	@Override
	public void addTags(HolderLookup.Provider lookupProvider) {
		this.tag(StatueTags.UPGRADEABLE_STATUES).add(
				key(StatueRegistry.ANGRY_BEE_STATUE),
				key(StatueRegistry.BABY_ZOMBIE_STATUE), key(StatueRegistry.BEE_STATUE),
				key(StatueRegistry.TRANS_BEE_STATUE), key(StatueRegistry.BLAZE_STATUE),
				key(StatueRegistry.BROWN_MOOSHROOM_STATUE), key(StatueRegistry.CAMPFIRE_STATUE),
				key(StatueRegistry.CAT_BLACK_STATUE), key(StatueRegistry.CAT_BRITISH_SHORTHAIR_STATUE),
				key(StatueRegistry.CAT_CALICO_STATUE), key(StatueRegistry.CAT_JELLIE_STATUE),
				key(StatueRegistry.CAT_PERSIAN_STATUE), key(StatueRegistry.CAT_RAGDOLL_STATUE),
				key(StatueRegistry.CAT_RED_STATUE), key(StatueRegistry.CAT_SIAMESE_STATUE),
				key(StatueRegistry.CAT_TABBY_STATUE), key(StatueRegistry.CAT_TUXEDO_STATUE),
				key(StatueRegistry.CAT_WHITE_STATUE), key(StatueRegistry.CHICKEN_JOCKEY_STATUE),
				key(StatueRegistry.CHICKEN_STATUE), key(StatueRegistry.COD_STATUE),
				key(StatueRegistry.COW_STATUE), key(StatueRegistry.CREEPER_STATUE),
				key(StatueRegistry.DOLPHIN_STATUE), key(StatueRegistry.DROWNED_STATUE),
				key(StatueRegistry.ELDER_GUARDIAN_STATUE), key(StatueRegistry.ENDERMAN_STATUE),
				key(StatueRegistry.ENDERMITE_STATUE), key(StatueRegistry.EVOKER_STATUE),
				key(StatueRegistry.FLOOD_STATUE), key(StatueRegistry.FOX_SNOW_STATUE),
				key(StatueRegistry.FOX_STATUE), key(StatueRegistry.GHAST_STATUE),
				key(StatueRegistry.GUARDIAN_STATUE), key(StatueRegistry.HUSK_STATUE),
				key(StatueRegistry.KING_CLUCK_STATUE), key(StatueRegistry.MAGMA_STATUE),
				key(StatueRegistry.MOOSHROOM_STATUE), key(StatueRegistry.PANDA_ANGRY_STATUE),
				key(StatueRegistry.PANDA_BROWN_STATUE), key(StatueRegistry.PANDA_LAZY_STATUE),
				key(StatueRegistry.PANDA_NORMAL_STATUE), key(StatueRegistry.PANDA_PLAYFUL_STATUE),
				key(StatueRegistry.PANDA_WEAK_STATUE), key(StatueRegistry.PANDA_WORRIED_STATUE),
				key(StatueRegistry.PIG_STATUE), key(StatueRegistry.PILLAGER_STATUE),
				key(StatueRegistry.PUFFERFISH_MEDIUM_STATUE), key(StatueRegistry.PUFFERFISH_SMALL_STATUE),
				key(StatueRegistry.PUFFERFISH_STATUE), key(StatueRegistry.RABBIT_BR_STATUE),
				key(StatueRegistry.RABBIT_BS_STATUE), key(StatueRegistry.RABBIT_BW_STATUE),
				key(StatueRegistry.RABBIT_GO_STATUE), key(StatueRegistry.RABBIT_WH_STATUE),
				key(StatueRegistry.RABBIT_WS_STATUE), key(StatueRegistry.RAVAGER_STATUE),
				key(StatueRegistry.SALMON_STATUE), key(StatueRegistry.SHEEP_SHAVEN_STATUE),
				key(StatueRegistry.SHEEP_STATUE_BLACK), key(StatueRegistry.SHEEP_STATUE_BLUE),
				key(StatueRegistry.SHEEP_STATUE_BROWN), key(StatueRegistry.SHEEP_STATUE_CYAN),
				key(StatueRegistry.SHEEP_STATUE_GRAY), key(StatueRegistry.SHEEP_STATUE_GREEN),
				key(StatueRegistry.SHEEP_STATUE_LIGHT_BLUE), key(StatueRegistry.SHEEP_STATUE_LIGHT_GRAY),
				key(StatueRegistry.SHEEP_STATUE_LIME), key(StatueRegistry.SHEEP_STATUE_MAGENTA),
				key(StatueRegistry.SHEEP_STATUE_ORANGE), key(StatueRegistry.SHEEP_STATUE_PINK),
				key(StatueRegistry.SHEEP_STATUE_PURPLE), key(StatueRegistry.SHEEP_STATUE_RED),
				key(StatueRegistry.SHEEP_STATUE_WHITE), key(StatueRegistry.SHEEP_STATUE_YELLOW),
				key(StatueRegistry.SHULKER_STATUE), key(StatueRegistry.SLIME_STATUE),
				key(StatueRegistry.SNOW_GOLEM_STATUE), key(StatueRegistry.SPIDER_STATUE),
				key(StatueRegistry.SQUID_STATUE), key(StatueRegistry.TROPICAL_FISH_B),
				key(StatueRegistry.TROPICAL_FISH_BB), key(StatueRegistry.TROPICAL_FISH_BE),
				key(StatueRegistry.TROPICAL_FISH_BM), key(StatueRegistry.TROPICAL_FISH_BMB),
				key(StatueRegistry.TROPICAL_FISH_BMS), key(StatueRegistry.TROPICAL_FISH_E),
				key(StatueRegistry.TROPICAL_FISH_ES), key(StatueRegistry.TROPICAL_FISH_HB),
				key(StatueRegistry.TROPICAL_FISH_SB), key(StatueRegistry.TROPICAL_FISH_SD),
				key(StatueRegistry.TROPICAL_FISH_SS), key(StatueRegistry.TURTLE_STATUE),
				key(StatueRegistry.VILLAGER_BR_STATUE), key(StatueRegistry.VILLAGER_GR_STATUE),
				key(StatueRegistry.VILLAGER_PU_STATUE), key(StatueRegistry.VILLAGER_WH_STATUE),
				key(StatueRegistry.VINDICATOR_STATUE), key(StatueRegistry.WASTELAND_STATUE),
				key(StatueRegistry.WITCH_STATUE), key(StatueRegistry.ZOMBIE_STATUE),
				key(StatueRegistry.ALLAY_STATUE), key(StatueRegistry.AXOLOTL_LUCY_STATUE),
				key(StatueRegistry.AXOLOTL_WILD_STATUE), key(StatueRegistry.AXOLOTL_GOLD_STATUE),
				key(StatueRegistry.AXOLOTL_CYAN_STATUE), key(StatueRegistry.AXOLOTL_BLUE_STATUE),
				key(StatueRegistry.FROG_TEMPERATE_STATUE), key(StatueRegistry.FROG_WARM_STATUE),
				key(StatueRegistry.FROG_COLD_STATUE), key(StatueRegistry.WARDEN_STATUE),
				key(StatueRegistry.ENDERMITE_STATUE), key(StatueRegistry.TADPOLE_STATUE),
				key(StatueRegistry.ZOMBIFIED_PIGLIN_STATUE)
		);

		this.tag(StatueTags.LOOTABLE_STATUES).add(key(StatueRegistry.ANGRY_BEE_STATUE),
				key(StatueRegistry.BABY_ZOMBIE_STATUE), key(StatueRegistry.BEE_STATUE),
				key(StatueRegistry.TRANS_BEE_STATUE), key(StatueRegistry.BLAZE_STATUE),
				key(StatueRegistry.BROWN_MOOSHROOM_STATUE), key(StatueRegistry.CAMPFIRE_STATUE),
				key(StatueRegistry.CAT_BLACK_STATUE), key(StatueRegistry.CAT_BRITISH_SHORTHAIR_STATUE),
				key(StatueRegistry.CAT_CALICO_STATUE), key(StatueRegistry.CAT_JELLIE_STATUE),
				key(StatueRegistry.CAT_PERSIAN_STATUE), key(StatueRegistry.CAT_RAGDOLL_STATUE),
				key(StatueRegistry.CAT_RED_STATUE), key(StatueRegistry.CAT_SIAMESE_STATUE),
				key(StatueRegistry.CAT_TABBY_STATUE), key(StatueRegistry.CAT_TUXEDO_STATUE),
				key(StatueRegistry.CAT_WHITE_STATUE), key(StatueRegistry.CHICKEN_JOCKEY_STATUE),
				key(StatueRegistry.CHICKEN_STATUE), key(StatueRegistry.COD_STATUE),
				key(StatueRegistry.COW_STATUE), key(StatueRegistry.CREEPER_STATUE),
				key(StatueRegistry.DOLPHIN_STATUE), key(StatueRegistry.DROWNED_STATUE),
				key(StatueRegistry.ELDER_GUARDIAN_STATUE), key(StatueRegistry.ENDERMAN_STATUE),
				key(StatueRegistry.ENDERMITE_STATUE), key(StatueRegistry.EVOKER_STATUE),
				key(StatueRegistry.FLOOD_STATUE), key(StatueRegistry.FOX_SNOW_STATUE),
				key(StatueRegistry.FOX_STATUE), key(StatueRegistry.GHAST_STATUE),
				key(StatueRegistry.GUARDIAN_STATUE), key(StatueRegistry.HUSK_STATUE),
				key(StatueRegistry.KING_CLUCK_STATUE), key(StatueRegistry.MAGMA_STATUE),
				key(StatueRegistry.MOOSHROOM_STATUE), key(StatueRegistry.PANDA_ANGRY_STATUE),
				key(StatueRegistry.PANDA_BROWN_STATUE), key(StatueRegistry.PANDA_LAZY_STATUE),
				key(StatueRegistry.PANDA_NORMAL_STATUE), key(StatueRegistry.PANDA_PLAYFUL_STATUE),
				key(StatueRegistry.PANDA_WEAK_STATUE), key(StatueRegistry.PANDA_WORRIED_STATUE),
				key(StatueRegistry.PIG_STATUE), key(StatueRegistry.PILLAGER_STATUE),
				key(StatueRegistry.PUFFERFISH_MEDIUM_STATUE), key(StatueRegistry.PUFFERFISH_SMALL_STATUE),
				key(StatueRegistry.PUFFERFISH_STATUE), key(StatueRegistry.RABBIT_BR_STATUE),
				key(StatueRegistry.RABBIT_BS_STATUE), key(StatueRegistry.RABBIT_BW_STATUE),
				key(StatueRegistry.RABBIT_GO_STATUE), key(StatueRegistry.RABBIT_WH_STATUE),
				key(StatueRegistry.RABBIT_WS_STATUE), key(StatueRegistry.RAVAGER_STATUE),
				key(StatueRegistry.SALMON_STATUE), key(StatueRegistry.SHEEP_SHAVEN_STATUE),
				key(StatueRegistry.SHEEP_STATUE_BLACK), key(StatueRegistry.SHEEP_STATUE_BLUE),
				key(StatueRegistry.SHEEP_STATUE_BROWN), key(StatueRegistry.SHEEP_STATUE_CYAN),
				key(StatueRegistry.SHEEP_STATUE_GRAY), key(StatueRegistry.SHEEP_STATUE_GREEN),
				key(StatueRegistry.SHEEP_STATUE_LIGHT_BLUE), key(StatueRegistry.SHEEP_STATUE_LIGHT_GRAY),
				key(StatueRegistry.SHEEP_STATUE_LIME), key(StatueRegistry.SHEEP_STATUE_MAGENTA),
				key(StatueRegistry.SHEEP_STATUE_ORANGE), key(StatueRegistry.SHEEP_STATUE_PINK),
				key(StatueRegistry.SHEEP_STATUE_PURPLE), key(StatueRegistry.SHEEP_STATUE_RED),
				key(StatueRegistry.SHEEP_STATUE_WHITE), key(StatueRegistry.SHEEP_STATUE_YELLOW),
				key(StatueRegistry.SHULKER_STATUE), key(StatueRegistry.SLIME_STATUE),
				key(StatueRegistry.SNOW_GOLEM_STATUE), key(StatueRegistry.SPIDER_STATUE),
				key(StatueRegistry.SQUID_STATUE), key(StatueRegistry.TROPICAL_FISH_B),
				key(StatueRegistry.TROPICAL_FISH_BB), key(StatueRegistry.TROPICAL_FISH_BE),
				key(StatueRegistry.TROPICAL_FISH_BM), key(StatueRegistry.TROPICAL_FISH_BMB),
				key(StatueRegistry.TROPICAL_FISH_BMS), key(StatueRegistry.TROPICAL_FISH_E),
				key(StatueRegistry.TROPICAL_FISH_ES), key(StatueRegistry.TROPICAL_FISH_HB),
				key(StatueRegistry.TROPICAL_FISH_SB), key(StatueRegistry.TROPICAL_FISH_SD),
				key(StatueRegistry.TROPICAL_FISH_SS), key(StatueRegistry.TURTLE_STATUE),
				key(StatueRegistry.VILLAGER_BR_STATUE), key(StatueRegistry.VILLAGER_GR_STATUE),
				key(StatueRegistry.VILLAGER_PU_STATUE), key(StatueRegistry.VILLAGER_WH_STATUE),
				key(StatueRegistry.VINDICATOR_STATUE), key(StatueRegistry.WASTELAND_STATUE),
				key(StatueRegistry.WITCH_STATUE), key(StatueRegistry.ZOMBIE_STATUE),
				key(StatueRegistry.ALLAY_STATUE), key(StatueRegistry.AXOLOTL_LUCY_STATUE),
				key(StatueRegistry.AXOLOTL_WILD_STATUE), key(StatueRegistry.AXOLOTL_GOLD_STATUE),
				key(StatueRegistry.AXOLOTL_CYAN_STATUE), key(StatueRegistry.AXOLOTL_BLUE_STATUE),
				key(StatueRegistry.FROG_TEMPERATE_STATUE), key(StatueRegistry.FROG_WARM_STATUE),
				key(StatueRegistry.FROG_COLD_STATUE), key(StatueRegistry.WARDEN_STATUE),
				key(StatueRegistry.ZOMBIFIED_PIGLIN_STATUE));

		this.tag(StatueTags.STATUE_INTERACTABLE).add(key(StatueRegistry.FLOOD_STATUE), key(StatueRegistry.MOOSHROOM_STATUE),
				key(StatueRegistry.BROWN_MOOSHROOM_STATUE), key(StatueRegistry.COW_STATUE), key(StatueRegistry.SPIDER_STATUE),
				key(StatueRegistry.SHULKER_STATUE));

		// Used to use copy() but don't know how to do that now...
		this.tag(StatueTags.STATUES_ITEMS).add(key(StatueRegistry.ANGRY_BEE_STATUE), key(StatueRegistry.BABY_ZOMBIE_STATUE), key(StatueRegistry.BEE_STATUE), key(StatueRegistry.TRANS_BEE_STATUE), key(StatueRegistry.BLAZE_STATUE),
				key(StatueRegistry.BROWN_MOOSHROOM_STATUE), key(StatueRegistry.CAMPFIRE_STATUE), key(StatueRegistry.CAT_BLACK_STATUE), key(StatueRegistry.CAT_BRITISH_SHORTHAIR_STATUE), key(StatueRegistry.CAT_CALICO_STATUE),
				key(StatueRegistry.CAT_JELLIE_STATUE), key(StatueRegistry.CAT_PERSIAN_STATUE), key(StatueRegistry.CAT_RAGDOLL_STATUE), key(StatueRegistry.CAT_RED_STATUE), key(StatueRegistry.CAT_SIAMESE_STATUE), key(StatueRegistry.CAT_TABBY_STATUE),
				key(StatueRegistry.CAT_TUXEDO_STATUE), key(StatueRegistry.CAT_WHITE_STATUE), key(StatueRegistry.CHICKEN_JOCKEY_STATUE), key(StatueRegistry.CHICKEN_STATUE), key(StatueRegistry.COD_STATUE), key(StatueRegistry.COW_STATUE),
				key(StatueRegistry.CREEPER_STATUE), key(StatueRegistry.DETECTIVE_PLATYPUS), key(StatueRegistry.DOLPHIN_STATUE), key(StatueRegistry.DROWNED_STATUE), key(StatueRegistry.ELDER_GUARDIAN_STATUE), key(StatueRegistry.ENDERMAN_STATUE),
				key(StatueRegistry.ENDERMITE_STATUE), key(StatueRegistry.EVOKER_STATUE), key(StatueRegistry.FLOOD_STATUE), key(StatueRegistry.FOX_SNOW_STATUE), key(StatueRegistry.FOX_STATUE), key(StatueRegistry.GHAST_STATUE), key(StatueRegistry.GUARDIAN_STATUE),
				key(StatueRegistry.HUSK_STATUE), key(StatueRegistry.INFO_STATUE), key(StatueRegistry.KING_CLUCK_STATUE), key(StatueRegistry.MAGMA_STATUE), key(StatueRegistry.MOOSHROOM_STATUE), key(StatueRegistry.PANDA_ANGRY_STATUE),
				key(StatueRegistry.PANDA_BROWN_STATUE), key(StatueRegistry.PANDA_LAZY_STATUE), key(StatueRegistry.PANDA_NORMAL_STATUE), key(StatueRegistry.PANDA_PLAYFUL_STATUE), key(StatueRegistry.PANDA_WEAK_STATUE),
				key(StatueRegistry.PANDA_WORRIED_STATUE), key(StatueRegistry.PIG_STATUE), key(StatueRegistry.PILLAGER_STATUE), key(StatueRegistry.PLAYER_STATUE), key(StatueRegistry.PUFFERFISH_MEDIUM_STATUE),
				key(StatueRegistry.PUFFERFISH_SMALL_STATUE), key(StatueRegistry.PUFFERFISH_STATUE), key(StatueRegistry.RABBIT_BR_STATUE), key(StatueRegistry.RABBIT_BS_STATUE), key(StatueRegistry.RABBIT_BW_STATUE),
				key(StatueRegistry.RABBIT_GO_STATUE), key(StatueRegistry.RABBIT_WH_STATUE), key(StatueRegistry.RABBIT_WS_STATUE), key(StatueRegistry.RAVAGER_STATUE), key(StatueRegistry.SALMON_STATUE), key(StatueRegistry.SHEEP_SHAVEN_STATUE),
				key(StatueRegistry.SHEEP_STATUE_BLACK), key(StatueRegistry.SHEEP_STATUE_BLUE), key(StatueRegistry.SHEEP_STATUE_BROWN), key(StatueRegistry.SHEEP_STATUE_CYAN), key(StatueRegistry.SHEEP_STATUE_GRAY), key(StatueRegistry.SHEEP_STATUE_GREEN),
				key(StatueRegistry.SHEEP_STATUE_LIGHT_BLUE), key(StatueRegistry.SHEEP_STATUE_LIGHT_GRAY), key(StatueRegistry.SHEEP_STATUE_LIME), key(StatueRegistry.SHEEP_STATUE_MAGENTA), key(StatueRegistry.SHEEP_STATUE_ORANGE),
				key(StatueRegistry.SHEEP_STATUE_PINK), key(StatueRegistry.SHEEP_STATUE_PURPLE), key(StatueRegistry.SHEEP_STATUE_RED), key(StatueRegistry.SHEEP_STATUE_WHITE), key(StatueRegistry.SHEEP_STATUE_YELLOW), key(StatueRegistry.SHULKER_STATUE),
				key(StatueRegistry.SLIME_STATUE), key(StatueRegistry.SNOW_GOLEM_STATUE), key(StatueRegistry.SPIDER_STATUE), key(StatueRegistry.SQUID_STATUE), key(StatueRegistry.TOTEM_OF_UNDYING_STATUE), key(StatueRegistry.TROPICAL_FISH_B),
				key(StatueRegistry.TROPICAL_FISH_BB), key(StatueRegistry.TROPICAL_FISH_BE), key(StatueRegistry.TROPICAL_FISH_BM), key(StatueRegistry.TROPICAL_FISH_BMB), key(StatueRegistry.TROPICAL_FISH_BMS), key(StatueRegistry.TROPICAL_FISH_E),
				key(StatueRegistry.TROPICAL_FISH_ES), key(StatueRegistry.TROPICAL_FISH_HB), key(StatueRegistry.TROPICAL_FISH_SB), key(StatueRegistry.TROPICAL_FISH_SD), key(StatueRegistry.TROPICAL_FISH_SS), key(StatueRegistry.TURTLE_STATUE),
				key(StatueRegistry.VILLAGER_BR_STATUE), key(StatueRegistry.VILLAGER_GR_STATUE), key(StatueRegistry.VILLAGER_PU_STATUE), key(StatueRegistry.VILLAGER_WH_STATUE), key(StatueRegistry.VINDICATOR_STATUE), key(StatueRegistry.WASTELAND_STATUE),
				key(StatueRegistry.WITCH_STATUE), key(StatueRegistry.ZOMBIE_STATUE), key(StatueRegistry.BUMBO_STATUE), key(StatueRegistry.TROPIBEE), key(StatueRegistry.EAGLE_RAY), key(StatueRegistry.SLABFISH), key(StatueRegistry.AZZARO),
				key(StatueRegistry.ALLAY_STATUE), key(StatueRegistry.AXOLOTL_LUCY_STATUE), key(StatueRegistry.AXOLOTL_WILD_STATUE), key(StatueRegistry.AXOLOTL_GOLD_STATUE), key(StatueRegistry.AXOLOTL_CYAN_STATUE), key(StatueRegistry.AXOLOTL_BLUE_STATUE),
				key(StatueRegistry.FROG_TEMPERATE_STATUE), key(StatueRegistry.FROG_WARM_STATUE), key(StatueRegistry.FROG_COLD_STATUE), key(StatueRegistry.TADPOLE_STATUE), key(StatueRegistry.WARDEN_STATUE));


		this.tag(StatueTags.CURIOS_STATUE).addTag(StatueTags.STATUES_ITEMS).add(key(StatueRegistry.DISPLAY_STAND), key(StatueRegistry.SOMBRERO));

		this.tag(StatueTags.STATUE_CORE).add(StatueRegistry.STATUE_CORE.key());
		this.tag(StatueTags.PLAYER_UPGRADE_ITEM).addTag(StatueTags.STATUE_CORE);
		this.tag(ItemTags.DECORATED_POT_SHERDS).add(StatueRegistry.STATUE_CORE_POTTERY_SHERD.key());
	}

	private ResourceKey<Item> key(DeferredBlock<?> block) {
		return block.asItem().builtInRegistryHolder().key();
	}
}
