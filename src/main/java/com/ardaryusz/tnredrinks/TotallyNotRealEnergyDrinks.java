package com.ardaryusz.tnredrinks;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TotallyNotRealEnergyDrinks implements ModInitializer {
	public static final String MOD_ID = "tnredrinks";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModPotions.init();
		ModItems.init();
		ModCreativeFilters.register();
		ModCauldronBehaviors.register();

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
			entries.add(ModItems.EMPTY_CAN);
			entries.add(ModItems.WATER_CAN);
			entries.add(PotionContentsComponent.createStack(ModItems.ZEPZI_CAN, ModPotions.ZEPZI));
			entries.add(PotionContentsComponent.createStack(ModItems.FANTASTIC_CAN, ModPotions.FANTASTIC));
			entries.add(PotionContentsComponent.createStack(ModItems.SPIRIT_CAN, ModPotions.SPIRIT));
			entries.add(PotionContentsComponent.createStack(ModItems.REDCOW_CAN, ModPotions.REDCOW));
			entries.add(PotionContentsComponent.createStack(ModItems.MONSTROSITY_CAN, ModPotions.MONSTROSITY));
			entries.add(PotionContentsComponent.createStack(ModItems.MONSTROSITYWHITE_CAN, ModPotions.MONSTROSITYWHITE));
		});

		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			// Allow these items in brewing stand potion slots
			builder.registerPotionType(ModItems.WATER_CAN);
			builder.registerPotionType(ModItems.ZEPZI_CAN);
			builder.registerPotionType(ModItems.FANTASTIC_CAN);
			builder.registerPotionType(ModItems.SPIRIT_CAN);
			builder.registerPotionType(ModItems.REDCOW_CAN);
			builder.registerPotionType(ModItems.MONSTROSITY_CAN);
			builder.registerPotionType(ModItems.MONSTROSITYWHITE_CAN);

			// Zepzi
			// Step 1: Water Can + Sugar -> Zepzi Can
			builder.registerItemRecipe(ModItems.WATER_CAN, Items.SUGAR, ModItems.ZEPZI_CAN);
			// Step 2: Water + Cocoa Beans -> Zepzi Base
			builder.registerPotionRecipe(Potions.WATER, Items.COCOA_BEANS, ModPotions.ZEPZI_BASE);
			// Step 3: Zepzi Base + Redstone -> Zepzi
			builder.registerPotionRecipe(ModPotions.ZEPZI_BASE, Items.REDSTONE, ModPotions.ZEPZI);

			// Fantastic
			// Step 1: Water Can + Golden Carrot -> Fantastic Can
			builder.registerItemRecipe(ModItems.WATER_CAN, Items.GOLDEN_CARROT, ModItems.FANTASTIC_CAN);
			// Step 2: Water + Chorus Fruit -> Fantastic Base
			builder.registerPotionRecipe(Potions.WATER, Items.CHORUS_FRUIT, ModPotions.FANTASTIC_BASE);
			// Step 3: Fantastic Base + Sugar -> Fantastic
			builder.registerPotionRecipe(ModPotions.FANTASTIC_BASE, Items.SUGAR, ModPotions.FANTASTIC);

			// Spirit
			// Step 1: Water Can + Apple -> Spirit Can
			builder.registerItemRecipe(ModItems.WATER_CAN, Items.APPLE, ModItems.SPIRIT_CAN);
			// Step 2: Water + Soul Sand -> Spirit Base
			builder.registerPotionRecipe(Potions.WATER, Items.SOUL_SAND, ModPotions.SPIRIT_BASE);
			// Step 3: Spirit Base + Rabbit's Foot -> Spirit
			builder.registerPotionRecipe(ModPotions.SPIRIT_BASE, Items.RABBIT_FOOT, ModPotions.SPIRIT);

			// Redcow
			// Step 1: Water Can + Cooked Beef -> Redcow Can
			builder.registerItemRecipe(ModItems.WATER_CAN, Items.COOKED_BEEF, ModItems.REDCOW_CAN);
			// Step 2: Water + Sugar Cane -> Redcow Base
			builder.registerPotionRecipe(Potions.WATER, Items.SUGAR_CANE, ModPotions.REDCOW_BASE);
			// Step 3: Redcow Base + Glistering Melon Slice -> Redcow
			builder.registerPotionRecipe(ModPotions.REDCOW_BASE, Items.GLISTERING_MELON_SLICE, ModPotions.REDCOW);

			// Monstrosity
			// Step 1: Water Can + Ender Pearl -> Monstrosity Can
			builder.registerItemRecipe(ModItems.WATER_CAN, Items.ENDER_PEARL, ModItems.MONSTROSITY_CAN);
			// Step 2: Water + Ink Sac -> Monstrosity Base
			builder.registerPotionRecipe(Potions.WATER, Items.INK_SAC, ModPotions.MONSTROSITY_BASE);
			// Step 3: Monstrosity Base + Sugar -> Monstrosity
			builder.registerPotionRecipe(ModPotions.MONSTROSITY_BASE, Items.SUGAR, ModPotions.MONSTROSITY);

			// Monstrosity White
			// Step 1: Water Can + Eye of Ender -> Monstrosity White Can
			builder.registerItemRecipe(ModItems.WATER_CAN, Items.ENDER_EYE, ModItems.MONSTROSITYWHITE_CAN);
			// Step 2: Water + Glow Ink Sac -> Monstrosity White Base
			builder.registerPotionRecipe(Potions.WATER, Items.GLOW_INK_SAC, ModPotions.MONSTROSITYWHITE_BASE);
			// Step 3: Monstrosity White Base + Fermented Spider Eye -> Monstrosity White
			builder.registerPotionRecipe(ModPotions.MONSTROSITYWHITE_BASE, Items.FERMENTED_SPIDER_EYE, ModPotions.MONSTROSITYWHITE);
		});
	}
}