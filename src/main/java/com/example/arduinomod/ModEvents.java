package com.example.arduinomod;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

// @Mod.EventBusSubscriber з value = Dist.CLIENT гарантує, що це працює тільки на клієнті
@Mod.EventBusSubscriber(modid = ArduinoMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ModEvents {

    @SubscribeEvent
    public static void onPlayerHurt(LivingHurtEvent event) {
        // 1. Перевіряємо, чи це взагалі гравець
        if (!(event.getEntity() instanceof Player)) return;

        // 2. Отримуємо локального гравця (того, хто сидить за комп'ютером)
        Player localPlayer = Minecraft.getInstance().player;

        // 3. Перевіряємо, чи сутність, яку вдарили - це ми
        if (localPlayer != null && event.getEntity().getUUID().equals(localPlayer.getUUID())) {
            // Відправляємо сигнал 'D' (Damage)
            ArduinoHandler.sendSignal('D');
        }
    }
}