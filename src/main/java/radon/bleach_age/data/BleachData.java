package radon.bleach_age.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import radon.bleach_age.BleachAge;
import radon.bleach_age.network.PacketHandler;
import radon.bleach_age.network.SyncBleachDataS2CPacket;

import java.util.*;

public class BleachData implements IBleachData {

    private boolean initialized = false;
    private @Nullable Bloodline primaryBloodline = null;
    private final Set<Bloodline> bloodlines = new HashSet<>();

    private LivingEntity owner;

    @Override
    public void init(LivingEntity owner) {
        this.owner = owner;
    }

    @Override
    public void tick(LivingEntity owner) {
        // Future use
    }

    @Override
    public void generate(ServerPlayer owner) {
        this.initialized = true;
        this.bloodlines.clear();

        Random random = new Random();

        // Step 1: Roll primary bloodline (equal 1/4 chance)
        Bloodline[] allBloodlines = Bloodline.values();
        this.primaryBloodline = allBloodlines[random.nextInt(allBloodlines.length)];
        this.bloodlines.add(this.primaryBloodline);

        // Step 2: If not HUMAN, roll for additional bloodlines (weighted)
        if (this.primaryBloodline != Bloodline.HUMAN) {
            // 60% = 1 bloodline, 30% = 2 bloodlines, 10% = all 3 bloodlines
            int roll = random.nextInt(100);
            int totalCount;
            if (roll < 60) {
                totalCount = 1;
            } else if (roll < 90) {
                totalCount = 2;
            } else {
                totalCount = 3;
            }

            if (totalCount > 1) {
                // Build pool of other non-HUMAN bloodlines (excluding primary)
                List<Bloodline> pool = new ArrayList<>();
                for (Bloodline b : Bloodline.values()) {
                    if (b != Bloodline.HUMAN && b != this.primaryBloodline) {
                        pool.add(b);
                    }
                }

                // Pick (totalCount - 1) extras from the pool
                Collections.shuffle(pool, random);
                int extrasNeeded = Math.min(totalCount - 1, pool.size());
                for (int i = 0; i < extrasNeeded; i++) {
                    this.bloodlines.add(pool.get(i));
                }
            }
        }

        // Step 3: Send chat messages
        owner.sendSystemMessage(Component.translatable(
                String.format("chat.%s.bloodline.rolled", BleachAge.MODID),
                this.primaryBloodline.getName()));

        if (this.primaryBloodline != Bloodline.HUMAN) {
            int extras = this.bloodlines.size() - 1;
            owner.sendSystemMessage(Component.translatable(
                    String.format("chat.%s.bloodline.potential", BleachAge.MODID),
                    extras));
        }

        // Sync to client
        PacketHandler.sendToClient(new SyncBleachDataS2CPacket(this.serializeNBT()), owner);
    }

    @Override
    public boolean isInitialized() {
        return this.initialized;
    }

    @Override
    public @Nullable Bloodline getPrimaryBloodline() {
        return this.primaryBloodline;
    }

    @Override
    public void setPrimaryBloodline(@Nullable Bloodline bloodline) {
        this.primaryBloodline = bloodline;
    }

    @Override
    public Set<Bloodline> getBloodlines() {
        return Collections.unmodifiableSet(this.bloodlines);
    }

    @Override
    public boolean hasBloodline(Bloodline bloodline) {
        return this.bloodlines.contains(bloodline);
    }

    @Override
    public void addBloodline(Bloodline bloodline) {
        this.bloodlines.add(bloodline);
    }

    @Override
    public void removeBloodline(Bloodline bloodline) {
        this.bloodlines.remove(bloodline);
    }

    // ========== NBT Serialization ==========

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        nbt.putBoolean("initialized", this.initialized);

        if (this.primaryBloodline != null) {
            nbt.putInt("primary_bloodline", this.primaryBloodline.ordinal());
        }

        int[] bloodlineOrdinals = this.bloodlines.stream()
                .mapToInt(Bloodline::ordinal)
                .toArray();
        nbt.putIntArray("bloodlines", bloodlineOrdinals);

        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        this.initialized = nbt.getBoolean("initialized");

        if (nbt.contains("primary_bloodline")) {
            int ordinal = nbt.getInt("primary_bloodline");
            Bloodline[] values = Bloodline.values();
            if (ordinal >= 0 && ordinal < values.length) {
                this.primaryBloodline = values[ordinal];
            }
        }

        this.bloodlines.clear();
        if (nbt.contains("bloodlines")) {
            int[] ordinals = nbt.getIntArray("bloodlines");
            Bloodline[] values = Bloodline.values();
            for (int ordinal : ordinals) {
                if (ordinal >= 0 && ordinal < values.length) {
                    this.bloodlines.add(values[ordinal]);
                }
            }
        }
    }
}
