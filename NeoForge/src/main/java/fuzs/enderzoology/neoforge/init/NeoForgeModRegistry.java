package fuzs.enderzoology.neoforge.init;

import fuzs.enderzoology.common.EnderZoology;
import fuzs.enderzoology.neoforge.world.level.block.NeoForgeChargeBlock;
import fuzs.enderzoology.common.world.level.EnderExplosionType;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class NeoForgeModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(EnderZoology.MOD_ID);
    public static final Holder.Reference<Block> CONCUSSION_CHARGE_BLOCK = REGISTRIES.registerBlock("concussion_charge",
            (BlockBehaviour.Properties properties) -> new NeoForgeChargeBlock(EnderExplosionType.CONCUSSION,
                    properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TNT));
    public static final Holder.Reference<Block> CONFUSING_CHARGE_BLOCK = REGISTRIES.registerBlock("confusing_charge",
            (BlockBehaviour.Properties properties) -> new NeoForgeChargeBlock(EnderExplosionType.CONFUSION, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TNT));
    public static final Holder.Reference<Block> ENDER_CHARGE_BLOCK = REGISTRIES.registerBlock("ender_charge",
            (BlockBehaviour.Properties properties) -> new NeoForgeChargeBlock(EnderExplosionType.ENDER, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TNT));

    public static void bootstrap() {
        // NO-OP
    }
}
