package com.bernardo.dbe;

import com.bernardo.dbe.client.keybind.KeybindHandler;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.bernardo.dbe.network.ModNetworking;

@Mod(DragonBlockEvolution.MODID)
public class DragonBlockEvolution {
    public static final String MODID = "dragonblockevolution";
    public static final Logger LOGGER = LogManager.getLogger();

    public DragonBlockEvolution(IEventBus modEventBus) {
        LOGGER.info("Dragon Block Evolution mod constructor called.");
        modEventBus.addListener(this::onCommonSetup);
        modEventBus.addListener(DragonBlockEvolutionClient::onClientSetup);
        modEventBus.addListener(KeybindHandler::registerKeyMappings);
        modEventBus.addListener(KeybindHandler::onClientTick);
        ModNetworking.register(modEventBus);
    }

    private void onCommonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Dragon Block Evolution common setup complete.");
    }
}
