package fuzs.enderzoology.common.init;

import fuzs.enderzoology.common.EnderZoology;
import fuzs.enderzoology.common.core.dispenser.ChargeDispenseBehavior;
import fuzs.enderzoology.common.world.level.EnderExplosionType;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;

import java.util.List;

public class ModDispenseBehaviors {
    public static final ResourceKey<List<DispenseBehavior>> ENDER_CHARGE_DISPENSE_BEHAVIOR = register("ender_charge");
    public static final ResourceKey<List<DispenseBehavior>> CONFUSING_CHARGE_DISPENSE_BEHAVIOR = register(
            "confusing_charge");
    public static final ResourceKey<List<DispenseBehavior>> CONCUSSION_CHARGE_DISPENSE_BEHAVIOR = register(
            "concussion_charge");

    private static ResourceKey<List<DispenseBehavior>> register(String path) {
        return ResourceKey.create(Registries.DISPENSE_BEHAVIOR, EnderZoology.id(path));
    }

    public static void bootstrap(BootstrapContext<List<DispenseBehavior>> context) {
        context.register(ENDER_CHARGE_DISPENSE_BEHAVIOR,
                List.of(new ChargeDispenseBehavior(EnderExplosionType.ENDER)));
        context.register(CONFUSING_CHARGE_DISPENSE_BEHAVIOR,
                List.of(new ChargeDispenseBehavior(EnderExplosionType.CONFUSION)));
        context.register(CONCUSSION_CHARGE_DISPENSE_BEHAVIOR,
                List.of(new ChargeDispenseBehavior(EnderExplosionType.CONCUSSION)));
    }
}
