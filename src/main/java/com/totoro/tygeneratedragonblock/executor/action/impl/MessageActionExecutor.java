package com.totoro.tygeneratedragonblock.executor.action.impl;

import com.totoro.tygeneratedragonblock.constants.ActionConst;
import com.totoro.tygeneratedragonblock.data.ComputeResult;
import com.totoro.tygeneratedragonblock.executor.action.ActionExecutor;
import com.totoro.tygeneratedragonblock.utils.PapiUtil;
import com.totoro.tygeneratedragonblock.utils.StrUtil;
import org.bukkit.entity.Player;

import java.util.Map;

public class MessageActionExecutor implements ActionExecutor {
    @Override
    public void execute(Map<String, ComputeResult> parseValueMap, String actionText, Player player) {
        actionText = parseValueMap(parseValueMap, actionText);
        if(null == actionText) {
            return;
        }
        String message = StrUtil.getPrefixAfter(actionText, ActionConst.MESSAGE);
        message = PapiUtil.parseStrPapiVariable(player, message);
        player.sendMessage(message);
    }
}
