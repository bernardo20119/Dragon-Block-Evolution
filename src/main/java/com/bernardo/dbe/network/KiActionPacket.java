package com.bernardo.dbe.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.PlayPayloadContext;

public class KiActionPacket {

    public enum Action {
        CHARGE,
        DECREASE,
        RESET
    }

    private final Action action;

    public KiActionPacket(Action action) {
        this.action = action;
    }

    public static void encode(KiActionPacket msg, FriendlyByteBuf buf) {
        buf.writeEnum(msg.action);
    }

    public static KiActionPacket decode(FriendlyByteBuf buf) {
        return new KiActionPacket(buf.readEnum(Action.class));
    }

    public static void handle(KiActionPacket msg, PlayPayloadContext ctx) {
        ctx.workHandler().submitAsync(() -> {
            ServerPlayer player = (ServerPlayer) ctx.player().orElse(null);
            if (player == null) return;

            switch (msg.action) {
                case CHARGE -> {
                    System.out.println("Server: Carregando Ki");
                }
                case DECREASE -> {
                    System.out.println("Server: Diminuindo Ki");
                }
                case RESET -> {
                    System.out.println("Server: Resetando Ki");
                }
            }
        });
    }
}
