package com.orca.rainbowsheep;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.DyeColor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Random;

public class RainbowSheep implements ModInitializer {
    public static final String MOD_ID = "rainbow-sheep";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final Random RANDOM = new Random();

    private static int tickCounter = 0;
    private static final int COLOR_CHANGE_INTERVAL = 100; // 5 seconds = 100 ticks

    @Override
    public void onInitialize() {
        LOGGER.info("Rainbow Sheep mod initialized!");

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            tickCounter++;
            if (tickCounter >= COLOR_CHANGE_INTERVAL) {
                tickCounter = 0;
                for (ServerWorld world : server.getWorlds()) {
                    world.iterateEntities().forEach(entity -> {
                        if (entity instanceof SheepEntity sheep) {
                            DyeColor randomColor = getRandomDyeColor();
                            sheep.setColor(randomColor);
                        }
                    });
                }
            }
        });
    }

    public static DyeColor getRandomDyeColor() {
        DyeColor[] colors = DyeColor.values();
        return colors[RANDOM.nextInt(colors.length)];
    }
}
