package radon.bleach_age.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import radon.bleach_age.BleachAge;

public class BleachKeys {
    public static final String KEY_CATEGORY = String.format("key.category.%s", BleachAge.MODID);

    public static final KeyMapping OPEN_BLEACH_MENU = createKeyMapping("open_bleach_menu",
            InputConstants.KEY_P);

    private static KeyMapping createKeyMapping(String name, int keyCode) {
        return new KeyMapping(String.format("key.%s.%s", BleachAge.MODID, name), keyCode, KEY_CATEGORY);
    }
}
