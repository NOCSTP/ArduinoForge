package com.example.arduinomod;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ArduinoMod.MODID)
public class ArduinoMod {
    public static final String MODID = "arduinomod";

    public ArduinoMod() {
        // Реєструємо конфіг
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, ArduinoConfig.SPEC, "arduinomod-common.toml");

        // Реєструємо життєвий цикл
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);

        // Реєструємо цей клас в шині подій Forge (для ServerStoppingEvent)
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        // Ініціалізуємо Arduino, коли клієнт готовий
        event.enqueueWork(() -> {
            ArduinoHandler.init();
        });
    }

    // Закриваємо порт, коли гра вимикається
    @SubscribeEvent
    public void onServerStopping(ServerStoppingEvent event) {
        ArduinoHandler.close();
    }
}