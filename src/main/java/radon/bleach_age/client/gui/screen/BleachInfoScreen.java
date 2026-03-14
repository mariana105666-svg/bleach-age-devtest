package radon.bleach_age.client.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.GameNarrator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import radon.bleach_age.BleachAge;
import radon.bleach_age.data.BleachDataHandler;
import radon.bleach_age.data.Bloodline;
import radon.bleach_age.data.IBleachData;

public class BleachInfoScreen extends Screen {
    private static final ResourceLocation WINDOW_LOCATION = new ResourceLocation(
            "textures/gui/advancements/window.png");

    private static final int WINDOW_WIDTH = 252;
    private static final int WINDOW_HEIGHT = 140;

    public BleachInfoScreen() {
        super(GameNarrator.NO_TITLE);
    }

    @Override
    public void render(@NotNull GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int left = (this.width - WINDOW_WIDTH) / 2;
        int top = (this.height - WINDOW_HEIGHT) / 2;

        this.renderBackground(graphics);

        // Draw window background
        RenderSystem.enableBlend();
        graphics.blit(WINDOW_LOCATION, left, top, 0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);

        // Title
        Component title = Component.translatable(String.format("gui.%s.info.title", BleachAge.MODID));
        int titleWidth = this.font.width(title);
        graphics.drawString(this.font, title, left + (WINDOW_WIDTH - titleWidth) / 2, top + 6, 0x404040, false);

        // Content area starts at left+9, top+18
        int contentX = left + 15;
        int contentY = top + 28;
        int lineSpacing = 14;

        assert this.minecraft != null;
        Player player = this.minecraft.player;
        if (player == null) return;

        IBleachData cap = player.getCapability(BleachDataHandler.INSTANCE).resolve().orElse(null);

        // Line 1: Dimension
        String dimensionName = formatDimensionName(player.level().dimension().location().getPath());
        Component dimLabel = Component.translatable(String.format("gui.%s.info.dimension", BleachAge.MODID));
        Component dimValue = Component.literal(dimensionName);
        graphics.drawString(this.font, dimLabel, contentX, contentY, 0x3F3F3F, false);
        graphics.drawString(this.font, dimValue, contentX + this.font.width(dimLabel) + 4, contentY, 0x7F5FBF, false);

        // Line 2: Bloodline
        contentY += lineSpacing;
        Component bloodLabel = Component.translatable(String.format("gui.%s.info.bloodline", BleachAge.MODID));
        Component bloodValue;
        if (cap != null && cap.getPrimaryBloodline() != null) {
            Bloodline bloodline = cap.getPrimaryBloodline();
            int color = getBloodlineColor(bloodline);
            bloodValue = bloodline.getName();
            graphics.drawString(this.font, bloodLabel, contentX, contentY, 0x3F3F3F, false);
            graphics.drawString(this.font, bloodValue, contentX + this.font.width(bloodLabel) + 4, contentY, color, false);
        } else {
            bloodValue = Component.literal("Unknown");
            graphics.drawString(this.font, bloodLabel, contentX, contentY, 0x3F3F3F, false);
            graphics.drawString(this.font, bloodValue, contentX + this.font.width(bloodLabel) + 4, contentY, 0x999999, false);
        }

        // Line 3: Potential (extra bloodlines)
        contentY += lineSpacing;
        Component potLabel = Component.translatable(String.format("gui.%s.info.potential", BleachAge.MODID));
        int potential = 0;
        if (cap != null) {
            potential = Math.max(0, cap.getBloodlines().size() - 1);
        }
        Component potValue = Component.literal(String.valueOf(potential));
        graphics.drawString(this.font, potLabel, contentX, contentY, 0x3F3F3F, false);
        graphics.drawString(this.font, potValue, contentX + this.font.width(potLabel) + 4, contentY, 0xCFAF00, false);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private static int getBloodlineColor(Bloodline bloodline) {
        return switch (bloodline) {
            case HUMAN -> 0x7FBF7F;
            case HOLLOW -> 0xBF3F3F;
            case QUINCY -> 0x3F7FBF;
            case REAPER -> 0x9F5FDF;
        };
    }

    private static String formatDimensionName(String path) {
        String[] words = path.split("_");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if (i > 0) sb.append(' ');
            String w = words[i];
            if (!w.isEmpty()) {
                sb.append(Character.toUpperCase(w.charAt(0)));
                if (w.length() > 1) sb.append(w.substring(1));
            }
        }
        return sb.toString();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
