package com.gmail.rohzek.smithtable.items;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
//? if <1.21.5 {
import net.minecraft.world.level.Level;
//?}

public class SmithingItemQuartzifiedSword extends SmithingItemSword
{
	public SmithingItemQuartzifiedSword(Tier tier, int attackDamageIn, float attackSpeedIn, Item.Properties properties) 
	{
		super(tier, attackDamageIn, attackSpeedIn, properties);
	}
	
	//? if >=1.21.5 {
	/*@Override
	public void onCraftedBy(ItemStack item, Player player) 
	{
		super.onCraftedBy(item, player);
		sharpen(item, player);
	}
	*///?} else {
	@Override
	public void onCraftedBy(ItemStack item, Level world, Player player) 
	{
		super.onCraftedBy(item, world, player);
		sharpen(item, player);
	}
	//?}
	
	/** Adds Sharpness I, or raises existing Sharpness by one level up to V. */
	private void sharpen(ItemStack item, Player player) 
	{
		if(player.level().isClientSide()) 
		{
			return;
		}
		
		Holder<Enchantment> sharpness = player.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SHARPNESS);
		int level = item.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY).getLevel(sharpness);
		item.enchant(sharpness, Math.min(level + 1, 5));
	}
}
