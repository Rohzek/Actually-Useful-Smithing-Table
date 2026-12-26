package com.gmail.rohzek.smithtable.items;

//? if <26.3 {
import net.minecraft.world.item.AxeItem;
//?}
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;

//? if >=26.3 {
/*public class SmithingItemAxe extends Item
*///?} else {
public class SmithingItemAxe extends AxeItem
//?}
{

	public SmithingItemAxe(Tier tier, float attackDamageIn, float attackSpeedIn, Item.Properties properties) 
	{
		//? if >=26.3 {
		/*super(properties.axe(tier, attackDamageIn, attackSpeedIn));
		*///?} else if >=1.21.2 {
		/*super(tier, attackDamageIn, attackSpeedIn, properties);
		*///?} else {
		super(tier, properties.attributes(AxeItem.createAttributes(tier, attackDamageIn, attackSpeedIn)));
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
