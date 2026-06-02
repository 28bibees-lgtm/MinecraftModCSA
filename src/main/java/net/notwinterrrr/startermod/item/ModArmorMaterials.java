package net.notwinterrrr.startermod.item;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.item.Item;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.notwinterrrr.startermod.YouCanOnlySleepAtDay;

import java.util.Map;

public class ModArmorMaterials { //registers item in game

    // 1. Repair tag - declared first
    public static final TagKey<Item> REPAIRS_AIR_PANTS = TagKey.of(
            RegistryKeys.ITEM,
            Identifier.of(YouCanOnlySleepAtDay.MOD_ID, "repairs_air_pants"));

    // 2. Equipment asset key - declared second
    public static final RegistryKey<EquipmentAsset> AIR_PANTS_MATERIAL_KEY =
            RegistryKey.of(
                    RegistryKey.ofRegistry(Identifier.of("minecraft", "equipment_asset")),
                    Identifier.of(YouCanOnlySleepAtDay.MOD_ID, "air_pants"));

    // 3. ArmorMaterial last - can now reference the fields above
    public static final ArmorMaterial INSTANCE = new ArmorMaterial( //Attributes for armor
            15,
            Map.of(
                    EquipmentType.HELMET, 2,
                    EquipmentType.CHESTPLATE, 5,
                    EquipmentType.LEGGINGS, 6,
                    EquipmentType.BOOTS, 2
            ),
            5,
            SoundEvents.ITEM_ARMOR_EQUIP_IRON,
            0.0F,
            0.0F,
            REPAIRS_AIR_PANTS,
            AIR_PANTS_MATERIAL_KEY
    );
}