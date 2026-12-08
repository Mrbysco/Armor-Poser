package com.mrbysco.armorposer;

import com.mrbysco.armorposer.config.PoserConfig;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.components.debug.DebugEntryNoop;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig.Type;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = Reference.MOD_ID, dist = Dist.CLIENT)
public class ArmorPoserClient {
	private static final DeferredRegister<DebugScreenEntry> DEBUG_SCREENS = DeferredClientRegister.create(ClientRegistries.DEBUG_SCREEN_ENTRY, Reference.MOD_ID);

	public static final DeferredHolder<DebugScreenEntry, DebugEntryNoop> SHOW_ARMOR_STANDS = DEBUG_SCREENS.register("show_armor_stands", () -> new DebugEntryNoop());

	public ArmorPoserClient(IEventBus eventBus, ModContainer container) {
		container.registerConfig(Type.CLIENT, PoserConfig.clientSpec);
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

		DEBUG_SCREENS.register(eventBus);
	}
}