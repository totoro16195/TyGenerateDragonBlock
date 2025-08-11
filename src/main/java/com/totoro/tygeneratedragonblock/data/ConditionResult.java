package com.totoro.tygeneratedragonblock.data;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Totoro
 * @version 0.1.0
 * @date 2025/8/11 - 15:30
 * @description
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConditionResult {
    private Boolean isSuccess;
    private String failReason;
}
