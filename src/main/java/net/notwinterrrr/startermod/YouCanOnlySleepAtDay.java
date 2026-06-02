package net.notwinterrrr.startermod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.notwinterrrr.startermod.effect.ModEffect;
import net.notwinterrrr.startermod.item.ModItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.network.ServerPlayerEntity;

public class YouCanOnlySleepAtDay implements ModInitializer {
	private final Map<UUID, Integer> windBurstCooldown = new HashMap<>();
	private  final int COOLDOWN_TICKS = 30;
	public static final String MOD_ID = "you-can-only-sleep-at-day";
	@Override
	public void onInitialize() {
		ModItem.registerModItems();
		ModEffect.registerEffects();

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
				checkArmorEffect(player);
				if (player.hasStatusEffect(ModEffect.AIR_EFFECT)) {
					applyWindBurst(player);
				}

				// block kill check
				BlockPos pos = player.getBlockPos();
				ServerWorld world = server.getOverworld();
				if (world.getBlockState(pos).getBlock() == ModBlocks.MY_BLOCK ||
						world.getBlockState(pos.down()).getBlock() == ModBlocks.MY_BLOCK) {
					player.damage(server.getOverworld(), world.getDamageSources().magic(), Float.MAX_VALUE);
				}
			}
		});
	}

	private void checkArmorEffect(ServerPlayerEntity player) {
		boolean wearingArmorPiece = isWearingAirArmor(player);
		if (wearingArmorPiece && !player.hasStatusEffect(ModEffect.AIR_EFFECT)) {
			player.addStatusEffect(new StatusEffectInstance(
					ModEffect.AIR_EFFECT, 1000, 3, false, false, false
			));
		} else if (!wearingArmorPiece) {
			player.removeStatusEffect(ModEffect.AIR_EFFECT);
		}
	}

	private void applyWindBurst(ServerPlayerEntity player) {
			if (!player.isSneaking()) return;

			UUID id = player.getUuid();
			int ticksLeft = windBurstCooldown.getOrDefault(id, 0);

			if (ticksLeft > 0) {
				windBurstCooldown.put(id, ticksLeft - 2); // count down
				return;
			}

			// apply burst
			Vec3d current = player.getVelocity();
			player.setVelocity(current.x, 1.2, current.z);
			player.networkHandler.sendPacket(new EntityVelocityUpdateS2CPacket(player));

			windBurstCooldown.put(id, COOLDOWN_TICKS);
		}

	private boolean isWearingAirArmor(ServerPlayerEntity player) {
		ItemStack legs = player.getEquippedStack(EquipmentSlot.LEGS);
		return legs.isOf(ModItem.AIR_PANTS);
	}


}