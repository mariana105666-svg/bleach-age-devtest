package radon.bleach_age.client;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import radon.bleach_age.BleachAge;
import radon.bleach_age.client.gui.screen.BleachInfoScreen;
import radon.bleach_age.client.renderer.HollowRenderer;
import radon.bleach_age.entity.BleachEntities;

public class BleachClientEventHandler {

    @Mod.EventBusSubscriber(modid = BleachAge.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
    public static class ForgeEvents {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END)
                return;

            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null)
                return;

            if (BleachKeys.OPEN_BLEACH_MENU.consumeClick()) {
                mc.setScreen(new BleachInfoScreen());
            }
        }
    }

    @Mod.EventBusSubscriber(modid = BleachAge.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ModEvents {
        @SubscribeEvent
        public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
            event.register(BleachKeys.OPEN_BLEACH_MENU);
        }

        @SubscribeEvent
        public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(BleachEntities.HOLLOW.get(), HollowRenderer::new);
        }
    }
}
