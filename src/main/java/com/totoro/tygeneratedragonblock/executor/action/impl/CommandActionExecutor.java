package com.totoro.tygeneratedragonblock.executor.action.impl;

import com.totoro.tygeneratedragonblock.TyGenerateDragonBlock;
import com.totoro.tygeneratedragonblock.constants.ActionConst;
import com.totoro.tygeneratedragonblock.constants.CommandActionTypeConst;
import com.totoro.tygeneratedragonblock.data.ComputeResult;
import com.totoro.tygeneratedragonblock.executor.action.ActionExecutor;
import com.totoro.tygeneratedragonblock.utils.PapiUtil;
import com.totoro.tygeneratedragonblock.utils.StrUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Map;

public class CommandActionExecutor implements ActionExecutor {
    @Override
    public void execute(Map<String, ComputeResult> parseValueMap, String actionText, Player player) {
        actionText = parseValueMap(parseValueMap, actionText);
        if(null == actionText) {
            return;
        }
        String command = StrUtil.getPrefixAfter(actionText, ActionConst.COMMAND);
        // 先解析PAPI变量
        command = PapiUtil.parseStrPapiVariable(player, command);
        // 如果是以OP权限
        if(command.startsWith(CommandActionTypeConst.OP)) {
            command = StrUtil.getPrefixAfter(command, CommandActionTypeConst.OP).trim();
            // 获取玩家原OP
            boolean isOp = player.isOp();
            try {
                player.setOp(true);
                Bukkit.dispatchCommand(player, command);
                player.setOp(isOp);
            } catch (Exception e) {
                player.setOp(isOp);
            }
        }
        // 如果是以console
        else if (command.startsWith(CommandActionTypeConst.CONSOLE)) {
            command = StrUtil.getPrefixAfter(command, CommandActionTypeConst.CONSOLE).trim();
            Bukkit.dispatchCommand(TyGenerateDragonBlock.getInstance().getServer().getConsoleSender(), command);
        }
        // 默认执行
        else {
            Bukkit.dispatchCommand(player, command);
        }
    }
}
