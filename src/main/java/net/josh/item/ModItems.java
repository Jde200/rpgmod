package net.josh.item;

import net.josh.Blowingupmonkeys;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

public class ModItems {

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Blowingupmonkeys.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Blowingupmonkeys.LOGGER.info("Registering mod Item for " + Blowingupmonkeys.MOD_ID);

    }
}
