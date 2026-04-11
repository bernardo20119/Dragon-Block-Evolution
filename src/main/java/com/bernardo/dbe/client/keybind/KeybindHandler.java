package com.bernardo.dbe.client.keybind;

import com.bernardo.dbe.network.KiActionPacket;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.util.Lazy;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

public class KeybindHandler {

    public static final Lazy<KeyMapping> CHARGE_KEY = Lazy.of(() -> new KeyMapping(
            "key.dragonblockevolution.charge",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_C,
            "key.categories.dragonblockevolution"
    ));

    public static final Lazy<KeyMapping> RESET_KEY = Lazy.of(() -> new KeyMapping(
            "key.dragonblockevolution.reset",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            "key.categories.dragonblockevolution"
    ));

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(CHARGE_KEY.get());
        event.register(RESET_KEY.get());
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent event) {
        handleKeyInput();
    }

    public static void handleKeyInput() {

        // ===== CTRL + C (PRIORIDADE) =====
        if (CHARGE_KEY.get().isDown() && isCtrlDown()) {
            PacketDistributor.sendToServer(new KiActionPacket(KiActionPacket.Action.DECREASE));
            return;
        }

        // ===== SEGURANDO C =====
        if (CHARGE_KEY.get().isDown()) {
            PacketDistributor.sendToServer(new KiActionPacket(KiActionPacket.Action.CHARGE));
        }

        // ===== H (RESET) =====
        while (RESET_KEY.get().consumeClick()) {
            PacketDistributor.sendToServer(new KiActionPacket(KiActionPacket.Action.RESET));
        }
    }

    private static boolean isCtrlDown() {
        long window = Minecraft.getInstance().getWindow().getWindow();
        return InputConstants.isKeyDown(window, GLFW.GLFW_KEY_LEFT_CONTROL);
    }
}
