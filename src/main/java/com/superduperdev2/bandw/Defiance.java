package com.superduperdev2.bandw;

import com.superduperdev2.bandw.block.ModBlocks;
import com.superduperdev2.bandw.entity.ModEntities;
import com.superduperdev2.bandw.entity.effect.ModEffects;
import com.superduperdev2.bandw.fluid.ModFluids;
import com.superduperdev2.bandw.sound.ModSounds;
import com.superduperdev2.bandw.block.entity.ModBlockEntities;
import com.superduperdev2.bandw.component.ModComponents;
import com.superduperdev2.bandw.enchantment.effect.ModEnchantmentEffects;
import com.superduperdev2.bandw.entity.damage.ModDamageSources;
import com.superduperdev2.bandw.world.ModDimensions;
import com.superduperdev2.bandw.world.dimension.ModDimensionTypes;
import com.superduperdev2.bandw.item.ModItemGroups;
import com.superduperdev2.bandw.item.ModItems;
import com.superduperdev2.bandw.potion.ModPotions;
import com.superduperdev2.bandw.entity.ModEntityAttributes;
import com.superduperdev2.bandw.util.CharterContractManager;
import com.superduperdev2.bandw.util.ModChecker;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import net.minecraft.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// MAIN MOD HANDLER AND INITIALIZER - For most things, this is the target initializer, If you need to register things, register them here.
// --Superduperdev2
public class Defiance implements ModInitializer {
    public static boolean isCharterLoaded;
    // Charter hooks
    public static CharterContractManager contract_manager;
    public static Identifier LesserDvinityIdentifier;
    public static Item LESSER_DIVINITY;
    // End Charter Hooks
    public static final String MOD_ID = "bandw";
    public static final String VERSION="2.7.8";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static boolean judgmentEnabled=false;
    @Override
    public void onInitialize() {
        LOGGER.info("Server Initializing...");
        registerModules();
        isCharterLoaded=ModChecker.isModLoaded("charter"); // may or may not work, this will have to be tested on Quilt
        LOGGER.info(isCharterLoaded ? "Charter mod is loaded! Enabling additional features." : "Charter mod is not loaded.");
        if (isCharterLoaded) registerCharterHooks();
        judgmentEnabled=isCharterLoaded;
        LOGGER.info("Server Initialized (Defiance v"+VERSION+")");
    };
    public static void registerModules(){
        ModBlocks.registerBlocks();
        ModBlocks.registerCorruptableBlocks();
        ModBlockEntities.registerBlockEntities();
        ModFluids.registerFluids();
        ModEntityAttributes.registerAttributes();
        ModComponents.registerComponents();
        ModDamageSources.registerDamageSources();
        ModEntities.registerEntities();
        ModDimensions.registerDimensions();
        ModDimensionTypes.registerDimensionTypes();
        ModItems.registerItems();
        ModPotions.registerPotions();
        ModEffects.registerEffects();
        ModSounds.registerSounds();
        ModItemGroups.registerItemGroups();
        ModEnchantmentEffects.registerEnchantmentEffects();
    };
    public static void registerCharterHooks(){
        LOGGER.info("Registering Charter Hooks (contract severing functionality)...");
        contract_manager=new CharterContractManager(isCharterLoaded);
        LesserDvinityIdentifier=Identifier.of("charter","lesser_divinity");
        LOGGER.info("Registered Charter Hooks successfully.");
    };
};
