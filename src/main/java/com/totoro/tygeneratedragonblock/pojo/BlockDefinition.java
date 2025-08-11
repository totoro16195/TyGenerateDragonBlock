package com.totoro.tygeneratedragonblock.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * @author Totoro
 * @version 0.1.0
 * @date 2025/8/10 - 2:25
 * @description 方块定义类
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlockDefinition {
    private String id;
    private String blockName;
    private String match;
    private List<String> itemMatch;
    private List<String> condition;
    private Map<String, String> valueSet;
    private List<String> drops;
    private String exp;
    private List<String> actions;
}
