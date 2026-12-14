package com.shynieke.statues.blocks.statues;

import com.shynieke.statues.blocks.AbstractStatueBase;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class TadpoleStatueBlock extends AbstractStatueBase {

	private static final VoxelShape SHAPE = Block.box(1.0D, 1.0D, 0.0D, 15.0D, 2.0D, 15.0D);

	public TadpoleStatueBlock(Properties properties) {
		super(properties.sound(BlockSoundSets.STONE).isRedstoneConductor(TadpoleStatueBlock::isntSolid));
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	public SoundEvent getSound(BlockState state) {
		return SoundEvents.TADPOLE_FLOP;
	}

	@Override
	public EntityType<?> getEntity() {
		return EntityTypes.TADPOLE;
	}

	private static boolean isntSolid(BlockState state, BlockGetter getter, BlockPos pos) {
		return false;
	}
}
