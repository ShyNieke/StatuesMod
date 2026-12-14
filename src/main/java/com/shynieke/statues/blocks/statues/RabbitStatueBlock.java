package com.shynieke.statues.blocks.statues;

import com.shynieke.statues.blocks.AbstractStatueBase;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RabbitStatueBlock extends AbstractStatueBase {
	private static final VoxelShape SHAPE = Block.box(6.0D, 0.0D, 6.0D, 10.0D, 6.5D, 10.0D);

	public RabbitStatueBlock(Properties builder) {
		super(builder.sound(BlockSoundSets.STONE));
	}

	@Override
	public EntityType<?> getEntity() {
		return EntityTypes.RABBIT;
	}

	@Override
	public SoundEvent getSound(BlockState state) {
		return SoundEvents.RABBIT_AMBIENT;
	}

	@Override
	public LivingEntity adjustSpawnedEntity(LivingEntity livingEntity) {
		if (livingEntity instanceof Rabbit rabbit && rabbit.level().getRandom().nextDouble() < 0.2) {
			rabbit.setVariant(Rabbit.Variant.EVIL);
			return rabbit;
		}
		return livingEntity;
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}
}
