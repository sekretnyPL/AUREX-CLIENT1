
package net.aurex.mod;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class AUREXClientEntrypoint implements ClientModInitializer {

    private static KeyMapping openGUI;

    @Override
    public void onInitializeClient() {

        KeyMapping.Category category = KeyMapping.Category.register(
                AUREXCLIENT.id("main")
        );

        openGUI = KeyBindingHelper.registerKeyBinding(
                new KeyMapping(
                        "key.aurex.open_gui",
                        InputConstants.Type.KEYSYM,
                        GLFW.GLFW_KEY_RIGHT_SHIFT,
                        category
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGUI.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new AUREXClickGUI());
                } else if (client.screen instanceof AUREXClickGUI) {
                    client.setScreen(null);
                }
            }
        });

        HudElementRegistry.addLast(
                AUREXCLIENT.id("aurex_hud"),
                (graphics, deltaTracker) -> {

                    Minecraft mc = Minecraft.getInstance();

                    if (mc.player == null) return;

                    var player = mc.player;

                    int x = 8;
                    int y = 8;
                    int color = 0xFFFFFFFF;

                    graphics.drawString(
                            mc.font, "AUREX CLIENT",
                            x, y, 0xFF55FFFF, true
                    );
                    y += 12;

                    if (AUREXClickGUI.isEnabled("FPS")) {
                        graphics.drawString(
                                mc.font, "FPS: " + mc.getFps(),
                                x, y, color, true
                        );
                        y += 12;
                    }

                    if (AUREXClickGUI.isEnabled("XYZ")) {
                        graphics.drawString(
                                mc.font,
                                String.format("XYZ: %.1f / %.1f / %.1f",
                                        player.getX(),
                                        player.getY(),
                                        player.getZ()),
                                x, y, color, true
                        );
                        y += 12;
                    }

                    if (AUREXClickGUI.isEnabled("Direction")) {
                        graphics.drawString(
                                mc.font,
                                "Direction: " + player.getDirection().getName(),
                                x, y, color, true
                        );
                        y += 12;
                    }

                    if (AUREXClickGUI.isEnabled("Biome")) {
                        graphics.drawString(
                                mc.font,
                                "Biome: " + player.level()
                                        .getBiome(player.blockPosition()),
                                x, y, color, true
                        );
                        y += 12;
                    }

                    if (AUREXClickGUI.isEnabled("Ping")) {
                        var connection = mc.getConnection();

                        if (connection != null) {
                            var info = connection.getPlayerInfo(
                                    player.getUUID()
                            );

                            if (info != null) {
                                graphics.drawString(
                                        mc.font,
                                        "Ping: " + info.getLatency() + " ms",
                                        x, y, color, true
                                );
                            }
                        }
                    }
                }
        );

        AUREXCLIENT.LOGGER.info("AUREX CLIENT HUD and GUI loaded!");
    }
}
