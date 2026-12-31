package com.superduperdev2.bandw.item;

// Imports
import com.superduperdev2.bandw.Defiance;
import com.superduperdev2.bandw.item.tec.TecItems;
import com.superduperdev2.bandw.item.magic.MagicItems;
import com.superduperdev2.bandw.component.ModComponents;
import com.superduperdev2.bandw.entity.ModEntities;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
// import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.Identifier;
import java.util.function.Function;

public class ModItems {
    //public static final ToolMaterial INFINITE_SORROW_MATERIAL=new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL,455,5.0F,1.5F,22);
    public static final Item PURE_DIVINITY=register("pure_divinity",PureDivinityItem::new,new Item.Settings().maxCount(1).fireproof());
    public static final Item HALFSHADE_STICK=register("halfshade_stick", Item::new, new Item.Settings().maxCount(64));
    public static final Item LIGHT_STICK=register("light_stick", Item::new, new Item.Settings().maxCount(64));
    public static final Item LIGHT_ROD=register("light_rod", Item::new, new Item.Settings().maxCount(64));
    public static final Item LIGHT_PLATE=register("light_plate", Item::new, new Item.Settings().maxCount(64));
    public static final Item LIGHT_SHARD=register("light_shard", Item::new, new Item.Settings().maxCount(64));
    public static final Item LIGHT_IRON_INGOT=register("light_iron_ingot", Item::new, new Item.Settings().maxCount(64));
    public static final Item RAW_LIGHT_ORE=register("raw_light_ore", Item::new, new Item.Settings().maxCount(64));
    public static final Item BURNT_FLESH=register("dark_rotten_flesh",Item::new,new Item.Settings()
        .maxCount(64)
        .food(new FoodComponent.Builder().nutrition(2).saturationModifier(0.5f).build())
    );
    public static final Item WORM_MEAT=register("worm_meat",WormMeatItem::new,new Item.Settings()
        .maxCount(64)
        .food(new FoodComponent.Builder().nutrition(2).saturationModifier(0.5f).build())
    );
    public static final Item COOKED_WORM_MEAT=register("cooked_worm_meat",Item::new,new Item.Settings()
        .maxCount(64)
        .food(new FoodComponent.Builder().nutrition(8).saturationModifier(1.25f).build())
    );
    public static final Item DARK_BONE=register("dark_bone", Item::new, new Item.Settings().maxCount(64));
    public static final Item DARK_SPIDER_EYE=register("dark_spider_eye", Item::new, new Item.Settings().maxCount(63));
    public static final Item DARK_SHARD=register("dark_shard",Item::new,new Item.Settings().maxCount(64));
    public static final Item DARK_STRING=register("dark_string", Item::new, new Item.Settings().maxCount(64));
    public static final Item DARK_BONEMEAL=register("dark_bonemeal", Item::new, new Item.Settings().maxCount(64));
    public static final Item DARK_POUCH=register("dark_pouch", DarkPouchItem::new, new Item.Settings().maxCount(63));
    public static final Item DARK_LEATHER=register("dark_leather", Item::new, new Item.Settings().maxCount(64));
    public static final Item HALFSHADE_INGOT=register("halfshade_ingot", HalfshadeIngotItem::new, new Item.Settings().maxCount(64));
    public static final Item HALFSHADE_NUGGET=register("halfshade_nugget", Item::new, new Item.Settings().maxCount(64));
    public static final Item HALFSHADE_UPGRADE=register("halfshade_upgrade", Item::new, new Item.Settings().maxCount(1)); // Halfshade upgrade item, should be a smithing template later but for testing.....
    public static final Item BANISHED_MARK=register("banished_mark",MarkOfTheBanishedItem::new,new Item.Settings().maxCount(1));
    public static final Item GUARDIAN_MARK=register("guardian_mark",MarkOfTheGuardianItem::new,new Item.Settings().maxCount(1));
    public static final Item REALITY_WARPER=register("reality_warper",RealityWarperItem::new,new Item.Settings().maxCount(1));
    public static final Item EMBERS_FLAME=register("embers_flame",EmbersFlameItem::new,new Item.Settings().maxCount(1));
    public static final Item KYPERITE_BOW=register("kyperite_bow",KyperiteBowItem::new,new Item.Settings().maxCount(1).enchantable(1));
    public static final Item DARK_ENDER_PEARL=register("dark_ender_pearl",DarkEnderPearlItem::new,new Item.Settings().maxCount(1));
    public static final Item WALKER_SPAWN_EGG=registerSpawnEgg("walker_spawn_egg", ModEntities.WALKER, 0x000000, 0x808080);
    public static final Item DARK_ENDERMAN_SPAWN_EGG=registerSpawnEgg("dark_enderman_spawn_egg", ModEntities.DARK_ENDERMAN, 0x000000, 0x808080);
    public static final Item DARK_ZOMBIE_SPAWN_EGG=registerSpawnEgg("dark_zombie_spawn_egg", ModEntities.DARK_ZOMBIE, 0x000000, 0x808080);
    public static final RegistryKey<Item> BLADE_OF_INFINITE_SORROW_KEY=keyOfItem("blade_of_infinite_sorrow");
    public static final Item BLADE_OF_INFINITE_SORROW=register(new BladeOfInfiniteSorrowItem(ToolMaterial.DIAMOND, 15, -2.4F, new Item.Settings().enchantable(10).registryKey(BLADE_OF_INFINITE_SORROW_KEY)), BLADE_OF_INFINITE_SORROW_KEY);
    public static final RegistryKey<Item> HALFSHADE_BLADE_KEY=keyOfItem("halfshade_blade");
    public static final Item HALFSHADE_BLADE=register(new HalfshadeBladeItem(ToolMaterial.DIAMOND, 6, -2.4F, new Item.Settings().enchantable(10).registryKey(HALFSHADE_BLADE_KEY)), HALFSHADE_BLADE_KEY);
    public static final RegistryKey<Item> BLADE_OF_LIGHT_KEY=keyOfItem("blade_of_light");
    public static final Item BLADE_OF_LIGHT=register(new BladeOfLightItem(ToolMaterial.DIAMOND, 6, -2.4F, new Item.Settings().enchantable(10).registryKey(BLADE_OF_LIGHT_KEY)), BLADE_OF_LIGHT_KEY);
    public static final RegistryKey<Item> BLADE_OF_DARKNESS_KEY=keyOfItem("blade_of_darkness");
    public static final Item BLADE_OF_DARKNESS=register(new BladeOfDarknessItem(ToolMaterial.DIAMOND, 6, -2.4F, new Item.Settings().enchantable(10).registryKey(BLADE_OF_DARKNESS_KEY)), BLADE_OF_DARKNESS_KEY);
    public static final RegistryKey<Item> BLADE_OF_KARMA_KEY=keyOfItem("blade_of_karma");
    public static final Item BLADE_OF_KARMA=register(new BladeOfKarmaItem(ToolMaterial.DIAMOND, 10, -2.4F, new Item.Settings().enchantable(10).registryKey(BLADE_OF_KARMA_KEY)), BLADE_OF_KARMA_KEY);
    public static final RegistryKey<Item> CASSHEN_KEY=keyOfItem("casshen");
    public static final Item CASSHEN=register(new CasseChainesItem(ToolMaterial.DIAMOND, 10, -2.4F, new Item.Settings().enchantable(10).component(ModComponents.CHARGE_COMPONENT, 0).registryKey(CASSHEN_KEY)), CASSHEN_KEY);
    public static void initialize(){
        System.out.println("Mod Items Initialized!");
        registerItems();
    };
    private static RegistryKey<Item> keyOfItem(String name){
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Defiance.MOD_ID, name));
    };
    private static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey=keyOfItem(name);
        Item item=itemFactory.apply(settings.registryKey(itemKey));
        return Registry.register(Registries.ITEM,itemKey,item);
    };
    private static Item registerSpawnEgg(String name, EntityType<? extends MobEntity> entityType, int primaryColor, int secondaryColor) {
        return register(name, (settings) -> new SpawnEggItem(entityType, settings), new Item.Settings().maxCount(64));
    };
    // private static ItemGroup registerItemGroup(String name,Item iconItem,Text displayName) {
    //     RegistryKey<ItemGroup> key=keyOfItemGroup("bandw_tec");
    //     ItemGroup group=FabricItemGroup.builder()
    //         .icon(() -> new ItemStack(iconItem))
    //         .displayName(displayName)
    //         .build();
    //     return Registry.register(Registries.ITEM_GROUP,key,group);
    // };
    private static Item register(Item item,RegistryKey<Item> key){
        return Registry.register(Registries.ITEM,key,item);
    };
    public static void registerItems(){
        Defiance.LOGGER.info("Registering items for " + Defiance.MOD_ID);
        TecItems.registerTecItems();
        MagicItems.registerMagicItems();
    };
};
