package de.fpsbooster;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

/**
 * FPS-BOOSTER client entry point.
 *
 * No KeyMapping is registered: the shortcuts are polled directly so they
 * do not add entries to Minecraft's Controls screen.
 */
public final class FpsBoosterClient implements ClientModInitializer {
    private static boolean hidden = false;
    private static boolean menuOpen = false;
    private static boolean f8WasDown = false;
    private static boolean rightShiftWasDown = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;

            long window = client.getWindow().handle();
            boolean f8Down = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_F8) == GLFW.GLFW_PRESS;
            boolean shiftDown = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;

            if (f8Down && !f8WasDown) {
                hidden = !hidden;
                if (hidden) {
                    menuOpen = false;
                    client.setScreen(null);
                }
            }
            if (shiftDown && !rightShiftWasDown && !hidden) {
                menuOpen = !menuOpen;
                client.setScreen(menuOpen ? new BoosterScreen() : null);
            }

            f8WasDown = f8Down;
            rightShiftWasDown = shiftDown;
        });
    }

    public static boolean isHidden() {
        return hidden;
    }

    public static boolean isMenuOpen() {
        return menuOpen;
    }

    public static void closeMenu() {
        menuOpen = false;
        Minecraft.getInstance().setScreen(null);
    }
}
