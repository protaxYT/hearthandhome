package com.protaxyt.hearthandhome.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class FireplaceBlock extends Block {
    public FireplaceBlock() {
        super(BlockBehaviour.Properties.of() 
            .mapColor(MapColor.STONE) 
            .sound(SoundType.STONE) 
            .strength(2.0f, 3.0f) 
            .lightLevel(state -> 15) 
        );
    }
}