package com.totoro.tygeneratedragonblock.executor.drop;

import com.totoro.tygeneratedragonblock.data.ComputeResult;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.Map;

/**
 * @author Totoro
 * @version 0.1.0
 * @date 2025/8/10 - 21:52
 * @description
 **/
public interface DropExecutor {
    void execute(Map<String, ComputeResult> parseValueMap, Player player, String drop, Location location);
}
