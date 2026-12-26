package com.gmail.rohzek.smithtable.armor;

import com.gmail.rohzek.smithtable.lib.DeferredRegistration;
import com.gmail.rohzek.smithtable.lib.Reference;

import net.neoforged.neoforge.registries.DeferredItem;
//? if <1.21.9 {
import net.minecraft.world.item.Item;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.Tags;
import java.util.EnumMap;
//?} else if <1.21.11 {
/*import net.minecraft.world.item.Item;
*///?}
//? if <1.21.9 {
import net.minecraft.Util;
//?}
//? if <1.21.2 {
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorItem.Type;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.crafting.Ingredient;
import java.util.List;
//?} else if <1.21.11 {
/*import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
*///?}
//? if >=1.21.2 && <1.21.5 {
/*import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.ArmorItem;
*///?}
//? if >=1.21.4 && <1.21.11 {
/*import net.minecraft.world.item.equipment.EquipmentAssets;
*///?}

/**
 * Copper armor and the two extra horse armors. Vanilla added copper armor and
 * copper horse armor in 1.21.9, and netherite horse armor in 1.21.11.
 */
public class AUSArmors 
{
	//? if <1.21.2 {
	public static final Holder<ArmorMaterial> COPPER_ARMOR_MATERIAL = DeferredRegistration.ARMOR_MATERIALS.register("copper", () -> new ArmorMaterial(
			Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
				map.put(Type.BOOTS, 2);
				map.put(Type.LEGGINGS, 5);
				map.put(Type.CHESTPLATE, 6);
				map.put(Type.HELMET, 2);
				map.put(Type.BODY, 4);
			}),
			9,
			SoundEvents.ARMOR_EQUIP_GENERIC,
			() -> Ingredient.of(Tags.Items.INGOTS_COPPER),
			List.of(
					new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(Reference.MODID, "copper"))
			),
			0f,
			0f
	));
	public static final DeferredItem<ArmorItem> COPPER_HELMET = DeferredRegistration.ITEMS.registerItem("copper_helmet", p -> new ArmorItem(COPPER_ARMOR_MATERIAL, Type.HELMET, p.durability(Type.HELMET.getDurability(15))));
	public static final DeferredItem<ArmorItem> COPPER_CHESTPLATE = DeferredRegistration.ITEMS.registerItem("copper_chestplate", p -> new ArmorItem(COPPER_ARMOR_MATERIAL, Type.CHESTPLATE, p.durability(Type.CHESTPLATE.getDurability(15))));
	public static final DeferredItem<ArmorItem> COPPER_LEGGINGS = DeferredRegistration.ITEMS.registerItem("copper_leggings", p -> new ArmorItem(COPPER_ARMOR_MATERIAL, Type.LEGGINGS, p.durability(Type.LEGGINGS.getDurability(15))));
	public static final DeferredItem<ArmorItem> COPPER_BOOTS = DeferredRegistration.ITEMS.registerItem("copper_boots", p -> new ArmorItem(COPPER_ARMOR_MATERIAL, Type.BOOTS, p.durability(Type.BOOTS.getDurability(15))));
	public static final DeferredItem<AnimalArmorItem> COPPER_HORSE_ARMOR = DeferredRegistration.ITEMS.registerItem("copper_horse_armor", p -> new CustomHorseArmor(COPPER_ARMOR_MATERIAL, "copper", p));
	public static final DeferredItem<AnimalArmorItem> NETHERITE_HORSE_ARMOR = DeferredRegistration.ITEMS.registerItem("netherite_horse_armor", p -> new CustomHorseArmor(ArmorMaterials.NETHERITE, "netherite", p));
	//?} else if <1.21.9 {
	/*public static final ArmorMaterial COPPER_ARMOR_MATERIAL = new ArmorMaterial(
			15,
			Util.make(new EnumMap<>(ArmorType.class), map -> {
				map.put(ArmorType.BOOTS, 2);
				map.put(ArmorType.LEGGINGS, 5);
				map.put(ArmorType.CHESTPLATE, 6);
				map.put(ArmorType.HELMET, 2);
				map.put(ArmorType.BODY, 4);
			}),
			9,
			SoundEvents.ARMOR_EQUIP_GENERIC,
			0f,
			0f,
			Tags.Items.INGOTS_COPPER,
			asset("copper")
	);
	public static final DeferredItem<Item> COPPER_HELMET = armor("copper_helmet", ArmorType.HELMET);
	public static final DeferredItem<Item> COPPER_CHESTPLATE = armor("copper_chestplate", ArmorType.CHESTPLATE);
	public static final DeferredItem<Item> COPPER_LEGGINGS = armor("copper_leggings", ArmorType.LEGGINGS);
	public static final DeferredItem<Item> COPPER_BOOTS = armor("copper_boots", ArmorType.BOOTS);
	public static final DeferredItem<Item> COPPER_HORSE_ARMOR = horseArmor("copper_horse_armor", COPPER_ARMOR_MATERIAL);
	*///?}
	//? if >=1.21.2 && <1.21.11 {
	/*// Netherite stats with this mod's own horse texture
	private static final ArmorMaterial NETHERITE_HORSE_MATERIAL = new ArmorMaterial(
			ArmorMaterials.NETHERITE.durability(),
			ArmorMaterials.NETHERITE.defense(),
			ArmorMaterials.NETHERITE.enchantmentValue(),
			ArmorMaterials.NETHERITE.equipSound(),
			ArmorMaterials.NETHERITE.toughness(),
			ArmorMaterials.NETHERITE.knockbackResistance(),
			ArmorMaterials.NETHERITE.repairIngredient(),
			asset("netherite")
	);
	public static final DeferredItem<Item> NETHERITE_HORSE_ARMOR = horseArmor("netherite_horse_armor", NETHERITE_HORSE_MATERIAL);
	*///?}

	//? if >=1.21.2 && <1.21.9 {
	/*private static DeferredItem<Item> armor(String name, ArmorType type)
	{
		//? if >=1.21.5 {
		/^return DeferredRegistration.ITEMS.registerItem(name, p -> new Item(p.humanoidArmor(COPPER_ARMOR_MATERIAL, type)));
		^///?} else {
		return DeferredRegistration.ITEMS.registerItem(name, p -> new ArmorItem(COPPER_ARMOR_MATERIAL, type, p));
		//?}
	}
	*///?}

	//? if >=1.21.2 && <1.21.11 {
	/*private static DeferredItem<Item> horseArmor(String name, ArmorMaterial material)
	{
		//? if >=1.21.5 {
		/^return DeferredRegistration.ITEMS.registerItem(name, p -> new Item(p.horseArmor(material)));
		^///?} else {
		return DeferredRegistration.ITEMS.registerItem(name, p -> new AnimalArmorItem(material, AnimalArmorItem.BodyType.EQUESTRIAN, net.minecraft.sounds.SoundEvents.HORSE_ARMOR, false, p.stacksTo(1)));
		//?}
	}
	*///?}

	//? if >=1.21.4 && <1.21.11 {
	/*private static ResourceKey<net.minecraft.world.item.equipment.EquipmentAsset> asset(String name)
	{
		return ResourceKey.create(EquipmentAssets.ROOT_ID, ResourceLocation.fromNamespaceAndPath(Reference.MODID, name));
	}
	*///?} else if >=1.21.2 && <1.21.4 {
	/*private static ResourceLocation asset(String name)
	{
		return ResourceLocation.fromNamespaceAndPath(Reference.MODID, name);
	}
	*///?}

	public static void register() {}
}
