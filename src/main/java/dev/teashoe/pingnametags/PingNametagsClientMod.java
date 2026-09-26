package dev.teashoe.pingnametags;

import com.mojang.blaze3d.platform.InputConstants;
import dev.teashoe.pingnametags.config.PingNametagsConfig;
import dev.teashoe.pingnametags.config.PingNametagsConfigManager;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(value = PingNametagsClientMod.MOD_ID, dist = Dist.CLIENT)
public class PingNametagsClientMod {
	public static final String MOD_ID = "pingnametags";
	public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

	private boolean wasKeyDown;

	public PingNametagsClientMod(IEventBus modEventBus, ModContainer modContainer) {
		PingNametagsConfigManager.init();
		modContainer.registerExtensionPoint(IConfigScreenFactory.class,
				(minecraft, parent) -> PingNametagsConfig.createConfigScreen(parent));
		NeoForge.EVENT_BUS.addListener(this::onClientTick);
	}

	private void onClientTick(ClientTickEvent.Post event) {
		Minecraft client = Minecraft.getInstance();
		if (client.getWindow() == null) {
			return;
		}

		InputConstants.Key key = PingNametagsConfigManager.getConfig().getToggleKey();
		boolean isKeyDown = key.getType() == InputConstants.Type.KEYSYM
				&& InputConstants.isKeyDown(client.getWindow(), key.getValue());
		if (isKeyDown && !wasKeyDown) {
			PingNametagsConfigManager.getConfig().toggleEnabled();
			PingNametagsConfigManager.save();
		}
		wasKeyDown = isKeyDown;
	}
}
