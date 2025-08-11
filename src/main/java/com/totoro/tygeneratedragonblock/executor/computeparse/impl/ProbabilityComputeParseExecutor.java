package com.totoro.tygeneratedragonblock.executor.computeparse.impl;

import com.totoro.tygeneratedragonblock.constants.ComputeTypeConst;
import com.totoro.tygeneratedragonblock.data.ComputeResult;
import com.totoro.tygeneratedragonblock.executor.computeparse.ComputeParseExecutor;
import com.totoro.tygeneratedragonblock.utils.JexlUtil;
import com.totoro.tygeneratedragonblock.utils.PapiUtil;
import com.totoro.tygeneratedragonblock.utils.ProbabilityUtil;
import com.totoro.tygeneratedragonblock.utils.StrUtil;
import org.bukkit.entity.Player;

/**
 * @author Totoro
 * @version 0.1.0
 * @date 2025/8/10 - 22:47
 * @description
 **/
public class ProbabilityComputeParseExecutor implements ComputeParseExecutor {
    @Override
    public ComputeResult execute(Player player, String computeText) {
        String parsePapiContent = PapiUtil.parseStrPapiVariable(player, computeText);
        // 获取probability:后的内容，这个内容是用来计算概率的，比如0.1
        String finalContent = StrUtil.getPrefixAfter(parsePapiContent, ComputeTypeConst.PROBABILITY);
        // 计算表达式
        Double result = (Double) JexlUtil.evaluateExpressions(finalContent);
        // 通过结果计算本次概率是否成功
        return new ComputeResult(ComputeTypeConst.PROBABILITY, result, ProbabilityUtil.checkSuccess(result));
    }
}
