package com.gmail.rohzek.smithtable.items;


import com.gmail.rohzek.smithtable.lib.DeferredRegistration;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.neoforged.neoforge.registries.DeferredItem;

public class AUSItems 
{
	//minecraft:obsidian
	//actuallyusefulsmithingtable
	// Minecraft 1.21.9 added copper tools, so these only exist before it
	//? if <1.21.9 {
	public static final DeferredItem<Item> AXE_COPPER = DeferredRegistration.ITEMS.registerItem("copper_axe", p -> new SmithingItemAxe(Tiers.IRON, 1, -2.8f, p));
	public static final DeferredItem<Item> PICKAXE_COPPER = DeferredRegistration.ITEMS.registerItem("copper_pickaxe", p -> new SmithingItemPickaxe(Tiers.IRON, 1, -2.8f, p));
	public static final DeferredItem<Item> HOE_COPPER = DeferredRegistration.ITEMS.registerItem("copper_hoe", p -> new SmithingItemHoe(Tiers.IRON, 1, -2.8f, p));
	public static final DeferredItem<Item> SHOVEL_COPPER = DeferredRegistration.ITEMS.registerItem("copper_shovel", p -> new SmithingItemShovel(Tiers.IRON, 1, -2.8f, p));
	public static final DeferredItem<Item> SWORD_COPPER = DeferredRegistration.ITEMS.registerItem("copper_sword", p -> new SmithingItemSword(Tiers.IRON, 3, -2.4f, p));
	//?}
	
