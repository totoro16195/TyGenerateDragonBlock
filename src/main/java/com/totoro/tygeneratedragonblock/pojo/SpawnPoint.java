package com.totoro.tygeneratedragonblock.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bukkit.Location;

/**
 * @author Totoro
 * @version 0.1.0
 * @date 2025/8/10 - 2:24
 * @description 刷新点对象
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpawnPoint {
    private String id;
    private String blockId;
    private Double cooldown;
    private Location location;
}
