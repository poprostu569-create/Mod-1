package com.example.mod1;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item AK47 = register("ak47");
    public static final Item GLOCK_13 = register("glock_13");
    public static final Item DESERT_EAGLE = register("desert_eagle");
    public static final Item AWP = register("awp");

    private ModItems() {
    }

    private static Item register(String name) {
        return Registry.register(
                Registries.ITEM,
                Identifier.of(Mod1.MOD_ID, name),
                new Item(new Item.Settings().maxCount(1))
        );
    }

    public static void initialize() {
        // Calling this method ensures the item registrations above are initialized.
    }
}
