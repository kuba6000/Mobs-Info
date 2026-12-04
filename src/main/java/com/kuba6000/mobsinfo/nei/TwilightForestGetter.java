package com.kuba6000.mobsinfo.nei;

import java.util.Map;

import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import twilightforest.entity.TFCreatures;
import twilightforest.entity.TFEntityEggInfo;

public class TwilightForestGetter {

    private static Object2IntOpenHashMap<String> spawnEggs;

    /**
     * @param mobName mob name as returned by {@code EntityList.getEntityString(EntityLiving)}
     * @return the Twilight Forest spawn egg metadata for that mob, or -1 if it has no Twilight Forest spawn egg
     */
    public static int getSpawnEggDamage(String mobName) {
        if (spawnEggs != null) return spawnEggs.getOrDefault(mobName, -1);
        Object2IntOpenHashMap<String> eggs = new Object2IntOpenHashMap<>();
        for (Map.Entry<Integer, TFEntityEggInfo> egg : TFCreatures.entityEggs.entrySet()) {
            String entityName = TFCreatures.getStringFromID(egg.getKey());
            if (entityName != null) {
                eggs.put(
                    TFCreatures.getSpawnerNameFor(entityName),
                    egg.getKey()
                        .intValue());
            }
        }
        if (!eggs.isEmpty()) spawnEggs = eggs;
        return spawnEggs.getOrDefault(mobName, -1);
    }
}
