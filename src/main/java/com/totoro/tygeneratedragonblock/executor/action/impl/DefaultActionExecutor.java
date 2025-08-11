package com.totoro.tygeneratedragonblock.executor.action.impl;

import com.totoro.tygeneratedragonblock.data.ComputeResult;
import com.totoro.tygeneratedragonblock.executor.action.ActionExecutor;
import org.bukkit.entity.Player;

import java.util.Map;

public class DefaultActionExecutor implements ActionExecutor {
    @Override
    public void execute(Map<String, ComputeResult> parseValueMap, String actionText, Player player) {
        actionText = parseValueMap(parseValueMap, actionText);
        if(null == actionText) {
            return;
        }
    }
}
