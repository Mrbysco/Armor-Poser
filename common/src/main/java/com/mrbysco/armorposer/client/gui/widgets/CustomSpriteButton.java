package com.mrbysco.armorposer.client.gui.widgets;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ScaledWidgetSprites;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;

public class CustomSpriteButton extends SpriteIconButton {
	public CustomSpriteButton(
			int x,
			int y,
			Component message,
			int width,
			int height,
			ScaledWidgetSprites sprites,
			Button.OnPress onPress,
			@Nullable Tooltip tooltip,
			Button.CreateNarration narration,
			boolean switchToLoadingAfterPress
	) {
		super(x, y, width, height, message, sprites, DisplayState.ICON_ONLY, onPress, tooltip, narration, switchToLoadingAfterPress);
	}

	public CustomSpriteButton(int x, int y, int spriteWidth, int spriteHeight, ScaledWidgetSprites sprites, Tooltip tooltip, Button.OnPress onPress) {
		this(x, y, CommonComponents.EMPTY, spriteWidth, spriteHeight, sprites, onPress, tooltip, Button.DEFAULT_NARRATION, false);
	}
}
