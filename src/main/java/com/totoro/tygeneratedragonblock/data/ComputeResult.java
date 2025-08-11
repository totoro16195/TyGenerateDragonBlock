package com.totoro.tygeneratedragonblock.data;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Totoro
 * @version 0.1.0
 * @date 2025/8/10 - 22:04
 * @description 计算处理结果data
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComputeResult {
    private String computeType;
    private Number result;
    /* 是否成功，只有是概率计算器才会使用该布尔值 */
    private Boolean isSuccess;
}
