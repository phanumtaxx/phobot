package me.earth.phobot.modules.client;

import me.earth.phobot.Phobot;
import me.earth.phobot.modules.PhobotModule;
import me.earth.pingbypass.api.module.impl.Categories;
import me.earth.pingbypass.api.setting.Setting;

/**
 * Enables low-volume trace logging for bot, pathfinding and combat decisions.
 */
public class DecisionTrace extends PhobotModule {
    private final Setting<Boolean> chat = bool("Chat", false, "Also print decision traces in chat.");
    private final Setting<Boolean> bot = bool("Bot", true, "Trace bot target and behaviour decisions.");
    private final Setting<Boolean> path = bool("Path", true, "Trace path search starts and outcomes.");
    private final Setting<Boolean> combat = bool("Combat", true, "Trace combat placement and breaking decisions.");

    public DecisionTrace(Phobot phobot) {
        super(phobot, "DecisionTrace", Categories.CLIENT, "Logs Phobot decision-making for tuning and debugging.");
        phobot.getDecisionTraceService().setEnabled(this::isEnabled);
        phobot.getDecisionTraceService().setChat(() -> chat.getValue());
        phobot.getDecisionTraceService().setBot(() -> bot.getValue());
        phobot.getDecisionTraceService().setPath(() -> path.getValue());
        phobot.getDecisionTraceService().setCombat(() -> combat.getValue());
    }

}
