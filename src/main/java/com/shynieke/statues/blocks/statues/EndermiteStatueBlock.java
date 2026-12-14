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

public class EndermiteStatueBlock extends AbstractStatueBase {

	private static final VoxelShape SHAPE = Block.box(0.1, 0, 0.1, 16, 4, 16);

	public EndermiteStatueBlock(Properties properties) {
		super(properties.sound(BlockSoundSets.STONE).isRedstoneConductor(EndermiteStatueBlock::isntSolid));
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	public SoundEvent getSound(BlockState state) {
		return SoundEvents.ENDERMITE_AMBIENT;
	}

	@Override
	public EntityType<?> getEntity() {
		return EntityTypes.ENDERMITE;
	}

	private static boolean isntSolid(BlockState state, BlockGetter getter, BlockPos pos) {
		return false;
	}
}
