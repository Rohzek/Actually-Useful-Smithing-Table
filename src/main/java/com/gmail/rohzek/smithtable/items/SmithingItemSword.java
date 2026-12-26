package com.gmail.rohzek.smithtable.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
//? if <1.21.5 {
import net.minecraft.world.item.SwordItem;
//?}
import net.minecraft.world.item.Tier;

//? if >=1.21.5 {
/*public class SmithingItemSword extends Item
*///?} else {
public class SmithingItemSword extends SwordItem
//?}
{

	public SmithingItemSword(Tier tier, int attackDamageIn, float attackSpeedIn, Item.Properties properties) 
	{
		//? if >=1.21.5 {
		/*super(properties.sword(tier, attackDamageIn, attackSpeedIn));
		*///?} else if >=1.21.2 {
		/*super(tier, attackDamageIn, attackSpeedIn, properties);
		*///?} else {
		super(tier, properties.attributes(SwordItem.createAttributes(tier, attackDamageIn, attackSpeedIn)));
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
