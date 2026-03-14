package radon.bleach_age.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import radon.bleach_age.BleachAge;

public class BleachEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,
            BleachAge.MODID);

    public static final RegistryObject<EntityType<HollowEntity>> HOLLOW = ENTITIES.register(
            "hollow",
            () -> EntityType.Builder.of(HollowEntity::new, MobCategory.MONSTER)
                    .sized(1.0F, 4.0F)
                    .build("hollow"));

    public static void register(IEventBus modEventBus) {
        ENTITIES.register(modEventBus);
    }
}
