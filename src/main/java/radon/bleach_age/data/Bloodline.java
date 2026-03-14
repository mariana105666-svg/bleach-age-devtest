package radon.bleach_age.data;

import net.minecraft.network.chat.Component;
import radon.bleach_age.BleachAge;

public enum Bloodline {
    HUMAN,
    HOLLOW,
    QUINCY,
    REAPER;

    public Component getName() {
        return Component.translatable(String.format("bloodline.%s.%s", BleachAge.MODID,
                this.name().toLowerCase()));
    }
}
