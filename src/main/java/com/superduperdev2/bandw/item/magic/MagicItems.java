package com.superduperdev2.bandw.item.magic;

import com.superduperdev2.bandw.Defiance;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import java.util.function.Function;

public class MagicItems {
    public static final Item SCROLL=register("scroll",ScrollItem::new,new Item.Settings().maxCount(1));
    private static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey=RegistryKey.of(RegistryKeys.ITEM,Identifier.of(Defiance.MOD_ID,name));
        Item item=itemFactory.apply(settings.registryKey(itemKey));
        return Registry.register(Registries.ITEM,itemKey,item);
    };
    public static void registerMagicItems(){
        Defiance.LOGGER.info("Registering Magic Items for " + Defiance.MOD_ID);
    };
};