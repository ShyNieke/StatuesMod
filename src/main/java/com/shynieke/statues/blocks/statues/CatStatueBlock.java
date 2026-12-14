package com.shynieke.statues.blocks.statues;

import com.shynieke.statues.blocks.AbstractStatueBase;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.cow.CowSoundVariants;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CatStatueBlock extends AbstractStatueBase {
	private static final VoxelShape SHAPE = Block.box(4.0D, 0.0D, 4.0D, 10.0D, 6.5D, 10.0D);

	public CatStatueBlock(Properties builder) {
		super(builder.sound(BlockSoundSets.STONE));
	}

	@Override
	public EntityType<?> getEntity() {
		return EntityTypes.CAT;
	}

	@Override
	public SoundEvent getSound(BlockState state) {
		return SoundEvents.CAT_SOUNDS.get(CowSoundVariants.SoundSet.CLASSIC).adultSounds().ambientSound().orElseThrow().value();
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}
}
