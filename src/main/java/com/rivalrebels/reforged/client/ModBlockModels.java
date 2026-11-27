/*
 * Licensed under the Mozilla Public License, v. 2.0.
 */
package com.rivalrebels.reforged.client;

import com.rivalrebels.reforged.RivalRebelsReforged;
import com.rivalrebels.reforged.registry.ModBlocks;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(
    modid = RivalRebelsReforged.MODID,
    value = Side.CLIENT
)
public class ModBlockModels {

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation(
            Item.getItemFromBlock(ModBlocks.BREAD_BOX),
            0,
            new ModelResourceLocation(
                RivalRebelsReforged.MODID + ":bread_box",
                "inventory"
            )
        );
    }
}
