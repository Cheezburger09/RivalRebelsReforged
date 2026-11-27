/*
 * Copyright (c) 2012, 2016 Rodol Phito.
 * Derived from the original Rival Rebels Mod.
 * Licensed under the Mozilla Public License, v. 2.0.
 */
package com.rivalrebels.reforged.registry;

import com.rivalrebels.reforged.RivalRebelsReforged;
import com.rivalrebels.reforged.block.BlockBreadBox;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = RivalRebelsReforged.MODID)
public class ModBlocks {

    public static final Block BREAD_BOX = new BlockBreadBox();

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(BREAD_BOX);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        ItemBlock itemBlock = new ItemBlock(BREAD_BOX);
        itemBlock.setRegistryName(BREAD_BOX.getRegistryName());
        event.getRegistry().register(itemBlock);
    }
}
