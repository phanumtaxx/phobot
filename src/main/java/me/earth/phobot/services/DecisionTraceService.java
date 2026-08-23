package me.earth.phobot.services;

import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import me.earth.pingbypass.PingBypass;
import net.minecraft.network.chat.Component;

import java.util.function.BooleanSupplier;

/**
 * Central switchboard for low-volume decision traces used while improving Phobot's bot logic.
 */
@Slf4j
public class DecisionTraceService {
    private static final BooleanSupplier FALSE = () -> false;

    private final PingBypass pingBypass;
    @Setter
    private BooleanSupplier enabled = FALSE;
    @Setter
    private BooleanSupplier chat = FALSE;
    @Setter
    private BooleanSupplier bot = FALSE;
    @Setter
    private BooleanSupplier path = FALSE;
    @Setter
    private BooleanSupplier combat = FALSE;

    public DecisionTraceService(PingBypass pingBypass) {
        this.pingBypass = pingBypass;
    }

    public void traceBot(String message) {
        trace("Bot", message, bot);
    }

    public void tracePath(String message) {
        trace("Path", message, path);
    }

    public void traceCombat(String message) {
        trace("Combat", message, combat);
    }

    private void trace(String category, String message, BooleanSupplier categoryEnabled) {
        if (!isEnabled(enabled) || !isEnabled(categoryEnabled)) {
            return;
        }

        String formatted = "[PhobotTrace/" + category + "] " + message;
        log.info(formatted);
        if (isEnabled(chat)) {
            pingBypass.getChat().sendWithoutLogging(Component.literal(formatted), "PhobotTrace" + category);
        }
    }

    private boolean isEnabled(BooleanSupplier supplier) {
        try {
            return supplier != null && supplier.getAsBoolean();
        } catch (RuntimeException ignored) {
            return false;
        }
    }

}