	public static final DeferredItem<Item> OBSIDIANIZED_AXE_WOOD = DeferredRegistration.ITEMS.registerItem("obsidian_plated_wooden_axe", p -> new SmithingItemObsidianAxe(Tiers.WOOD, 6f, -3.2f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_AXE_STONE = DeferredRegistration.ITEMS.registerItem("obsidian_plated_stone_axe", p -> new SmithingItemObsidianAxe(Tiers.STONE, 7f, -3.2f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_AXE_GOLD = DeferredRegistration.ITEMS.registerItem("obsidian_plated_golden_axe", p -> new SmithingItemObsidianAxe(Tiers.GOLD, 6f, -3.2f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_AXE_COPPER = DeferredRegistration.ITEMS.registerItem("obsidian_plated_copper_axe", p -> new SmithingItemObsidianAxe(Tiers.IRON, 6f, -3.2f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_AXE_IRON = DeferredRegistration.ITEMS.registerItem("obsidian_plated_iron_axe", p -> new SmithingItemObsidianAxe(Tiers.IRON, 6f, -3.2f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_AXE_DIAMOND = DeferredRegistration.ITEMS.registerItem("obsidian_plated_diamond_axe", p -> new SmithingItemObsidianAxe(Tiers.DIAMOND, 5f, -3.0f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_AXE_NETHERITE = DeferredRegistration.ITEMS.registerItem("obsidian_plated_netherite_axe", p -> new SmithingItemObsidianAxe(Tiers.NETHERITE, 5f, -3.0f, p));
	
	public static final DeferredItem<Item> OBSIDIANIZED_PICKAXE_WOOD = DeferredRegistration.ITEMS.registerItem("obsidian_plated_wooden_pickaxe", p -> new SmithingItemObsidianPickaxe(Tiers.WOOD, 1, -2.8f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_PICKAXE_STONE = DeferredRegistration.ITEMS.registerItem("obsidian_plated_stone_pickaxe", p -> new SmithingItemObsidianPickaxe(Tiers.STONE, 1, -2.8f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_PICKAXE_GOLD = DeferredRegistration.ITEMS.registerItem("obsidian_plated_golden_pickaxe", p -> new SmithingItemObsidianPickaxe(Tiers.GOLD, 1, -2.8f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_PICKAXE_COPPER = DeferredRegistration.ITEMS.registerItem("obsidian_plated_copper_pickaxe", p -> new SmithingItemObsidianPickaxe(Tiers.IRON, 1, -2.8f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_PICKAXE_IRON = DeferredRegistration.ITEMS.registerItem("obsidian_plated_iron_pickaxe", p -> new SmithingItemObsidianPickaxe(Tiers.IRON, 1, -2.8f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_PICKAXE_DIAMOND = DeferredRegistration.ITEMS.registerItem("obsidian_plated_diamond_pickaxe", p -> new SmithingItemObsidianPickaxe(Tiers.DIAMOND, 1, -2.8f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_PICKAXE_NETHERITE = DeferredRegistration.ITEMS.registerItem("obsidian_plated_netherite_pickaxe", p -> new SmithingItemObsidianPickaxe(Tiers.NETHERITE, 1, -2.8f, p));
	
	public static final DeferredItem<Item> OBSIDIANIZED_HOE_WOOD = DeferredRegistration.ITEMS.registerItem("obsidian_plated_wooden_hoe", p -> new SmithingItemObsidianHoe(Tiers.WOOD, 0, -3f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_HOE_STONE = DeferredRegistration.ITEMS.registerItem("obsidian_plated_stone_hoe", p -> new SmithingItemObsidianHoe(Tiers.STONE, -1, -2f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_HOE_GOLD = DeferredRegistration.ITEMS.registerItem("obsidian_plated_golden_hoe", p -> new SmithingItemObsidianHoe(Tiers.GOLD, 0, -3f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_HOE_COPPER = DeferredRegistration.ITEMS.registerItem("obsidian_plated_copper_hoe", p -> new SmithingItemObsidianHoe(Tiers.IRON, -2, -1f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_HOE_IRON = DeferredRegistration.ITEMS.registerItem("obsidian_plated_iron_hoe", p -> new SmithingItemObsidianHoe(Tiers.IRON, -2, -1f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_HOE_DIAMOND = DeferredRegistration.ITEMS.registerItem("obsidian_plated_diamond_hoe", p -> new SmithingItemObsidianHoe(Tiers.DIAMOND, -3, 0f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_HOE_NETHERITE = DeferredRegistration.ITEMS.registerItem("obsidian_plated_netherite_hoe", p -> new SmithingItemObsidianHoe(Tiers.NETHERITE, -4, -2.8f, p));
	
	public static final DeferredItem<Item> OBSIDIANIZED_SHOVEL_WOOD = DeferredRegistration.ITEMS.registerItem("obsidian_plated_wooden_shovel", p -> new SmithingItemObsidianShovel(Tiers.WOOD, 1.5f, -3f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_SHOVEL_STONE = DeferredRegistration.ITEMS.registerItem("obsidian_plated_stone_shovel", p -> new SmithingItemObsidianShovel(Tiers.STONE, 1.5f, -3f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_SHOVEL_GOLD = DeferredRegistration.ITEMS.registerItem("obsidian_plated_golden_shovel", p -> new SmithingItemObsidianShovel(Tiers.GOLD, 1.5f, -3f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_SHOVEL_COPPER = DeferredRegistration.ITEMS.registerItem("obsidian_plated_copper_shovel", p -> new SmithingItemObsidianShovel(Tiers.IRON, 1.5f, -3f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_SHOVEL_IRON = DeferredRegistration.ITEMS.registerItem("obsidian_plated_iron_shovel", p -> new SmithingItemObsidianShovel(Tiers.IRON, 1.5f, -3f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_SHOVEL_DIAMOND = DeferredRegistration.ITEMS.registerItem("obsidian_plated_diamond_shovel", p -> new SmithingItemObsidianShovel(Tiers.DIAMOND, 1.5f, -3f, p));
	public static final DeferredItem<Item> OBSIDIANIZED_SHOVEL_NETHERITE = DeferredRegistration.ITEMS.registerItem("obsidian_plated_netherite_shovel", p -> new SmithingItemObsidianShovel(Tiers.NETHERITE, 1.5f, -3f, p));
	
	public static final DeferredItem<Item> QUARTZIFIED_SWORD_WOOD = DeferredRegistration.ITEMS.registerItem("quartz_sharpened_wooden_sword", p -> new SmithingItemQuartzifiedSword(Tiers.WOOD, 3, -2.4f, p));
	public static final DeferredItem<Item> QUARTZIFIED_SWORD_STONE = DeferredRegistration.ITEMS.registerItem("quartz_sharpened_stone_sword", p -> new SmithingItemQuartzifiedSword(Tiers.STONE, 3, -2.4f, p));
	public static final DeferredItem<Item> QUARTZIFIED_SWORD_GOLD = DeferredRegistration.ITEMS.registerItem("quartz_sharpened_golden_sword", p -> new SmithingItemQuartzifiedSword(Tiers.GOLD, 3, -2.4f, p));
	public static final DeferredItem<Item> QUARTZIFIED_SWORD_COPPER = DeferredRegistration.ITEMS.registerItem("quartz_sharpened_copper_sword", p -> new SmithingItemQuartzifiedSword(Tiers.IRON, 3, -2.4f, p));
	public static final DeferredItem<Item> QUARTZIFIED_SWORD_IRON = DeferredRegistration.ITEMS.registerItem("quartz_sharpened_iron_sword", p -> new SmithingItemQuartzifiedSword(Tiers.IRON, 3, -2.4f, p));
	public static final DeferredItem<Item> QUARTZIFIED_SWORD_DIAMOND = DeferredRegistration.ITEMS.registerItem("quartz_sharpened_diamond_sword", p -> new SmithingItemQuartzifiedSword(Tiers.DIAMOND, 3, -2.4f, p));
	public static final DeferredItem<Item> QUARTZIFIED_SWORD_NETHERITE = DeferredRegistration.ITEMS.registerItem("quartz_sharpened_netherite_sword", p -> new SmithingItemQuartzifiedSword(Tiers.NETHERITE, 3, -2.4f, p));
	
	
	
	public static void register() {}
}