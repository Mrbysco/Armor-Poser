package com.mrbysco.armorposer.client.debug;

import com.mrbysco.armorposer.Reference;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.ResourceKey;

public class DebugHandler {
	public static final ResourceKey<DebugScreenEntry> SHOW_ARMOR_STANDS = ResourceKey.create(ClientRegistries.DEBUG_SCREEN_ENTRY, Reference.modLoc("show_armor_stands"));
}
