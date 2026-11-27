package com.rivalrebels.reforged;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = RivalRebelsReforged.MODID,
    name = RivalRebelsReforged.NAME,
    version = RivalRebelsReforged.VERSION,
    acceptedMinecraftVersions = "[1.12.2]"
)
public class RivalRebelsReforged {

    public static final String MODID = "rivalrebelsreforged";
    public static final String NAME = "Rival Rebels Reforged";
    public static final String VERSION = "0.1.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        event.getModLog().info("Rival Rebels Reforged: pre-initialization");
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        org.apache.logging.log4j.LogManager.getLogger().info("Rival Rebels Reforged initialized!");
    }
}
