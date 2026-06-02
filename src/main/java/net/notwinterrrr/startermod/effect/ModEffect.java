package net.notwinterrrr.startermod.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

    public class ModEffect {
        public static final RegistryEntry<StatusEffect> AIR_EFFECT = Registry.registerReference(
                Registries.STATUS_EFFECT,
                Identifier.of("you-can-only-sleep-at-day", "air_effect"),
                new AirEffect(StatusEffectCategory.BENEFICIAL, 0x87CEEB) // light blue color
        );

        public static void registerEffects() {
        }
    }