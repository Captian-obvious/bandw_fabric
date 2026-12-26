package com.superduperdev2.bandw.item.tec;

// Import necessary classes
import com.superduperdev2.bandw.Defiance;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import java.util.function.Function;

public class TecItems {
    public static final Item TEC_DUST=register("tec_dust",Item::new,new Item.Settings().maxCount(64));
    public static final Item IRON_ROD=register("iron_rod",Item::new,new Item.Settings().maxCount(64));
    public static final Item IRON_HOOK=register("iron_hook",Item::new,new Item.Settings().maxCount(64));
    public static final Item IRON_BASE=register("iron_base",Item::new,new Item.Settings().maxCount(64));
    public static final Item TEC_CHIP_BASE=register("tec_chip_base",Item::new,new Item.Settings().maxCount(64));
    public static final Item TEC_COMPUTER_BOX=register("tec_computer_box",Item::new,new Item.Settings().maxCount(64));
    public static final Item TEC_COMPUTER_CHIP=register("tec_computer_chip",Item::new,new Item.Settings().maxCount(64));
    public static final Item TEC_GEARBOX=register("tec_gearbox",Item::new,new Item.Settings().maxCount(64));
    public static final Item TURRET_JOINTS=register("turret_joints",Item::new,new Item.Settings().maxCount(64));
    public static final Item TURRET_BASE=register("turret_base",Item::new,new Item.Settings().maxCount(64));
    public static final Item TURRET_BOX=register("turret_box",Item::new,new Item.Settings().maxCount(64));
    public static final Item LASER_TURRET_HEAD=register("laser_turret_head",Item::new,new Item.Settings().maxCount(64));
    public static final Item LASER_TURRET=register("laser_turret",LaserTurretItem::new,new Item.Settings().maxCount(64));
    public static final Item LIGHT_REPULSOR=register("light_repulsor",LightRepulsorItem::new,new Item.Settings().maxCount(1));
    private static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey=RegistryKey.of(RegistryKeys.ITEM,Identifier.of(Defiance.MOD_ID,name));
        Item item=itemFactory.apply(settings.registryKey(itemKey));
        return Registry.register(Registries.ITEM,itemKey,item);
    };
    public static void registerTecItems(){
        Defiance.LOGGER.info("Registering Tec Items for " + Defiance.MOD_ID);
    };
};