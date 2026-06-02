package net.notwinterrrr.startermod;
import net.notwinterrrr.startermod.YouCanOnlySleepAtDay;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.block.Block;
import net.minecraft.block.AbstractBlock;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block MY_BLOCK = new Block(         //sets attributes of block in game
            AbstractBlock.Settings.create()
                    .strength(2.0f)
                    .requiresTool()
                    .registryKey(RegistryKey.of(RegistryKeys.BLOCK,
                            Identifier.of("you-can-only-sleep-at-day", "my_block")))
    );

    public static void registerModBlocks() { //registers block in game
        Registry.register(
                Registries.BLOCK,
                Identifier.of(YouCanOnlySleepAtDay.MOD_ID, "my_block"),
                MY_BLOCK
        );
    }
}
