package net.notwinterrrr.startermod.item;

import java.util.Optional;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.notwinterrrr.startermod.ModBlocks;
import net.notwinterrrr.startermod.YouCanOnlySleepAtDay;
import static net.minecraft.registry.Registry.register;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
public class ModItem {

    public static Item AIR_PANTS;

    public static void registerModItems() {
        ModBlocks.registerModBlocks();

        AIR_PANTS = Registry.register(
                Registries.ITEM,
                Identifier.of(YouCanOnlySleepAtDay.MOD_ID, "air_leggings"),
                new Item(new Item.Settings()
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM,
                                Identifier.of(YouCanOnlySleepAtDay.MOD_ID, "air_leggings")))
                        .component(DataComponentTypes.EQUIPPABLE,
                                EquippableComponent.builder(EquipmentSlot.LEGS)
                                        .equipSound(SoundEvents.ITEM_ARMOR_EQUIP_LEATHER)
                                        .build())
                        .component(DataComponentTypes.ATTRIBUTE_MODIFIERS,
                                AttributeModifiersComponent.builder()
                                        .add(EntityAttributes.ARMOR,
                                                new EntityAttributeModifier(
                                                        Identifier.of(YouCanOnlySleepAtDay.MOD_ID, "armor.air_leggings"),
                                                        6.0,
                                                        EntityAttributeModifier.Operation.ADD_VALUE),
                                                AttributeModifierSlot.LEGS)
                                        .build())
                )
        );

        Registry.register(
                Registries.ITEM,
                Identifier.of(YouCanOnlySleepAtDay.MOD_ID, "my_block"),
                new BlockItem(ModBlocks.MY_BLOCK, new Item.Settings()
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM,
                                Identifier.of(YouCanOnlySleepAtDay.MOD_ID, "my_block")))
                )
        );
    }
}