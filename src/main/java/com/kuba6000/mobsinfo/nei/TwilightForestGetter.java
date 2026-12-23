package com.kuba6000.mobsinfo.nei;

import java.util.HashMap;
import java.util.Map;

import twilightforest.entity.TFCreatures;
import twilightforest.entity.TFEntityEggInfo;

class TwilightForestGetter {

    private static Map<String, Integer> spawnEggs;

    /**
     * @param mobName mob name as returned by {@code EntityList.getEntityString(EntityLiving)}
     * @return the Twilight Forest spawn egg metadata for that mob, or -1 if it has no Twilight Forest spawn egg
     */
    static int getSpawnEggDamage(String mobName) {
        if (spawnEggs != null) return spawnEggs.getOrDefault(mobName, -1);
        Map<String, Integer> eggs = new HashMap<>();
        for (Map.Entry<Integer, TFEntityEggInfo> egg : TFCreatures.entityEggs.entrySet()) {
            String entityName = TFCreatures.getStringFromID(egg.getKey());
            if (entityName != null) eggs.put(TFCreatures.getSpawnerNameFor(entityName), egg.getKey());
        }
        if (!eggs.isEmpty()) spawnEggs = eggs;
        return eggs.getOrDefault(mobName, -1);
    }
}
