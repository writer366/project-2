package actions;

import entities.Entity;
import entities.Predator;
import map.EntityMap;

public class PredatorPlacement extends Placement {
    private static final int predatorCount = EntityMap.NUMBER_CELLS / 15;

    EntityMap entityMap;
    public PredatorPlacement(EntityMap entityMap) {
        this.entityMap = entityMap;
    }

    @Override
    protected Entity getEntityPlacement() {
        return new Predator(entityMap);
    }

    @Override
    protected int getEntityCount() {
        return predatorCount;
    }
}
