package radon.bleach_age.world.dimension;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import radon.bleach_age.BleachAge;

public class BleachDimensions {
    public static final ResourceKey<Level> HUECO_MUNDO_KEY = ResourceKey.create(Registries.DIMENSION,
            new ResourceLocation(BleachAge.MODID, "hueco_mundo"));
    public static final ResourceKey<DimensionType> HUECO_MUNDO_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
            HUECO_MUNDO_KEY.registry());
}
