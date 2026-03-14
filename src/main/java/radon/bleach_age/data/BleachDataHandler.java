package radon.bleach_age.data;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import radon.bleach_age.BleachAge;
import radon.bleach_age.network.PacketHandler;
import radon.bleach_age.network.SyncBleachDataS2CPacket;

@Mod.EventBusSubscriber(modid = BleachAge.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class BleachDataHandler {
    public static Capability<IBleachData> INSTANCE = CapabilityManager.get(new CapabilityToken<>() {});

    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            BleachDataProvider provider = new BleachDataProvider();
            IBleachData cap = provider.getCapability(INSTANCE).resolve().orElseThrow();
            cap.init((LivingEntity) event.getObject());
            event.addCapability(BleachDataProvider.IDENTIFIER, provider);
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        Player original = event.getOriginal();
        Player player = event.getEntity();

        original.reviveCaps();

        IBleachData oldCap = original.getCapability(INSTANCE).resolve().orElseThrow();
        IBleachData newCap = player.getCapability(INSTANCE).resolve().orElseThrow();

        newCap.deserializeNBT(oldCap.serializeNBT());

        if (!player.level().isClientSide) {
            PacketHandler.sendToClient(new SyncBleachDataS2CPacket(newCap.serializeNBT()), (ServerPlayer) player);
        }

        original.invalidateCaps();
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            IBleachData cap = player.getCapability(INSTANCE).resolve().orElseThrow();

            if (!cap.isInitialized()) {
                cap.generate(player);

                // Teleport Hollow players to Hueco Mundo on first join
                if (cap.getPrimaryBloodline() == Bloodline.HOLLOW) {
                    net.minecraft.server.level.ServerLevel huecoMundo = player.server.getLevel(
                            radon.bleach_age.world.dimension.BleachDimensions.HUECO_MUNDO_KEY);
                    if (huecoMundo != null) {
                        player.teleportTo(huecoMundo, 0.5, 65, 0.5, player.getYRot(), player.getXRot());
                    }
                }
            }

            PacketHandler.sendToClient(new SyncBleachDataS2CPacket(cap.serializeNBT()), player);
        }
    }

    @SubscribeEvent
    public static void onPlayerChangeDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            IBleachData cap = player.getCapability(INSTANCE).resolve().orElseThrow();
            PacketHandler.sendToClient(new SyncBleachDataS2CPacket(cap.serializeNBT()), player);
        }
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            IBleachData cap = player.getCapability(INSTANCE).resolve().orElseThrow();
            PacketHandler.sendToClient(new SyncBleachDataS2CPacket(cap.serializeNBT()), player);
        }
    }

    public static class BleachDataProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
        public static ResourceLocation IDENTIFIER = new ResourceLocation(BleachAge.MODID, "bleach_data");

        private IBleachData cap = null;
        private final LazyOptional<IBleachData> optional = LazyOptional.of(this::create);

        private IBleachData create() {
            if (this.cap == null) {
                this.cap = new BleachData();
            }
            return this.cap;
        }

        @Override
        public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
            return cap == INSTANCE ? this.optional.cast() : LazyOptional.empty();
        }

        @Override
        public CompoundTag serializeNBT() {
            return this.create().serializeNBT();
        }

        @Override
        public void deserializeNBT(CompoundTag nbt) {
            this.create().deserializeNBT(nbt);
        }
    }
}
