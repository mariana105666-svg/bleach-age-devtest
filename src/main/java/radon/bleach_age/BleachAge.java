package radon.bleach_age;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import radon.bleach_age.entity.BleachEntities;
import radon.bleach_age.entity.HollowEntity;
import radon.bleach_age.network.PacketHandler;

@Mod(BleachAge.MODID)
public class BleachAge {
    public static final String MODID = "bleach_age";

    public BleachAge() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::onCommonSetup);
        modEventBus.addListener(this::onEntityAttributeCreation);
        BleachEntities.register(modEventBus);
    }

    private void onCommonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(PacketHandler::register);
    }

    private void onEntityAttributeCreation(final EntityAttributeCreationEvent event) {
        event.put(BleachEntities.HOLLOW.get(), HollowEntity.createAttributes().build());
    }
}
