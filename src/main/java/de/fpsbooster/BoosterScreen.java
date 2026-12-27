package de.fpsbooster;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Initial FPS-BOOSTER ClickGUI shell. Modules are intentionally conservative:
 * this starter focuses on a clean UI and safe client-side controls.
 */
public final class BoosterScreen extends Screen {
    private static final int PANEL = 0xEE100D1B;
    private static final int PANEL_2 = 0xFF191426;
    private static final int PURPLE = 0xFF9655F5;
    private static final int TEXT = 0xFFF4F0FF;
    private static final int MUTED = 0xFFB7AEC8;

    public BoosterScreen() {
        super(Component.literal("FPS-BOOSTER"));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        this.renderBackground(g, mouseX, mouseY, delta);

        int left = Math.max(12, (this.width - 650) / 2);
        int top = Math.max(12, (this.height - 390) / 2);

        g.fill(left, top, left + 650, top + 390, PANEL);
        g.fill(left, top, left + 650, top + 42, PANEL_2);
        g.fill(left, top, left + 650, top + 3, PURPLE);
        g.drawString(this.font, "FPS-BOOSTER", left + 18, top + 16, TEXT);
        g.drawString(this.font, "RIGHT SHIFT  •  Menü schließen", left + 430, top + 16, MUTED);

        String[][] columns = {
            {"RENDER", "FPS Boost", "Entity Culling*", "Particles", "Smooth Camera"},
            {"WORLD", "Fast Chunk Updates*", "Lazy Loading*", "Clear Cache"},
            {"PLAYER", "Auto Sprint", "Auto Tool*", "Performance"},
            {"CLIENT", "FPS Counter", "Ping Display", "Coordinates", "Notifications"}
        };

        int colW = 150;
        for (int c = 0; c < columns.length; c++) {
            int x = left + 16 + c * 158;
            g.fill(x, top + 58, x + colW, top + 360, PANEL_2);
            g.fill(x, top + 58, x + colW, top + 60, PURPLE);
            g.drawString(this.font, columns[c][0], x + 10, top + 72, PURPLE);
            for (int r = 1; r < columns[c].length; r++) {
                int y = top + 101 + (r - 1) * 38;
                g.fill(x + 7, y - 5, x + colW - 7, y + 20, 0xFF282137);
                g.drawString(this.font, columns[c][r], x + 13, y + 3, TEXT);
                g.drawString(this.font, "OFF", x + colW - 34, y + 3, MUTED);
            }
        }

        g.drawString(this.font, "* Platzhalter – noch nicht implementiert", left + 18, top + 372, MUTED);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE
                || keyCode == org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT) {
            FpsBoosterClient.closeMenu();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
