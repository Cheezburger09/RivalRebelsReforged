/*
 * Copyright (c) 2012, 2016 Rodol Phito.
 *
 * This file is derived from the original Rival Rebels Mod.
 * Original project: http://RivalRebels.com/
 *
 * Licensed under the Mozilla Public License, v. 2.0.
 * https://www.mozilla.org/en-US/MPL/2.0/
 */
package com.rivalrebels.reforged.block;

import com.rivalrebels.reforged.RivalRebelsReforged;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockBreadBox extends Block {

    public BlockBreadBox() {
        super(Material.IRON);
        setRegistryName(RivalRebelsReforged.MODID, "bread_box");
        setUnlocalizedName(RivalRebelsReforged.MODID + ".bread_box");
        setHardness(2.0F);
        setResistance(5.0F);
    }

    @Override
    public boolean onBlockActivated(
            World world,
            BlockPos pos,
            net.minecraft.block.state.IBlockState state,
            EntityPlayer player,
            EnumHand hand,
            EnumFacing facing,
            float hitX,
            float hitY,
            float hitZ) {

        if (world.isRemote) {
            return true;
        }

        if (player.isSneaking()) {
            if (world.setBlockToAir(pos)) {
                EntityItem blockItem = new EntityItem(
                    world,
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5,
                    new ItemStack(this)
                );
                world.spawnEntity(blockItem);
            }
        } else {
            EntityItem bread = new EntityItem(
                world,
                pos.getX() + 0.5,
                pos.getY() + 1.0,
                pos.getZ() + 0.5,
                new ItemStack(Items.BREAD, 1)
            );
            world.spawnEntity(bread);
        }

        return true;
    }
}
