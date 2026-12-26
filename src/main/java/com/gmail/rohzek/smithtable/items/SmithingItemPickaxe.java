package com.gmail.rohzek.smithtable.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
//? if <1.21.5 {
import net.minecraft.world.item.PickaxeItem;
//?}
import net.minecraft.world.item.Tier;

//? if >=1.21.5 {
/*public class SmithingItemPickaxe extends Item
*///?} else {
public class SmithingItemPickaxe extends PickaxeItem
//?}
{
	public SmithingItemPickaxe(Tier tier, float attackDamageIn, float attackSpeedIn, Item.Properties properties) 
	{
		//? if >=1.21.5 {
		/*super(properties.pickaxe(tier, attackDamageIn, attackSpeedIn));
		*///?} else if >=1.21.2 {
		/*super(tier, attackDamageIn, attackSpeedIn, properties);
		*///?} else {
		super(tier, properties.attributes(PickaxeItem.createAttributes(tier, attackDamageIn, attackSpeedIn)));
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
