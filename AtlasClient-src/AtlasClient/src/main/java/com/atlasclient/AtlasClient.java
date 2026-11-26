package com.atlasclient;

import com.atlasclient.gui.AtlasScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

/**
 * Atlas Client — a blue-themed client menu for Fabric 1.21.11.
 * Opens in-game with Right Shift. Not a cheat client: the GUI is a clean
 * shell (category panels are present, all module toggles were removed).
 */
public class AtlasClient implements ClientModInitializer {

    public static final String MOD_ID = "atlasclient";

    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of(MOD_ID, "menu"));

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.atlasclient.open",
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new AtlasScreen());
                }
            }
        });
    }
}
