package actions;

import entities.Entity;
import entities.Herbivore;
import map.EntityMap;

public class HerbivorePlacement extends Placement {
    private static final int herbivoreCount = EntityMap.NUMBER_CELLS / 20;

    EntityMap entityMap;
    public HerbivorePlacement(EntityMap entityMap) {
        this.entityMap = entityMap;
    }
    @Override
    protected Entity getEntityPlacement() {
        return new Herbivore(entityMap);
    }

    @Override
    protected int getEntityCount() {
        return herbivoreCount;
    }
}
