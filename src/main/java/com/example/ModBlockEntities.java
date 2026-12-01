package com.example;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ModBlockEntities {
	public static final BlockEntityType<DragonShulkerBlockEntity> DRAGON_SHULKER = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE,
			ExampleMod.id("dragon_shulker"),
			FabricBlockEntityTypeBuilder.create(DragonShulkerBlockEntity::new, ModBlocks.DRAGON_SHULKER).build());

	private ModBlockEntities() {
	}

	public static void initialize() {
	}
}
