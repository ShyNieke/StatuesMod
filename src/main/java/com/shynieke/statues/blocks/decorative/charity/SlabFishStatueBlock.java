package com.shynieke.statues.blocks.decorative.charity;

import com.shynieke.statues.blocks.AbstractBaseBlock;
import com.shynieke.statues.blocks.decorative.IDecorativeStatue;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SlabFishStatueBlock extends AbstractBaseBlock implements IDecorativeStatue {
	private static final VoxelShape SHAPE = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 8.0D, 12.0D);

	public SlabFishStatueBlock(Properties properties) {
		super(properties.sound(BlockSoundSets.STONE));
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}
}
