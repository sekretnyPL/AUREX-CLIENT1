
package net.aurex.mod;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AUREXClickGUI extends Screen {

    private static final int PANEL_WIDTH = 500;
    private static final int PANEL_HEIGHT = 310;

    private static final int BACKGROUND = 0xF0101218;
    private static final int SIDEBAR = 0xFF151922;
    private static final int ELEMENT = 0xFF202632;
    private static final int ACCENT = 0xFF00D6C9;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int GRAY = 0xFF929BAA;
    private static final int GREEN = 0xFF36D68B;
    private static final int RED = 0xFFFF6464;

    private static String selectedCategory = "Visuals";

    private static final Map<String, List<String>> categories =
            new LinkedHashMap<>();

    static {
        categories.put("Combat", List.of(
                "Hit Color",
                "Hit Particles",
                "Damage Indicator"
        ));

        categories.put("Visuals", List.of(
                "Fullbright",
                "Custom Crosshair",
                "Block Overlay",
                "Item Physics",
                "Animations"
        ));

        categories.put("HUD", List.of(
                "FPS",
                "XYZ",
                "Direction",
                "Biome",
                "Ping"
        ));

        categories.put("Player", List.of(
                "Sprint",
                "No Jump Delay"
        ));

        categories.put("Settings", List.of(
                "Client Theme"
        ));
    }

    public AUREXClickGUI() {
        super(Component.literal("AUREX CLIENT"));
    }

    public static boolean isEnabled(String module) {
        return AUREXModules.isEnabled(module);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        int x = (width - PANEL_WIDTH) / 2;
        int y = (height - PANEL_HEIGHT) / 2;

        // Background
        graphics.fill(
                0, 0,
                width, height,
                0x99000000
        );

        // Main panel
        graphics.fill(
                x, y,
                x + PANEL_WIDTH,
                y + PANEL_HEIGHT,
                BACKGROUND
        );

        // Sidebar
        graphics.fill(
                x, y,
                x + 145,
                y + PANEL_HEIGHT,
                SIDEBAR
        );

        // Accent line
        graphics.fill(
                x, y,
                x + PANEL_WIDTH,
                y + 3,
                ACCENT
        );

        // Logo
        graphics.drawString(
                font,
                "AUREX",
                x + 18,
                y + 17,
                ACCENT
        );

        graphics.drawString(
                font,
                "CLIENT",
                x + 72,
                y + 17,
                WHITE
        );

        graphics.drawString(
                font,
                "1.0.0",
                x + PANEL_WIDTH - 48,
                y + 18,
                GRAY
        );

        // Categories
        String[] names = {
                "Combat",
                "Visuals",
                "HUD",
                "Player",
                "Settings"
        };

        for (int i = 0; i < names.length; i++) {
            int buttonY = y + 65 + i * 39;

            boolean selected =
                    selectedCategory.equals(names[i]);

            graphics.fill(
                    x + 10,
                    buttonY,
                    x + 135,
                    buttonY + 30,
                    selected ? 0xFF293541 : SIDEBAR
            );

            if (selected) {
                graphics.fill(
                        x + 10,
                        buttonY,
                        x + 13,
                        buttonY + 30,
                        ACCENT
                );
            }

            graphics.drawString(
                    font,
                    names[i],
                    x + 24,
                    buttonY + 11,
                    selected ? ACCENT : GRAY
            );
        }

        // Category title
        graphics.drawString(
                font,
                selectedCategory,
                x + 165,
                y + 58,
                WHITE
        );

        graphics.drawString(
                font,
                "Manage your modules",
                x + 165,
                y + 73,
                GRAY
        );

        // Module list
        List<String> modules =
                categories.get(selectedCategory);

        for (int i = 0; i < modules.size(); i++) {
            String module = modules.get(i);

            int rowY = y + 100 + i * 38;

            boolean enabled =
                    AUREXModules.isEnabled(module);

            graphics.fill(
                    x + 160,
                    rowY,
                    x + PANEL_WIDTH - 15,
                    rowY + 31,
                    ELEMENT
            );

            graphics.drawString(
                    font,
                    module,
                    x + 172,
                    rowY + 11,
                    WHITE
            );

            int switchX = x + PANEL_WIDTH - 75;

            graphics.fill(
                    switchX,
                    rowY + 6,
                    switchX + 55,
                    rowY + 25,
                    enabled ? 0xFF174D43 : 0xFF3B3036
            );

            graphics.drawString(
                    font,
                    enabled ? "ON" : "OFF",
                    switchX + 16,
                    rowY + 12,
                    enabled ? GREEN : RED
            );
        }

        // Footer
        graphics.drawString(
                font,
                "RIGHT SHIFT  |  CLOSE GUI",
                x + 165,
                y + PANEL_HEIGHT - 20,
                GRAY
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(
            MouseButtonEvent event,
            boolean doubleClick
    ) {
        if (event.button() != 0) {
            return super.mouseClicked(event, doubleClick);
        }

        double mouseX = event.x();
        double mouseY = event.y();

        int x = (width - PANEL_WIDTH) / 2;
        int y = (height - PANEL_HEIGHT) / 2;

        // Category clicks
        String[] names = {
                "Combat",
                "Visuals",
                "HUD",
                "Player",
                "Settings"
        };

        for (int i = 0; i < names.length; i++) {
            int buttonY = y + 65 + i * 39;

            if (inside(
                    mouseX,
                    mouseY,
                    x + 10,
                    buttonY,
                    125,
                    30
            )) {
                selectedCategory = names[i];
                return true;
            }
        }

        // Module clicks
        List<String> modules =
                categories.get(selectedCategory);

        for (int i = 0; i < modules.size(); i++) {
            int rowY = y + 100 + i * 38;

            if (inside(
                    mouseX,
                    mouseY,
                    x + 160,
                    rowY,
                    PANEL_WIDTH - 175,
                    31
            )) {
                String module = modules.get(i);

                AUREXModules.toggle(module);

                return true;
            }
        }

        return super.mouseClicked(event, doubleClick);
    }

    private boolean inside(
            double mouseX,
            double mouseY,
            int x,
            int y,
            int w,
            int h
    ) {
        return mouseX >= x
                && mouseX <= x + w
                && mouseY >= y
                && mouseY <= y + h;
    }
}
