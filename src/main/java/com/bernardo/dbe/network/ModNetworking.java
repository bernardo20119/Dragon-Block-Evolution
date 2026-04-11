package com.bernardo.dbe.network;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class ModNetworking {

    public static void register(IEventBus bus) {
        bus.addListener(ModNetworking::registerPackets);
    }

    private static void registerPackets(final net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(
                KiActionPacket.class,
                KiActionPacket::encode,
                KiActionPacket::decode,
                KiActionPacket::handle
        );
    }
}
