package at.felix.item;

import at.felix.Gollumsmp;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {

    public static final Item WAFFLE = registerItem("waffle", new Item(new Item.Settings().maxCount(16)));

    public static final Item RED_ICE_SPHERE = registerItem("red_ice_sphere",
            new Item(new Item.Settings().rarity(Rarity.EPIC).fireproof().food(new FoodComponent.Builder()
                    .nutrition(6)
                    .saturationModifier(0.4f)
                    .build())));

    public static final Item GREEN_ICE_SPHERE = registerItem("green_ice_sphere",
            new Item(new Item.Settings().rarity(Rarity.EPIC).fireproof().food(new FoodComponent.Builder()
                    .nutrition(6)
                    .saturationModifier(0.4f)
                    .build())));

    public static final Item BLUE_ICE_SPHERE = registerItem("blue_ice_sphere",
            new Item(new Item.Settings().rarity(Rarity.EPIC).fireproof().food(new FoodComponent.Builder()
                    .nutrition(6)
                    .saturationModifier(0.4f)
                    .build())));

    public static final Item RED_ICE_BUCKET = registerItem("red_ice_bucket",
            new Item(new Item.Settings().maxCount(1).fireproof()
                    .recipeRemainder(Items.BUCKET)
                    .food(new FoodComponent.Builder()
                            .nutrition(0)
                            .saturationModifier(0f)
                            .alwaysEdible()
                            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.WITHER, 200, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 200, 0), 1.0f)
                            .build())));

    public static final Item GREEN_ICE_BUCKET = registerItem("green_ice_bucket",
            new Item(new Item.Settings().maxCount(1).fireproof()
                    .recipeRemainder(Items.BUCKET)
                    .food(new FoodComponent.Builder()
                            .nutrition(0)
                            .saturationModifier(0f)
                            .alwaysEdible()
                            .statusEffect(new StatusEffectInstance(StatusEffects.POISON, 200, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 200, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 200, 0), 1.0f)
                            .build())));

    public static final Item BLUE_ICE_BUCKET = registerItem("blue_ice_bucket",
            new Item(new Item.Settings().maxCount(1).fireproof()
                    .recipeRemainder(Items.BUCKET)
                    .food(new FoodComponent.Builder()
                            .nutrition(0)
                            .saturationModifier(0f)
                            .alwaysEdible()
                            .statusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 200, 0), 1.0f)
                            .statusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 200, 1), 1.0f)
                            .build())));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Gollumsmp.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Gollumsmp.LOGGER.info("Registering Mod Items for " + Gollumsmp.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ModItemGroups.GOLLUM_GROUP_KEY).register(entries -> {
            entries.add(WAFFLE);
            entries.add(RED_ICE_SPHERE);
            entries.add(GREEN_ICE_SPHERE);
            entries.add(BLUE_ICE_SPHERE);
            entries.add(RED_ICE_BUCKET);
            entries.add(GREEN_ICE_BUCKET);
            entries.add(BLUE_ICE_BUCKET);
        });
    }}