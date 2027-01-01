package pl.luko.pingbooster;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class PingBoosterClient implements ClientModInitializer {
    private static KeyBinding toggleKey;
    private static boolean enabled = false;
    private static int simulatedMs = 50;
    private static int ticks = 0;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.pingbooster.toggle",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_L,
            "category.pingbooster"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                enabled = !enabled;
                if (client.player != null) {
                    client.player.sendMessage(Text.literal(
                        enabled ? "PingBooster: test ON (50-500 ms)" : "PingBooster: OFF"
                    ), true);
                }
            }

            if (enabled && ++ticks >= 20) {
                ticks = 0;
                simulatedMs += 50;
                if (simulatedMs > 500) simulatedMs = 50;
            } else if (!enabled) {
                simulatedMs = 50;
            }
        });
    }

    public static boolean isEnabled() { return enabled; }
    public static int getSimulatedMs() { return simulatedMs; }
}
