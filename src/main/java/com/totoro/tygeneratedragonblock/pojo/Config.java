package com.totoro.tygeneratedragonblock.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Totoro
 * @version 0.1.0
 * @date 2025/8/10 - 2:35
 * @description
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Config {
    private Boolean debug;
    private String prefix;
    private List<String> itemMatch;
    private Boolean enableBlockNameDisplay;
}
