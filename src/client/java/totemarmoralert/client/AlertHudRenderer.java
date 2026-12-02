package totemarmoralert.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.Items;

public final class AlertHudRenderer {
    private static final int PANEL_HEIGHT = 24;
    private static final int ARMOR_PANEL_WIDTH = 76;
    private static final int TOTEM_PANEL_WIDTH = 112;
    private static final int PANEL_GAP = 6;
    private static final int BACKGROUND_COLOR = 0x80000000;

    private AlertHudRenderer() {
    }

    public static void render(GuiGraphicsExtractor context, DeltaTracker tickCounter) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.gui.hud.isHidden()
                || (!AlertScanner.isArmorLow && !AlertScanner.isTotemAlert)) {
            return;
        }

        int armorWidth = AlertScanner.isArmorLow ? ARMOR_PANEL_WIDTH : 0;
        int totemWidth = AlertScanner.isTotemAlert ? TOTEM_PANEL_WIDTH : 0;
        int totalWidth = armorWidth + totemWidth
                + (armorWidth > 0 && totemWidth > 0 ? PANEL_GAP : 0);
        int centerX = context.guiWidth() / 2;
        int baseY = context.guiHeight() - 62;
        int left = centerX - totalWidth / 2;
        boolean flash = (System.currentTimeMillis() / 350) % 2 == 0;

        if (AlertScanner.isArmorLow) {
            renderArmorAlert(context, left, baseY, flash);
            left += ARMOR_PANEL_WIDTH + (AlertScanner.isTotemAlert ? PANEL_GAP : 0);
        }

        if (AlertScanner.isTotemAlert) {
            renderTotemAlert(context, left, baseY, flash);
        }
    }

    private static void renderArmorAlert(GuiGraphicsExtractor context, int x, int y, boolean flash) {
        context.fill(x, y, x + ARMOR_PANEL_WIDTH, y + PANEL_HEIGHT, BACKGROUND_COLOR);
        context.item(AlertScanner.criticalArmorStack, x + 4, y + 4);

        int percent = Math.round(AlertScanner.lowestArmorRatio * 100.0f);
        int color = flash ? 0xFFFF3333 : 0xFFFFAA00;
        context.text(Minecraft.getInstance().font, percent + "%!", x + 26, y + 8, color, true);
    }

    private static void renderTotemAlert(GuiGraphicsExtractor context, int x, int y, boolean flash) {
        context.fill(x, y, x + TOTEM_PANEL_WIDTH, y + PANEL_HEIGHT, BACKGROUND_COLOR);
        context.item(Items.TOTEM_OF_UNDYING.getDefaultInstance(), x + 4, y + 4);

        String text;
        int color;
        if (AlertScanner.totalTotems > 0 && !AlertScanner.hasTotemInOffhand) {
            text = "NO OFFHAND!";
            color = flash ? 0xFFFFFF33 : 0xFFFF3333;
        } else {
            text = "TOTEM: " + AlertScanner.totalTotems;
            color = flash ? 0xFFFF3333 : 0xFFFFFFFF;
        }
        context.text(Minecraft.getInstance().font, text, x + 26, y + 8, color, true);
    }
}