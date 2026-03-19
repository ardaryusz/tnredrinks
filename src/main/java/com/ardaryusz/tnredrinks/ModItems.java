package com.ardaryusz.tnredrinks;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.PotionItem;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public final class ModItems {
    private ModItems() {}

    private static Item register(String path, Function<Item.Settings, Item> factory, Item.Settings settings) {
        Identifier id = Identifier.of(TotallyNotRealEnergyDrinks.MOD_ID, path);
        return Registry.register(Registries.ITEM, id, factory.apply(settings));
    }

    public static final Item EMPTY_CAN = register(
            "empty_can",
            Item::new,
            new Item.Settings().maxCount(16)
    );

    public static final Item WATER_CAN = register(
            "water_can",
            WaterCanItem::new,
            new Item.Settings()
                    .maxCount(16)
                    .recipeRemainder(EMPTY_CAN)
                    .component(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Potions.WATER))
    );

    public static final Item ZEPZI_CAN = register(
            "zepzi_can",
            PotionItem::new,
            new Item.Settings()
                    .maxCount(16)
                    .recipeRemainder(EMPTY_CAN)
                    .component(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Potions.WATER))
    );

    public static final Item FANTASTIC_CAN = register(
            "fantastic_can",
            PotionItem::new,
            new Item.Settings()
                    .maxCount(16)
                    .recipeRemainder(EMPTY_CAN)
                    .component(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Potions.WATER))
    );

    public static final Item SPIRIT_CAN = register(
            "spirit_can",
            PotionItem::new,
            new Item.Settings()
                    .maxCount(16)
                    .recipeRemainder(EMPTY_CAN)
                    .component(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Potions.WATER))
    );

    public static final Item REDCOW_CAN = register(
            "redcow_can",
            PotionItem::new,
            new Item.Settings()
                    .maxCount(16)
                    .recipeRemainder(EMPTY_CAN)
                    .component(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Potions.WATER))
    );

    public static final Item MONSTROSITY_CAN = register(
            "monstrosity_can",
            PotionItem::new,
            new Item.Settings()
                    .maxCount(16)
                    .recipeRemainder(EMPTY_CAN)
                    .component(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Potions.WATER))
    );

    public static final Item MONSTROSITYWHITE_CAN = register(
            "monstrositywhite_can",
            PotionItem::new,
            new Item.Settings()
                    .maxCount(16)
                    .recipeRemainder(EMPTY_CAN)
                    .component(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Potions.WATER))
    );

    public static void init() {
        // classload trigger
    }
}