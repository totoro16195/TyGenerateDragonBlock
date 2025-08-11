package com.totoro.tygeneratedragonblock.executor.itemmatch;

import com.totoro.tygeneratedragonblock.TyGenerateDragonBlock;

import java.util.List;

/**
 * @author Totoro
 * @version 0.1.0
 * @date 2025/8/10 - 19:17
 * @description 物品匹配执行接口
 **/
public interface ItemMatchExecutor {
    String SPLIT_SYMBOL = "#";
    Boolean execute(String originalName, String matchKeyword);
}
