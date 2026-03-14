package radon.bleach_age.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public class ClientWrapper {
    public static @Nullable Player getPlayer() {
        return Minecraft.getInstance().player;
    }
}
