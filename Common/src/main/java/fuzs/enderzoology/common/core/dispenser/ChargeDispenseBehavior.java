package fuzs.enderzoology.common.core.dispenser;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fuzs.enderzoology.common.world.entity.item.PrimedCharge;
import fuzs.enderzoology.common.world.level.EnderExplosionType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;

public record ChargeDispenseBehavior(EnderExplosionType explosionType) implements DispenseBehavior {
    public static final MapCodec<ChargeDispenseBehavior> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> {
        return instance.group(EnderExplosionType.CODEC.fieldOf("explosion_type")
                        .forGetter(ChargeDispenseBehavior::explosionType))
                .apply(instance, ChargeDispenseBehavior::new);
    });

    @Override
    public DispenseBehavior.DispenseResult execute(BlockSource source, ItemStack dispensed) {
        Level level = source.level();
        BlockPos pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
        PrimedTnt primedTnt = new PrimedCharge(level,
                pos.getX() + 0.5,
                pos.getY(),
                pos.getZ() + 0.5,
                null,
                this.explosionType);
        level.addFreshEntity(primedTnt);
        level.playSound(null,
                primedTnt.getX(),
                primedTnt.getY(),
                primedTnt.getZ(),
                SoundEvents.TNT_PRIMED,
                SoundSource.BLOCKS,
                1.0F,
                1.0F);
        level.gameEvent(null, GameEvent.ENTITY_PLACE, pos);
        dispensed.shrink(1);
        return DispenseBehavior.DispenseResult.success(dispensed);
    }

    @Override
    public MapCodec<ChargeDispenseBehavior> codec() {
        return MAP_CODEC;
    }
}
