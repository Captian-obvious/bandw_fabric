package com.superduperdev2.bandw.item;

import com.superduperdev2.bandw.Defiance;
import com.superduperdev2.bandw.block.ModBlocks;
import com.superduperdev2.bandw.item.magic.MagicItems;
import com.superduperdev2.bandw.item.tec.TecItems;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.text.Text;
import net.minecraft.block.Block;

public class ModItemGroups {
    public static final RegistryKey<ItemGroup> BANDW_ITEMS=registerItemGroup("bandw_items", new ItemStack(ModItems.BANISHED_MARK));
    public static final RegistryKey<ItemGroup> BANDW_BLOCKS=registerItemGroup("bandw_blocks", new ItemStack(ModBlocks.CORRUPTED_GRASS_BLOCK.asItem()));
    public static final RegistryKey<ItemGroup> BANDW_TEC=registerItemGroup("bandw_tec", new ItemStack(TecItems.TEC_DUST));
    private static RegistryKey<ItemGroup> keyOfItemGroup(String name){
        return RegistryKey.of(Registries.ITEM_GROUP.getKey(), Identifier.of(Defiance.MOD_ID, name));
    };
    private static RegistryKey<ItemGroup> registerItemGroup(String name, ItemStack icon){
        RegistryKey<ItemGroup> key=keyOfItemGroup(name);
        Registry.register(Registries.ITEM_GROUP,key,FabricItemGroup.builder().icon(() -> icon).displayName(Text.translatable("itemGroup."+name)).build());
        return key;
    };
    public static void registerItemGroups(){
        Defiance.LOGGER.info("Registering item groups for " + Defiance.MOD_ID);
        Defiance.LOGGER.info("Registering Item Group Contents for " + Defiance.MOD_ID);
        Block[] blocks={
            ModBlocks.DARK_LOG,
            ModBlocks.DEAD_DARK_LOG,
            ModBlocks.DARK_BARK,
            ModBlocks.DARK_PLANKS,
            ModBlocks.DARK_BRICKS,
            ModBlocks.LIGHT_PLANKS,
            ModBlocks.LIGHT_PLANK_SLAB,
            ModBlocks.LIGHT_PLANK_STAIRS,
            ModBlocks.LIGHT_BRICKS,
            ModBlocks.LIGHT_BRICK_SLAB,
            ModBlocks.LIGHT_BRICK_STAIRS,
            ModBlocks.LIGHT_BRICK_WALL,
            ModBlocks.PURE_LIGHT_BRICKS,
            ModBlocks.LIGHT_CHISELED_BRICKS,
            ModBlocks.CRACKED_LIGHT_BRICKS,
            ModBlocks.CRACKED_LIGHT_BRICK_SLAB,
            ModBlocks.CRACKED_LIGHT_BRICK_STAIRS,
            ModBlocks.CRACKED_LIGHT_BRICK_WALL,
            ModBlocks.LIGHT_TILES,
            ModBlocks.LIGHT_TILE_SLAB,
            ModBlocks.LIGHT_TILE_STAIRS,
            ModBlocks.LIGHT_TILE_WALL,
            ModBlocks.CRACKED_LIGHT_TILES,
            ModBlocks.CRACKED_LIGHT_TILE_SLAB,
            ModBlocks.CRACKED_LIGHT_TILE_STAIRS,
            ModBlocks.CRACKED_LIGHT_TILE_WALL,
            ModBlocks.LIGHT_IRON_BLOCK,
            ModBlocks.PURIFIED_COBBLESTONE,
            ModBlocks.PURIFIED_STONE,
            ModBlocks.PURIFIED_SAND,
            ModBlocks.PURIFIED_GRAVEL,
            ModBlocks.PURIFIED_DIRT,
            ModBlocks.PURIFIED_GRASS_BLOCK,
            ModBlocks.CORRUPTED_COBBLESTONE,
            ModBlocks.CORRUPTED_STONE,
            ModBlocks.CORRUPTED_SAND,
            ModBlocks.CORRUPTED_GRAVEL,
            ModBlocks.CONDENSED_CORRUPTION,
            ModBlocks.CORRUPTED_DIRT,
            ModBlocks.CORRUPTED_GRASS_BLOCK,
            ModBlocks.SHIELD_OF_LIGHT_BLOCK
        };
        Item[] items={
            ModItems.BLADE_OF_INFINITE_SORROW,
            ModItems.HALFSHADE_BLADE,
            ModItems.CASSHEN,
            ModItems.KYPERITE_BOW,
            ModItems.BLADE_OF_KARMA,
            ModItems.BLADE_OF_LIGHT,
            ModItems.BLADE_OF_DARKNESS,
            ModItems.BANISHED_MARK,
            ModItems.EMBERS_FLAME,
            ModItems.REALITY_WARPER,
            ModItems.GUARDIAN_MARK,
            ModItems.DARK_ENDER_PEARL,
            ModItems.PURE_DIVINITY,
            ModItems.HALFSHADE_INGOT,
            ModItems.HALFSHADE_NUGGET,
            ModItems.HALFSHADE_STICK,
            ModItems.LIGHT_STICK,
            ModItems.LIGHT_ROD,
            ModItems.LIGHT_PLATE,
            ModItems.LIGHT_SHARD,
            ModItems.LIGHT_IRON_INGOT,
            ModItems.RAW_LIGHT_ORE,
            ModItems.BURNT_FLESH,
            ModItems.WORM_MEAT,
            ModItems.COOKED_WORM_MEAT,
            ModItems.DARK_BONE,
            ModItems.DARK_BONEMEAL,
            ModItems.DARK_POUCH,
            ModItems.DARK_SPIDER_EYE,
            ModItems.DARK_STRING,
            ModItems.DARK_LEATHER,
            ModItems.DARK_SHARD,
            MagicItems.SCROLL
        };
        Item[] tec_items={
            TecItems.TEC_DUST,
            TecItems.TEC_GEARBOX,
            TecItems.TEC_CHIP_BASE,
            TecItems.TEC_COMPUTER_CHIP,
            TecItems.TEC_COMPUTER_BOX,
            TecItems.IRON_ROD,
            TecItems.IRON_HOOK,
            TecItems.IRON_BASE,
            TecItems.LASER_TURRET,
            TecItems.LASER_TURRET_HEAD,
            TecItems.TURRET_BASE,
            TecItems.TURRET_BOX,
            TecItems.TURRET_JOINTS,
            TecItems.LIGHT_REPULSOR
        };
        Item[] spawn_eggs={
            ModItems.DARK_ZOMBIE_SPAWN_EGG,
            ModItems.DARK_ENDERMAN_SPAWN_EGG,
            ModItems.WALKER_SPAWN_EGG
        };
        ItemGroupEvents.modifyEntriesEvent(ModItemGroups.BANDW_ITEMS).register(itemGroup -> {
            for (Item item : items) {
                itemGroup.add(item);
            };
        });
        ItemGroupEvents.modifyEntriesEvent(ModItemGroups.BANDW_TEC).register(itemGroup -> {
            for (Item item : tec_items) {
                itemGroup.add(item);
            };
        });
        ItemGroupEvents.modifyEntriesEvent(ModItemGroups.BANDW_BLOCKS).register(itemGroup -> {
            for (Block block : blocks) {
                itemGroup.add(block.asItem());
            };
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(itemGroup -> {
            for (Item item : spawn_eggs) {
                itemGroup.add(item);
            };
        });
    };
};
