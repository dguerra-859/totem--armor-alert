package totemarmoralert.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AlertScanner {

    // Soglie predefinite (in futuro le collegheremo alla GUI di configurazione)
    public static float armorThresholdPercent = 0.15f; // Avvisa sotto il 15% di durabilità
    public static int minTotemsThreshold = 1;          // Avvisa se hai 1 o 0 totem
    public static boolean playSoundAlert = true;

    // Stato attuale letto dall'HUD Renderer
    public static ItemStack criticalArmorStack = ItemStack.EMPTY;
    public static float lowestArmorRatio = 1.0f;
    public static boolean isArmorLow = false;

    public static int totalTotems = 0;
    public static boolean hasTotemInOffhand = false;
    public static boolean isTotemAlert = false;

    private static int soundCooldownTicks = 0;

    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD,
            EquipmentSlot.CHEST,
            EquipmentSlot.LEGS,
            EquipmentSlot.FEET
    };

    public static void tick(Minecraft client) {
        LocalPlayer player = client.player;
        if (player == null || player.isCreative() || player.isSpectator()) {
            resetAlerts();
            return;
        }

        if (soundCooldownTicks > 0) {
            soundCooldownTicks--;
        }

        boolean triggerSound = false;

        // 1. Controllo Armatura
        ItemStack worstPiece = ItemStack.EMPTY;
        float lowestRatio = 1.0f;

        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = player.getItemBySlot(slot);
            if (!stack.isEmpty() && stack.isDamageableItem()) {
                int max = stack.getMaxDamage();
                int current = max - stack.getDamageValue();
                float ratio = (float) current / (float) max;

                if (ratio < lowestRatio) {
                    lowestRatio = ratio;
                    worstPiece = stack;
                }
            }
        }

        if (!worstPiece.isEmpty() && lowestRatio <= armorThresholdPercent) {
            if (!isArmorLow) triggerSound = true; // Suona subito appena entra in zona critica
            isArmorLow = true;
            criticalArmorStack = worstPiece;
            lowestArmorRatio = lowestRatio;
        } else {
            isArmorLow = false;
            criticalArmorStack = ItemStack.EMPTY;
            lowestArmorRatio = 1.0f;
        }

        // 2. Controllo Totem dell'Immortalità
        totalTotems = player.getInventory().countItem(Items.TOTEM_OF_UNDYING);
        hasTotemInOffhand = player.getOffhandItem().is(Items.TOTEM_OF_UNDYING);

        // Scatta l'allarme se:
        // - Hai pochi totem in totale (<= soglia)
        // - OPPURE hai totem nell'inventario ma NON nella mano secondaria (dimenticanza fatale!)
        boolean newTotemAlert = (totalTotems <= minTotemsThreshold) || (totalTotems > 0 && !hasTotemInOffhand);

        if (newTotemAlert && !isTotemAlert) {
            triggerSound = true;
        }
        isTotemAlert = newTotemAlert;

        // 3. Riproduzione suono con cooldown di 5 secondi (100 tick)
        if (playSoundAlert && (isArmorLow || isTotemAlert) && (triggerSound || soundCooldownTicks == 0)) {
            player.playSound(SoundEvents.NOTE_BLOCK_BELL.value(), 0.8f, 1.2f);
            soundCooldownTicks = 100;
        }
    }

    private static void resetAlerts() {
        isArmorLow = false;
        isTotemAlert = false;
        criticalArmorStack = ItemStack.EMPTY;
        lowestArmorRatio = 1.0f;
        totalTotems = 0;
        hasTotemInOffhand = false;
        soundCooldownTicks = 0;
    }
}