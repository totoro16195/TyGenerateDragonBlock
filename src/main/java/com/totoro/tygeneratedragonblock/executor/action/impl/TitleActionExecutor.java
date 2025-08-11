package com.totoro.tygeneratedragonblock.executor.action.impl;

import com.totoro.tygeneratedragonblock.TyGenerateDragonBlock;
import com.totoro.tygeneratedragonblock.constants.ActionConst;
import com.totoro.tygeneratedragonblock.constants.StaticSystemVarConst;
import com.totoro.tygeneratedragonblock.data.ComputeResult;
import com.totoro.tygeneratedragonblock.executor.action.ActionExecutor;
import com.totoro.tygeneratedragonblock.utils.ColorUtil;
import com.totoro.tygeneratedragonblock.utils.PapiUtil;
import com.totoro.tygeneratedragonblock.utils.StrUtil;
import org.bukkit.entity.Player;

import java.util.Map;

public class TitleActionExecutor implements ActionExecutor {
    @Override
    public void execute(Map<String, ComputeResult> parseValueMap, String actionText, Player player) {
        actionText = parseValueMap(parseValueMap, actionText);
        if(null == actionText) {
            return;
        }
        actionText = StrUtil.getPrefixAfter(actionText, ActionConst.TITLE);
        actionText = PapiUtil.parseStrPapiVariable(player, actionText);
        // 先通过 # 分割标题内容和标题时间
        String[] titleTypeSplit = actionText.split("#");
        if(titleTypeSplit.length != 2) {
            // 如果不等于2，就是没有填写标题时间或写错格式
            TyGenerateDragonBlock.getInstance().getServer().getConsoleSender()
                    .sendMessage(StaticSystemVarConst.CONSOLE_PREFIX + ColorUtil.color("&c玩家 &f[" + player.getName() +"] &c的标题内容执行错误，请检查配置内容是否正确！"));
            return;
        }
        String titleTexts = titleTypeSplit[0];
        String titleDates = titleTypeSplit[1];
        // 标题内容获取
        // 通过<subTitle> 分割主标题与副标题
        String[] titleTextSplit = titleTexts.split("<subTitle>");
        // 主标题与副标题
        String mainTitle = titleTextSplit[0];
        String subTitle = "";
        if(titleTextSplit.length >= 2) {
            subTitle = titleTextSplit[1];
        }

        // 标题时间获取
        String[] titleDateSplit = titleDates.split("@");
        int fadeIn = 10;
        int stay = 70;
        int fadeOut = 20;
        try {
            if (titleDateSplit.length >= 1) {
                fadeIn = Integer.parseInt(titleDateSplit[0]);
            }
            if (titleDateSplit.length >= 2) {
                stay = Integer.parseInt(titleDateSplit[1]);
            }
            if (titleDateSplit.length >= 3) {
                fadeOut = Integer.parseInt(titleDateSplit[2]);
            }
        } catch (NumberFormatException e) {
            TyGenerateDragonBlock.getInstance().getServer().getConsoleSender()
                    .sendMessage(StaticSystemVarConst.CONSOLE_PREFIX + ColorUtil.color("&c玩家 &f[" + player.getName() +"] &c的标题内容执行错误，请检查配置内容是否正确！"));
            e.printStackTrace();
        }
        player.sendTitle(mainTitle, subTitle, fadeIn, stay, fadeOut);
    }
}
