package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;

public class DragonSwordAbility {
	private static final int COOLDOWN_TICKS = 300;
	private static final Map<UUID, Long> LAST_USE = new HashMap<>();

	public static void initialize() {
		UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
			if (!(level instanceof ServerLevel)) {
				return InteractionResult.PASS;
			}
			if (!player.getItemInHand(hand).is(ModItems.DRAGON_SWORD)) {
				return InteractionResult.PASS;
			}
			if (!(entity instanceof LivingEntity)) {
				return InteractionResult.PASS;
			}

			long now = level.getGameTime();
			Long last = LAST_USE.get(player.getUUID());
			if (last != null && now - last < COOLDOWN_TICKS) {
				return InteractionResult.FAIL;
			}
			LAST_USE.put(player.getUUID(), now);

			player.displayClientMessage(Component.literal("Dragon Sword aktif!"), true);
			return InteractionResult.SUCCESS;
		});
	}
}
