package com.example.mod1;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Mod1 implements ModInitializer {
    public static final String MOD_ID = "mod1";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(ModItems.AK47);
            entries.add(ModItems.GLOCK_13);
            entries.add(ModItems.DESERT_EAGLE);
            entries.add(ModItems.AWP);
        });
        LOGGER.info("Registered firearm items for Mod 1");
    }
}
