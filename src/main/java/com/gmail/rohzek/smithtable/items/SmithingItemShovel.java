package com.gmail.rohzek.smithtable.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
//? if <26.3 {
import net.minecraft.world.item.ShovelItem;
//?}
import net.minecraft.world.item.Tier;

//? if >=26.3 {
/*public class SmithingItemShovel extends Item
*///?} else {
public class SmithingItemShovel extends ShovelItem
//?}
{
	public SmithingItemShovel(Tier tier, float attackDamageIn, float attackSpeedIn, Item.Properties properties) 
	{
		//? if >=26.3 {
		/*super(properties.shovel(tier, attackDamageIn, attackSpeedIn));
		*///?} else if >=1.21.2 {
		/*super(tier, attackDamageIn, attackSpeedIn, properties);
		*///?} else {
		super(tier, properties.attributes(ShovelItem.createAttributes(tier, attackDamageIn, attackSpeedIn)));
		//?}
	}
	
	// Newer versions take enchantability from the tool material and item tags
	//? if <1.21.2 {
	@Override
	public boolean isBookEnchantable(ItemStack stack, ItemStack book) 
	{
		return true;
	}
	
	@Override
	public boolean isEnchantable(ItemStack stack) 
	{
		return true;
	}
	//?}
}
