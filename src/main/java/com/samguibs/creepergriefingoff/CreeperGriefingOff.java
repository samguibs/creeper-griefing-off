package com.samguibs.creepergriefingoff;

import net.minecraft.world.entity.monster.Creeper;
import net.minecraftforge.event.level.ExplosionEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(CreeperGriefingOff.MOD_ID)
public class CreeperGriefingOff {

    public static final String MOD_ID = "creeper_griefing_off";

    public CreeperGriefingOff() {
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ForgeEvents {

        @SubscribeEvent
        public static void onExplosionDetonate(ExplosionEvent.Detonate event) {
            if (event.getExplosion().getIndirectSourceEntity() instanceof Creeper) {
                event.getAffectedBlocks().clear();
            }
        }
    }
}