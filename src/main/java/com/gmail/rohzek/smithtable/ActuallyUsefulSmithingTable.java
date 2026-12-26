package com.gmail.rohzek.smithtable;

import org.slf4j.Logger;

import com.gmail.rohzek.smithtable.armor.AUSArmors;
import com.gmail.rohzek.smithtable.items.AUSItems;
import com.gmail.rohzek.smithtable.lib.ConfigurationManager;
import com.gmail.rohzek.smithtable.lib.DeferredRegistration;
import com.gmail.rohzek.smithtable.lib.Reference;
import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

@Mod(Reference.MODID)
public class ActuallyUsefulSmithingTable 
{
	public final static Logger LOGGER = LogUtils.getLogger();
	
	public ActuallyUsefulSmithingTable(IEventBus modEventBus, ModContainer modContainer)
	{
		// Register the mod
		//modEventBus.register(this);
		
		// Register items
		DeferredRegistration.register(modEventBus);
		AUSItems.register();
		AUSArmors.register();

		// Register configuration file
		//final ModLoadingContext modLoadingContext = ModLoadingContext.get();
		//? if >=26.3 {
		/*modContainer.registerConfig(ModConfig.Type.LOCAL, ConfigurationManager.spec, Reference.MODID + "-common.toml");
		*///?} else {
		modContainer.registerConfig(ModConfig.Type.COMMON, ConfigurationManager.spec);
		//?}
		NeoForge.EVENT_BUS.addListener(ActuallyUsefulSmithingTable::logRecipeCount);
	}

	private static void logRecipeCount(ServerStartedEvent event)
	{
		long count = event.getServer().getRecipeManager().getRecipes().stream()
				.filter(recipe -> recipe.id().toString().contains(Reference.MODID + ":"))
				.count();
		LOGGER.info("Loaded {} smithing table mod recipes for difficulty '{}'", count, ConfigurationManager.GENERAL.difficulty.get());
	}
}
