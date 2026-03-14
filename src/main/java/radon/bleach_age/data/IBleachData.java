package radon.bleach_age.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.capabilities.AutoRegisterCapability;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

@AutoRegisterCapability
public interface IBleachData {

    void init(LivingEntity owner);

    void tick(LivingEntity owner);

    void generate(ServerPlayer owner);

    boolean isInitialized();

    @Nullable
    Bloodline getPrimaryBloodline();

    void setPrimaryBloodline(@Nullable Bloodline bloodline);

    Set<Bloodline> getBloodlines();

    boolean hasBloodline(Bloodline bloodline);

    void addBloodline(Bloodline bloodline);

    void removeBloodline(Bloodline bloodline);

    CompoundTag serializeNBT();

    void deserializeNBT(CompoundTag nbt);
}
