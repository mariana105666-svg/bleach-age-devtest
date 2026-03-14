package radon.bleach_age.network;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import radon.bleach_age.client.ClientWrapper;
import radon.bleach_age.data.BleachDataHandler;
import radon.bleach_age.data.IBleachData;

import java.util.function.Supplier;

public class SyncBleachDataS2CPacket {
    private final CompoundTag nbt;

    public SyncBleachDataS2CPacket(CompoundTag nbt) {
        this.nbt = nbt;
    }

    public SyncBleachDataS2CPacket(FriendlyByteBuf buf) {
        this(buf.readNbt());
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeNbt(this.nbt);
    }

    public void handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();

        ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
            Player player = ClientWrapper.getPlayer();

            if (player == null) return;

            IBleachData cap = player.getCapability(BleachDataHandler.INSTANCE).resolve().orElse(null);
            if (cap != null) {
                cap.deserializeNBT(this.nbt);
            }
        }));
        ctx.setPacketHandled(true);
    }
}
