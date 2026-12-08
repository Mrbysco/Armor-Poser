package com.mrbysco.armorposer;

import com.mrbysco.armorposer.client.GroupHelper;
import com.mrbysco.armorposer.client.debug.DebugHandler;
import com.mrbysco.armorposer.config.PoserConfig;
import com.mrbysco.armorposer.packets.v1.ArmorStandLockedPayload;
import com.mrbysco.armorposer.packets.v1.ArmorStandScreenPayload;
import com.mrbysco.armorposer.packets.v1.ArmorStandSyncGroupsPayload;
import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.components.debug.DebugEntryNoop;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;

public class ArmorPoserClient implements ClientModInitializer {
	public static final Identifier SHOW_ARMOR_STANDS = Reference.modLoc("show_armor_stands");

	@Override
	public void onInitializeClient() {
		ConfigRegistry.INSTANCE.register("armorposer", ModConfig.Type.CLIENT, PoserConfig.clientSpec);
		ConfigScreenFactoryRegistry.INSTANCE.register(Reference.MOD_ID);

		Registry.register(BuiltInClientRegistries.DEBUG_SCREEN_ENTRY, DebugHandler.SHOW_ARMOR_STANDS, new DebugEntryNoop());

		ClientPlayNetworking.registerGlobalReceiver(ArmorStandScreenPayload.ID, (payload, context) -> {
			int entityID = payload.entityID();

			Minecraft mc = Minecraft.getInstance();
			Entity entity = null;
			if (mc.level != null) {
				entity = mc.level.getEntity(entityID);
			}
			if (entity instanceof ArmorStand armorStandEntity) {
				com.mrbysco.armorposer.client.gui.ArmorStandScreen.openScreen(armorStandEntity,
						payload.disabledFeatures(), payload.minScale(), payload.maxScale()
				);
			}
		});

		ClientPlayNetworking.registerGlobalReceiver(ArmorStandLockedPayload.ID, (payload, context) -> {
			int entityID = payload.entityID();

			Minecraft mc = Minecraft.getInstance();
			Entity entity = null;
			if (mc.level != null) {
				entity = mc.level.getEntity(entityID);
			}
			if (entity instanceof ArmorStand armorStandEntity) {
				armorStandEntity.setPermanentlyInvulnerable(payload.isLocked());
			}
		});

		ClientPlayNetworking.registerGlobalReceiver(ArmorStandSyncGroupsPayload.ID, (payload, context) -> {
			GroupHelper.syncGroups(payload.groupData());
		});
	}
}
